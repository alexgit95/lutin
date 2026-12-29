## 1. Domaine et schéma

- [x] 1.1 Ajouter `archiveeLe` (`LocalDate`, colonne `archivee_le`, nullable) et `estArchivee()` à `ListeAchat`
- [x] 1.2 Mettre à jour `docs/database.puml`
- [x] 1.3 Ajouter la colonne aux descripteurs de `Tables` et passer `VERSION` à 5

## 2. Repositories

- [x] 2.1 `ListeAchatRepository` : listes d'un propriétaire en cours / archivées (triées par nom)
- [x] 2.2 `PartageRepository` : listes partagées avec un lecteur, hors archivées
- [x] 2.3 `CadeauRepository` : comptage des cadeaux d'une liste et des cadeaux non `REMIS`

## 3. Services

- [x] 3.1 `ListeAchatService` : `peutEtreArchivee`, `archiver`, `desarchiver`, `mesListesArchivees`, `mesListes` hors archivées
- [x] 3.2 `CadeauService` : garde « liste non archivée » dans `creer`, `modifier`, `supprimer`, `changerStatut`
- [x] 3.3 `AccesListeService.lecture()` : refuser un lecteur sur une liste archivée
- [x] 3.4 Alertes et totaux sont par liste (aucun agrégat multi-listes) : l'exclusion est assurée par la séparation des listes et l'accès lecteur refusé

## 4. Web

- [x] 4.1 `ListeController` : POST archiver / désarchiver (CSRF) et exposition de `peutEtreArchivee` / `archivee` au modèle
- [x] 4.2 `HomeController` et `home.html` : section « Archives »
- [x] 4.3 Page de la liste : bandeau de proposition d'archivage, mention « archivée » avec bouton de désarchivage, actions de cadeau masquées

## 5. Tests

- [x] 5.1 Éligibilité (vide, partiel, tout remis) et archivage / désarchivage, droits propriétaire
- [x] 5.2 Refus d'ajout, modification, suppression et changement de statut sur liste archivée ; renommage autorisé
- [x] 5.3 Séparation des listes, invisibilité et accès refusé pour un lecteur, retour au désarchivage
- [x] 5.4 Exclusion des alertes et totaux
- [x] 5.5 Test de conformité de l'export au modèle et round-trip de `archivee_le`

## 6. Documentation et livraison

- [x] 6.1 Mettre à jour `README.md`
- [x] 6.2 Mettre à jour `CHANGELOG.md` et incrémenter la version dans `pom.xml`
- [x] 6.3 Exécuter la suite de tests avec le Maven de `C:\USINE_LOGICIELLE\apache-maven\bin`
