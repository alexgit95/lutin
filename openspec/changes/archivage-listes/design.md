## Context

`ListeAchat` n'a ni état ni date de clôture. Les contrôles de droits passent par `AccesListeService` (`proprietaire()` pour l'écriture/propriétaire, `lecture()` pour propriétaire ou lecteur). Les écritures de cadeaux sont dans `CadeauService`. `home.html` liste `mesListes` et `listesPartagees`. Le schéma est généré par Hibernate (`ddl-auto`), sans migration, compatible SQLite et PostgreSQL. L'import refuse tout fichier dont `Tables.VERSION` diffère.

## Goals / Non-Goals

**Goals:**
- Archiver/désarchiver une liste, figer ses cadeaux, la séparer des listes en cours, la cacher aux lecteurs, la sortir des alertes et totaux.

**Non-Goals:**
- Archivage automatique ; blocage du renommage, des personnes, des tags ou du partage ; archivage des wishlists ; migration des anciens exports.

## Decisions

- **Colonne `archivee_le` (date, nullable)** sur `liste_achat` plutôt qu'un booléen : `null` = en cours, aucune valeur par défaut requise, donc `ddl-auto` ajoute la colonne sans risque en prod ; la date est exploitable à l'affichage. Alternative écartée : booléen `NOT NULL`, qui exige un défaut sur la table existante.
- **Blocage dans `CadeauService`** via une garde privée `listeModifiable(liste)` appelée dans `creer`, `modifier`, `supprimer` et `changerStatut`, plutôt que de scinder `AccesListeService.proprietaire()` (~40 appels à trier). Les actions de remboursement ne sont pas concernées (hors du périmètre décidé). `ListeAchat` expose `estArchivee()`. Refus par `RequeteInvalideException`.
- **Éligibilité** : méthode de `ListeAchatService` `peutEtreArchivee(listeId)` s'appuyant sur deux comptages `CadeauRepository` (`countByListeId` > 0 et `countByListeIdAndStatutNot(REMIS)` = 0), sans charger de collection. Utilisée pour le bandeau et revérifiée dans `archiver`.
- **Services** : `archiver(listeId, login)` / `desarchiver(listeId, login)` dans `ListeAchatService` via `acces.proprietaire()` ; `ListeController` expose deux POST (CSRF actif).
- **Séparation des listes** : `mesListes` ne renvoie que les non archivées, nouvelle `mesListesArchivees` ; `home.html` gagne une section « Archives ». Requêtes dérivées Spring Data (`...ArchiveeLeIsNull` / `...IsNotNull`).
- **Invisibilité lecteurs** : `listesPartagees` filtre les listes archivées ; `AccesListeService.lecture()` lève `AccessDeniedException("Liste non accessible")` pour un lecteur sur liste archivée, propriétaire inchangé. Les `Partage` ne sont jamais supprimés.
- **Alertes et totaux** : les requêtes de `AlerteRemboursementService`, `RemboursementService` et `DashboardService` excluent les listes archivées. Le dashboard étant par liste, un accès propriétaire à une liste archivée reste possible en lecture ; seuls les agrégats multi-listes l'excluent (à confirmer en lisant les requêtes à l'implémentation).
- **Export** : colonne `archivee_le` (date) ajoutée à `liste_achat` dans `Tables`, `VERSION` 4 → 5 ; le test de conformité au modèle JPA valide les descripteurs. Mise à jour de `docs/database.puml`.

## Risks / Trade-offs

- [Une écriture de cadeau oubliée contourne le blocage] → garde dans les 4 méthodes + test par méthode.
- [Contournement par les routes de remboursement sur liste archivée] → accepté, hors périmètre ; à documenter dans le README.
- [Dashboard par liste : portée exacte des « totaux »] → vérifier à l'implémentation et ajuster le spec si seul le multi-listes est concerné.
- [Les exports v4 deviennent inutilisables] → comportement existant du contrôle de version, noté dans le CHANGELOG.
