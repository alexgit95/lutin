# Changelog

Format basé sur [Keep a Changelog](https://keepachangelog.com/fr/1.1.0/).

## [0.20.0] - 2026-12-29

### Added
- Archivage des listes d'achat : un bandeau propose d'archiver une liste dont tous les cadeaux (au moins un) sont remis. Le propriétaire peut archiver (règle revérifiée côté serveur) et désarchiver. Une liste archivée apparaît dans une section Archives, ses cadeaux ne peuvent plus être ajoutés, modifiés, supprimés ni changer de statut, et elle est invisible pour les lecteurs (les partages sont conservés).

### Changed
- Nouvelle colonne nullable `archivee_le` sur `liste_achat` ; le format d'export passe à la version 5, les sauvegardes des formats antérieurs ne sont plus importables.
- `mesListes` et `listesPartagees` ne renvoient plus que les listes en cours.

## [0.19.2] - 2026-11-26

### Changed
- Une marge et un séparateur vert distinguent plus clairement les personnes terminées des personnes à compléter, sans modifier leur ordre ni leurs actions.

## [0.19.1] - 2026-11-26

### Changed
- L'onglet Personnes affiche d'abord les personnes à compléter, puis regroupe les personnes terminées sous un titre dédié, chaque groupe conservant le tri par nom. Le regroupement réutilise le statut existant sans modifier le schéma ni l'import.
- Sur mobile, le menu d'une personne reste aligné à droite lorsqu'il passe à la ligne, afin de rester accessible à l'écran.

## [0.19.0] - 2026-11-24

### Added
- Le propriétaire peut marquer une personne comme terminée ou à compléter. Le dashboard indique les personnes terminées par une coche et une bordure verte, avec un compteur global privé ; les cadeaux gardent leurs statuts indépendants.

### Changed
- Une nouvelle colonne mémorise cet état par liste ; les personnes importées repartent à compléter. Les sauvegardes au format 4 conservent l'état mais ne peuvent pas importer les formats antérieurs.

## [0.18.1] - 2026-11-23

### Changed
- Renovate peut fusionner automatiquement les mises à jour mineures et correctives après les contrôles GitHub requis ; les mises à jour majeures restent manuelles et les règles pour `pin` et les digests ne changent pas.
- Paramétrage GitHub : protection de `main` par pull request à jour et contrôle `test-and-coverage` obligatoire, sans contournement, et activation de l'automerge. Les réglages et vérifications sont détaillés dans [la documentation GitHub](docs/github-configuration.md) ; le workflow de déploiement est inchangé.

## [0.18.0] - 2026-11-23

### Added
- Les vues propriétaire, lecteur et publique des wishlists affichent la somme des prix renseignés et le nombre d'articles sans prix, sur toutes les pages et quel que soit l'état des réservations.
- L'agrégation en base utilise les centimes et préserve la pagination ainsi que l'aveuglement du propriétaire. Aucun changement de schéma ni de pipeline.

## [0.17.0] - 2026-11-20

### Added
- Les cadeaux achetés pour un tiers peuvent être attribués à une personne de la liste. La sous-vue « Tiers » montre le reste à recevoir par personne et permet d'enregistrer ou d'annuler un remboursement intégral par cadeau.
- Deux colonnes facultatives conservent le tiers et la date de règlement ; les sauvegardes antérieures restent importables.

### Changed
- Le suivi des virements est conservé dans la sous-vue « Épargne ». Les budgets et le pipeline restent inchangés.

## [0.16.3] - 2026-11-16

### Changed
- Sur téléphone, les tags apparaissent sous le nom du cadeau ; le prix, le statut et les actions sont réorganisés sur une ligne qui réserve davantage d'espace au statut. La disposition desktop reste inchangée.
- Version du `pom.xml` portée à 0.16.3. Aucun changement de schéma ni de pipeline.

## [0.16.2] - 2026-11-16

### Changed
- Le dashboard regroupe « Modifier » et « Supprimer » dans un menu compact par cadeau, réservé au propriétaire. Il réutilise le menu accessible des personnes, conserve la confirmation de suppression et reste utilisable après les mises à jour HTMX.
- Version du `pom.xml` portée à 0.16.2. Aucun changement de schéma ni de pipeline.

## [0.16.1] - 2026-11-16

### Changed
- Le dashboard n'affiche plus de colonne « Pour » : le destinataire reste indiqué par l'en-tête de chaque groupe. Les colonnes et la ligne des cadeaux masqués sont adaptées pour les vues propriétaire et lecteur, y compris sur mobile.
- Version du `pom.xml` portée à 0.16.1. Aucun changement de schéma ni de pipeline.

## [0.16.0] - 2026-11-16

### Added
- La page d'administration affiche la version Maven et le SHA abrégé du build ; les informations manquantes sont indiquées explicitement.

### Changed
- Les groupes de cadeaux partagent des colonnes alignées et les titres longs passent sur plusieurs lignes. Sur téléphone, les données et les actions sont réorganisées pour rester accessibles sans défilement horizontal.
- La navigation et l'espace réservé à la barre fixe des cinq statuts s'adaptent aux écrans étroits et aux zones de sécurité.
- Version du `pom.xml` portée à 0.16.0. Aucun changement de schéma ni de pipeline.

### Fixed
- La cellule des actions conserve son comportement de cellule de tableau au lieu de perturber l'alignement des lignes.

## [0.15.0] - 2026-11-10

### Added
- **Réception du partage Android** : déclaration `share_target` GET dans le manifeste de la PWA, vers `/partage` (`ReceptionPartageController`, MVC HTML). Choix explicite parmi les wishlists personnelles, création d'une première wishlist avec conservation du partage et ouverture du formulaire existant avec URL et titre préremplis, prix vide. Aucun article n'est créé avant confirmation.
- `PartageLien` : validation bornée des entrées, priorité à l'URL explicite, extraction du premier lien HTTP(S) valide du texte si nécessaire, conservation des paramètres et fragments, nettoyage et limitation du titre à 100 caractères. Le titre transmis est prioritaire ; à défaut, récupération via `UrlTitleService` après vérification des droits, avec saisie manuelle en cas d'échec.
- Tests unitaires et web du partage, du préremplissage, de la reprise après connexion locale, des contrôles Cloudflare, du manifeste, de l'encodage, du CSRF, du rendu échappé et des protections SSRF. La recette du menu natif Android et de la reconnexion Cloudflare réelle reste distincte des tests automatisés.

### Changed
- Le formulaire d'ajout d'article accepte un contexte partagé sans modifier le parcours manuel. Une destination supprimée ou inaccessible propose un retour au choix en conservant le partage, tout en maintenant le refus 403.
- Les pages de réception et de préremplissage portent `Cache-Control: no-store` et `Referrer-Policy: no-referrer`. Aucun brouillon en base ou stockage hors connexion n'est ajouté ; le service worker reste inchangé.
- Version du `pom.xml` portée à 0.15.0. Aucun changement de schéma, de variable d'environnement, de dépendance ou de pipeline.

### Fixed
- Le contrôle de propriété précède désormais la récupération du titre lors des POST de création et de modification d'article, y compris si le formulaire contient une erreur de liaison.

## [0.14.0] - 2026-11-10

### Added
- **Clés d'API de sauvegarde** : l'administrateur génère, liste et révoque des clés nommées depuis `/admin` (dans les deux modes, CSRF actif). Plusieurs clés peuvent être actives (20 au maximum) ; le nom est obligatoire, nettoyé, limité à 100 caractères et unique sans tenir compte de la casse. La clé (`lutin_` + 32 octets aléatoires en base64url) n'est affichée qu'une fois, dans la réponse directe à la génération (ni redirection, ni session) ; seule son empreinte SHA-256 est conservée. L'écran montre la date de création et la date de dernière utilisation (« Jamais utilisée »).
  - Nouvelle table `api_key` (`id`, `nom`, `nom_cle` unique, `empreinte` unique, `cree_le`, `derniere_utilisation` nullable), compatible SQLite et PostgreSQL, documentée dans `docs/database.puml`.
  - `CleApiService` (génération, liste, révocation, authentification avec mise à jour atomique de la dernière utilisation).
- **Endpoint `GET /api/sauvegarde`** (`ApiSauvegardeController`, annotations OpenAPI `@Tag`/`@Operation`/`@ApiResponse` avec 200 et 401) : renvoie le fichier d'export complet à qui présente `Authorization: Bearer <clé>`. Chaîne de sécurité dédiée `SecurityApiConfig` (`/api/**`, sans état, sans CSRF, indépendante de Cloudflare Access, `CleApiFilter`) ; 401 identique pour clé absente, mal formée, inconnue ou révoquée ; une clé ne donne accès qu'à cet endpoint. Journalisation du nom de la clé et des totaux uniquement.
- Dépendance `io.swagger.core.v3:swagger-annotations-jakarta` 2.2.55 (annotations seulement, aucune documentation en ligne exposée).
- Tests : `CleApiServiceTest` (13), `ApiSauvegardeWebTest` (9), `AdminCleApiWebTest` (7), `ApiSauvegardeCloudflareTest` (4), 1 test de transfert. Total de la suite : 386.

### Changed
- **BREAKING** : le format d'export passe en version 3 (table `api_key` ajoutée, 13 tables) ; un fichier exporté par la version précédente est refusé à l'import (« Version de format incompatible »).
- Restaurer une sauvegarde remet en service les clés d'API qu'elle contient, y compris une clé révoquée depuis (risque accepté, documenté dans le README).
- `AdminController` gère la génération et la révocation des clés d'API ; la page `/admin` reçoit la liste des clés.
- Version du `pom.xml` portée à 0.14.0.

### Variables d'environnement
- Aucune variable nouvelle ou modifiée. Une table est ajoutée par Hibernate (`ddl-auto`) sans migration. Aucune règle Cloudflare à ajouter : ne pas créer de Bypass pour `/api/sauvegarde`.

### Fixed
- Aucun.

## [0.13.0] - 2026-11-10

### Added
- **Prise « de la part de… »** : sur la vue d'une wishlist partagée, un second bouton à côté de « Je le prends » ouvre une popup de saisie du nom d'un tiers (obligatoire, nettoyé des caractères de contrôle, 100 caractères maximum, sans préremplissage ni mémorisation dans le navigateur). L'article est affiché « Pris par Marie (via bob) ».
  - `POST /wishlists/{id}/souhaits/{sid}/pris-pour` (`SouhaitController`, MVC HTML, CSRF actif) ; `SouhaitService.prendrePour` vérifie les droits de lecteur côté serveur (propriétaire et non-lecteurs : 403) et la prise reste atomique.
  - Nouvelle colonne nullable `souhait.pris_via_login` (login du lecteur auteur de la prise), compatible SQLite et PostgreSQL, documentée dans `docs/database.puml`.
- Tests : 18 nouveaux tests (service, lien public, web, transfert). Total de la suite : 352.

### Changed
- Un article pris pour un tiers se libère sans avertissement ni confirmation par tout lecteur ou visiteur, invités du lien public compris (`SouhaitService.confirmationRequise` reçoit un indicateur « pris pour un tiers »).
- La validation du nom saisi est mutualisée dans `SouhaitService.nomSaisi` (réutilisée par la wishlist publique, comportement inchangé).
- Format d'export passé en version 2 (colonne `pris_via_login`) : un fichier exporté par la version précédente est refusé à l'import avec le message de version incompatible.
- Les avis au lecteur nomment uniquement le tiers (sans mention « via »). La vue du propriétaire reste aveugle.
- Version du `pom.xml` portée à 0.13.0.

### Variables d'environnement
- Aucune variable nouvelle ou modifiée. Une colonne nullable est ajoutée par Hibernate (`ddl-auto`) sans migration.

### Fixed
- Aucun.

## [0.12.0] - 2026-11-09

### Added
- **Sauvegarde et restauration de la base** depuis l'écran `/admin` (administrateur seulement, CSRF, dans les deux modes) :
  - `POST /admin/export` : fichier JSON `lutin-export-AAAA-MM-JJ.json` (`Cache-Control: no-store`) contenant les 12 tables, écrit en flux par lots de 500 lignes (`ExportService`) avec un en-tête (format `lutin-export`, version de format 1, mode d'accès, version de l'application, date).
  - `POST /admin/import` (multipart) : remplacement total en une transaction (`ImportService`) après une première passe de validation sans écriture (format, version, mode, tables et colonnes, types, longueurs, énumérations, références, identifiants uniques, JSON complet). Identifiants conservés, séquences PostgreSQL recalées, jetons des liens publics et hachés restaurés.
  - Garde-fous : le compte de l'administrateur courant doit figurer dans le fichier avec le rôle administrateur (login en `local`, empreinte d'email en `cloudflare`), confirmation « IMPORTER », un seul import à la fois (409), fichier d'un autre mode ou d'une autre version refusé, taille limitée à 100 Mo avec message lisible (`TransfertAdvice`).
  - Descripteurs de tables explicites (`Tables`) et test de conformité au modèle JPA : une colonne ajoutée à une entité sans mise à jour des descripteurs fait échouer le test.
- Tests : `TransfertTest` (15), `TransfertCloudflareTest` (6), `AdminTransfertWebTest` (6), `TablesConformiteTest` (3), `LimiteEnvoiTest` (2). Total de la suite : 334.

### Changed
- L'écran `/admin` affiche la section de sauvegarde dans les deux modes ; le message « aucune fonction d'administration » disparaît en mode `cloudflare`.
- `spring.servlet.multipart.max-file-size` et `max-request-size` portés à 100 Mo (ils étaient à 1 Mo par défaut).
- Version du `pom.xml` portée à 0.12.0.

### Variables d'environnement
- Aucune variable nouvelle ou modifiée ; aucune modification du schéma de données.

### Fixed
- Aucun.

## [0.11.0] - 2026-11-09

### Added
- Onglet **« Remboursement »** (`GET /listes/{id}/remboursements`, propriétaire seulement, 403 sinon) : alertes « virement en trop », carte « À virer » avec « Tout marquer remboursé », et liste paginée (50) des cadeaux remboursables avec leur pastille, les non remboursés d'abord puis par personne, nom et identifiant (`CadeauRepository.findRemboursables`, `RemboursementService`, `VueRemboursement`).
- Badge d'alertes sur l'onglet, calculé pour les pages GET d'une liste du propriétaire (`LayoutAdvice`, `AlerteRemboursementService.compter`) et rafraîchi en `hx-swap-oob` après un changement de statut sur le dashboard.
- Tests : `RemboursementTest` et `RemboursementWebTest` adaptés à l'onglet (ordre, pagination, badge, droits, dashboard sans donnée de remboursement). Total de la suite : 302.

### Changed
- Le **dashboard** ne porte plus ni carte, ni alertes, ni pastille, ni filtre « À rembourser » : tous les cadeaux, leurs statuts modifiables, le filtre par tag et la barre de workflow. `VueListe`, `VueCadeau` et `LotCadeaux` perdent les champs de remboursement ; la réponse d'un changement de statut ne renvoie plus que la ligne, la barre de workflow et le badge.
- Le cochage d'une pastille, le remboursement groupé et la fermeture d'une alerte ramènent sur l'onglet (cochage sans HTMX : `?page=` conservé).
- Version du `pom.xml` portée à 0.11.0.

### Removed
- Filtre « À rembourser » et paramètre `aRembourser` (ignoré s'il est fourni) du dashboard et du chargement continu.

### Variables d'environnement
- Aucune variable nouvelle ou modifiée ; aucune modification du schéma de données.

### Fixed
- Aucun.

## [0.10.0] - 2026-11-09

### Added
- Wishlists : un clic sur la tuile d'un article qui a une URL l'ouvre dans un nouvel onglet (lien étiré sur le titre, `target="_blank"`, `rel="noopener noreferrer"`), et un bouton « Copier » copie l'URL dans le presse-papiers (« Lien copié »). Valable pour le propriétaire, les lecteurs et la page publique `/p/{jeton}` ; une tuile sans URL n'est ni cliquable ni copiable.
- Écran « Modifier l'article » : bouton « Supprimer l'article » avec confirmation (absent de l'écran d'ajout).
- Tests : `WishlistTuilesWebTest` (6). Total de la suite : 295.

### Changed
- Le bouton « Voir » est retiré des tuiles, et « Supprimer » quitte la tuile du propriétaire (« Modifier » est conservé). Aucun changement de route, de droit, de schéma ni d'avis aux lecteurs.
- Version du `pom.xml` portée à 0.10.0.

### Variables d'environnement
- Aucune variable nouvelle ou modifiée.

### Fixed
- Aucun.

## [0.9.0] - 2026-11-09

### Added
- Authentification par **Cloudflare Access** en prod (`lutin.acces.mode=cloudflare`, activé par `application-prod.properties`) : `CloudflareAccessFilter` valide à chaque requête le jeton `Cf-Access-Jwt-Assertion` (signature par la JWKS du team, émetteur, audience, expiration, présence d'un email) sans rien enregistrer en session ; sans jeton valide, 401. Chemins publics (`/p/**`, statiques, `/manifest.webmanifest`, `/sw.js`, `/error`) servis sans jeton, avec authentification facultative.
- Identité : `utilisateur.email_hmac` (HMAC-SHA256 de l'email normalisé, `EmailHmacService`), `login_cle` (pseudo en minuscules, unique) ; l'email n'est jamais stocké, affiché ni journalisé. `AccesAuthentication.getName()` renvoie le pseudo.
- Page `/bienvenue` et `PseudoService` : choix du pseudo à la première connexion (4 à 50 caractères `[A-Za-z0-9._-]`, unique sans casse, réservés `admin`, `administrateur`, `root`, `lutin`, `system`, `support`, immuable, création idempotente). Le premier compte créé est administrateur, y compris en cas de créations simultanées.
- Déconnexion vers `https://<team>/cdn-cgi/access/logout`, bannière d'erreur visible pour les requêtes HTMX en échec (code de statut, session expirée, connexion impossible), `crossorigin="use-credentials"` sur le manifest.
- Configuration prod obligatoire : `CF_ACCESS_TEAM_DOMAIN`, `CF_ACCESS_AUD`, `EMAIL_HMAC_SECRET` (32 caractères minimum) ; démarrage refusé sinon. Dépendance `spring-security-oauth2-jose`.
- Tests : `EmailHmacServiceTest` (5), `CloudflareAccessConfigTest` (9), `JetonCloudflareTest` (7), `PseudoServiceTest` (10), `AccesCloudflareWebTest` (17). Total de la suite : 289.

### Changed
- `SecurityConfig` ne porte plus que la chaîne du mode local (`@ModeLocal`) ; `AuthController` et `RegistrationService` ne sont actifs qu'en mode local (`/login` et `/register` répondent 404 en prod).
- `utilisateur.password_hash` devient facultatif ; `docs/database.puml` mis à jour.
- `/admin` reste réservé à l'administrateur : clé d'invitation en dev, message neutre en prod. `INVITATION_KEY` n'est plus exigé en prod (`docker-compose.yml`, `application-prod.properties`).
- **BREAKING** : aucun compte existant n'est repris ; recréer la base de prod (volume PostgreSQL) et `lutin-dev.db`.
- Version du `pom.xml` portée à 0.9.0.

### Variables d'environnement
- **À définir en prod (obligatoires, démarrage refusé sinon)** :
  - `CF_ACCESS_TEAM_DOMAIN` : domaine du team Cloudflare Access, par exemple `monteam.cloudflareaccess.com` (sans `https://`).
  - `CF_ACCESS_AUD` : audience (AUD tag) de l'application Access.
  - `EMAIL_HMAC_SECRET` : secret de hachage des emails, 32 caractères minimum, à sauvegarder (le changer ou le perdre empêche de reconnaître les comptes).
- **N'est plus obligatoire en prod** : `INVITATION_KEY` (sans effet en prod ; reste facultative en dev, défaut `lutin-dev`). `docker-compose.yml` ne l'exige plus.
- **Inchangées** : `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `APP_PORT`.
- Aucune variable nouvelle en dev local.
- À définir sur le serveur qui exécute le conteneur avant la mise en production (la GitHub Action ne fait que publier l'image) ; `docker-compose.yml` les transmet au conteneur.

### Fixed
- Aucun.

## [0.8.0] - 2026-11-09

### Added
- Remboursement des cadeaux (propriétaire seulement) : colonne `cadeau.rembourse_le` (nullable) et pastille par cadeau « € à rembourser » / « remboursé le jj/MM » (`POST /listes/{id}/cadeaux/{cid}/rembourse`, HTMX ou redirection). Un cadeau est remboursable s'il est Commandé ou plus, avec un prix, et pas « pour un tiers » ; sinon la requête est refusée.
- Carte « À rembourser » : montants à rembourser et déjà remboursés (`CadeauRepository.sommeARembourser` et `sommeRembourse`), « À virer : X € » et bouton « Tout marquer remboursé » (`POST /listes/{id}/remboursements`) avec date préremplie, refus d'une date future, mise à jour groupée limitée aux cadeaux éligibles et compte rendu (nombre et somme).
- Filtre « À rembourser » (paramètre `aRembourser`, avec ou sans tag, propagé au chargement continu) ; ignoré pour un lecteur.
- Entité `AlerteRemboursement` (table `alerte_remboursement`), `AlerteRemboursementService` et `POST /listes/{id}/alertes/{aid}/fermer` : alerte « virement en trop » quand un cadeau remboursé repasse à « À acheter », est supprimé, devient « pour un tiers » ou voit sa personne supprimée. Elle persiste jusqu'à fermeture (20 plus récentes et total) et est supprimée avec la liste.
- `DateDuJour` : date du jour dans le fuseau `lutin.fuseau-horaire` (défaut `Europe/Paris`).
- `docs/database.puml` mis à jour.
- Tests : `RemboursementTest` (19) et `RemboursementWebTest` (12). Total de la suite : 241.

### Changed
- Le prix d'un cadeau remboursé est verrouillé (refus serveur et champ en lecture seule dans le formulaire) ; la date n'est pas touchée par les autres modifications.
- Le Déboursé et le Reste à payer du dashboard sont inchangés par le remboursement.
- Aucune donnée de remboursement n'est envoyée à un lecteur (page, lots, réponses HTMX).
- Version du `pom.xml` portée à 0.8.0.

### Fixed
- Aucun.

## [0.7.0] - 2026-11-06

### Added
- Onglet Personnes : barre de budget par personne (dépensé en teinte pleine, reste à payer en teinte claire, budget en repère) avec les montants écrits, une description `aria-label`, un cas « budget à 0 » sans barre et un dépassement affiché en rouge avec un repère.
- `CadeauRepository.sommesParPersonne` : une requête agrégée par liste (mêmes règles que le dashboard), `PersonneService.lister` et `VuePersonneBudget`. La somme par personne égale le « Déjà déboursé » et le « Reste à payer » du dashboard.
- Tests : `PersonnesBudgetTest` (8) et `PersonnesBudgetWebTest` (6).

### Changed
- Les actions d'une personne (+ cadeau, modifier, supprimer) passent dans un sous-menu natif `<details>` ouvert par un bouton « ⋯ », refermé par un court script au clic ailleurs et sur Échap ; la confirmation de suppression est conservée.
- Version du `pom.xml` portée à 0.7.0.

### Fixed
- Aucun.

## [0.6.0] - 2026-11-06

### Added
- Import de personnes depuis une autre liste d'achat (onglet Personnes) : panneau listant vos autres listes avec leur nombre de personnes, aperçu (`GET /listes/{id}/personnes/import`) avec les personnes cochées par défaut, puis import (`POST`) qui copie nom et budget. Les cadeaux ne sont pas copiés et la copie est indépendante de la source.
- Règle de doublon : une personne dont le nom existe déjà dans la cible (casse et espaces en bordure ignorés) est signalée « déjà présente » et jamais importée. Compte rendu : personnes importées, budget total ajouté, personnes ignorées.
- Contrôles serveur : source et cible doivent appartenir à l'utilisateur (une liste partagée est refusée en 403), source différente de la cible, identifiants relus en base et limités à la source, doublons recalculés à l'import.
- Message de succès `info` dans le fragment de messages.
- Tests : `ImportPersonnesTest` (11) et `ImportPersonnesWebTest` (8). Aucun changement de schéma.

### Changed
- Version du `pom.xml` portée à 0.6.0.

### Fixed
- Aucun.

## [0.5.0] - 2026-11-06

### Added
- Wishlist publique : jeton secret (`SecureRandom`, 128 bits) par wishlist, lien `/p/{jeton}` accessible sans connexion (`SecurityConfig`, `WishlistPubliqueController`), interrupteur, copie, régénération et retour en privé dans l'onglet Réglages, bouton Partager (partage natif ou copie) dans l'onglet Articles.
- Prise par un invité via une popup `<dialog>` (nom obligatoire, nettoyé, 100 caractères, mémorisé dans `localStorage`) ; affichage « nom (invité) » ; un compte connecté prend sous son login sans popup.
- Colonnes `wishlist.jeton_public` (index unique) et `souhait.pris_par_invite` (facultative, nul = faux), ajout validé sur une copie de la base de dev SQLite existante.
- Filtre `EnTetesPubliquesFilter` : `Referrer-Policy`, `X-Robots-Tag` et `Cache-Control: no-store` sur `/p/**`.
- Tests : `WishlistPubliqueTest` (20) et `WishlistPubliqueWebTest` (17).

### Changed
- La confirmation de libération tient compte de l'indicateur d'invité : un invité homonyme d'un compte ne peut pas être libéré par ce compte sans avertissement.
- Version du `pom.xml` portée à 0.5.0.

### Fixed
- Aucun.

## [0.4.0] - 2026-11-06

### Changed
- Masquage total pour les lecteurs : un cadeau masqué n'est plus qu'une ligne « Cadeau masqué », son nom n'est plus envoyé (`VueCadeau`, `liste-fragments.html`). Impact fonctionnel : **breaking** pour les lecteurs, qui ne voient plus le nom des cadeaux masqués.
- Pour un lecteur, les cadeaux masqués forment une seule section en fin de liste, triée par identifiant via une requête dédiée (`CadeauRepository.findPourLecteur`), y compris entre les lots de chargement continu.
- Pour un lecteur, un cadeau masqué est traité comme sans tag : le filtre par tag l'exclut (`findByListeIdAndTagsIdAndMasqueFalse`). Le propriétaire est inchangé.
- Version du `pom.xml` portée à 0.4.0.

### Fixed
- Les lignes masquées d'un lecteur ne s'intercalent plus entre les groupes de personnes : leur place révélait le rang alphabétique du destinataire.
- Un lecteur ne peut plus deviner les tags d'un cadeau masqué en filtrant par tag.

## [0.3.2] - 2026-11-06

### Added
- Landing page `/` avec deux grandes tuiles (listes d'achat, wishlists) affichant les nombres de listes et de wishlists, dont celles partagées, et le compteur d'avis.

### Changed
- La liste des listes d'achat passe de `/` à `/listes` (`GET`) ; le lien « Mes listes » de la barre et les redirections après erreur de création ou suppression d'une liste pointent vers `/listes`.
- Version du `pom.xml` portée à 0.3.2.

### Fixed
- Aucun.

## [0.3.1] - 2026-11-06

### Changed
- Wishlist du propriétaire : onglets Articles / Partage / Réglages (`GET /wishlists/{id}/reglages`) ; la page principale n'affiche plus que les articles. Renommer revient sur l'onglet Réglages.
- Rendu des wishlists en tuiles (CSS maison, sans dépendance) avec une tuile d'ajout ; les vues d'articles portent l'initiale et le site d'origine (`hote`), calculés côté serveur.
- Pour un lecteur, une tuile prise est grisée avec un ruban « Pris par … » ; le propriétaire n'en voit rien.
- Version du `pom.xml` portée à 0.3.1.

### Fixed
- Aucun.

## [0.3.0] - 2026-11-06

### Added
- Wishlists (`/wishlists`, entrée « Wishlists » de la barre) : création, renommage et suppression avec nom obligatoire et unique par propriétaire (insensible à la casse), articles (nom obligatoire, URL http/https et prix facultatifs, titre automatique depuis l'URL avec protection SSRF, pagination par 50), partage par liste déroulante, sections « Mes wishlists » et « Partagées avec moi ». Impact : nouvelles tables `wishlist`, `souhait`, `wishlist_partage` et `avis` (créées par Hibernate), documentées dans `docs/database.puml`.
- Article « pris » : les lecteurs cochent et voient le nom du preneur (texte, sans lien vers `utilisateur`, prêt pour de futurs invités) ; prise atomique par `UPDATE` conditionnel, un seul preneur même en cas de clics simultanés.
- Décochage par tout lecteur, avec page d'avertissement et confirmation obligatoire quand le lecteur n'est pas le preneur.
- Aveuglement du propriétaire : gabarits et objets de vue distincts, aucune donnée « pris », preneur ou avis envoyée au propriétaire ni à l'administrateur, tri indépendant de l'état « pris ».
- Avis aux lecteurs connectés (modification ou suppression d'un article pris, suppression d'une wishlist contenant des articles pris), fermeture définitive par « OK », expiration à 90 jours, compteur dans la barre de navigation (`LayoutAdvice`, pages GET uniquement).
- Tests JUnit 5 / MockMvc : `WishlistsParcoursTest` (35) et `WishlistsWebTest` (14).

### Changed
- Le retrait d'un partage de wishlist supprime les avis du lecteur pour cette wishlist ; ses articles pris restent « pris par ».
- Version du `pom.xml` portée à 0.3.0.

### Fixed
- Aucun.

## [0.2.0] - 2026-11-05

### Added
- Dashboard : cadeaux regroupés par personne destinataire ; les homonymes restent distincts grâce à l'identifiant de la personne. Pour un lecteur, les cadeaux masqués sont dans un groupe neutre, sans destinataire ni statut.
- Chargement continu des cadeaux par lots de 50 (`GET /listes/{id}/cadeaux`), avec contrôle d'accès serveur, filtre par tag conservé et ordre stable. Reprise sur erreur par un bouton « Réessayer ».
- Barre de workflow fixée en bas de l'écran avec le nombre de cadeaux par statut, indépendante du filtre par tag, accessible (annonce aux lecteurs d'écran) et adaptée au mobile.
- Animation du changement de statut : jeton du cadeau vers l'étape cible et compteurs animés, jouée seulement après confirmation du serveur et désactivée avec `prefers-reduced-motion`.

### Changed
- Le changement de statut HTMX ne renvoie plus tout le dashboard : seule la ligne du cadeau et la barre (swap hors bande) sont remplacées, ce qui préserve les lots chargés et le défilement.
- Les fragments Thymeleaf du dashboard sont déplacés dans `liste-fragments.html`.
- Version du `pom.xml` portée à 0.2.0.

### Fixed
- Aucun.

## [0.1.0] - 2026-11-05

### Added
- Inscription par login, mot de passe et clé d'invitation fixe (`INVITATION_KEY`) ; premier inscrit administrateur de façon atomique (contrainte d'unicité) ; écran `/admin` affichant la clé. Impact : accès limité aux personnes invitées.
- Connexion par session cookie avec CSRF, mots de passe hachés en BCrypt.
- Listes d'achat avec quatre onglets : Dashboard, Personnes, Partage, Réglages.
- Personnes destinataires avec budget (création, modification, suppression en cascade sur leurs cadeaux).
- Cadeaux : nom, URL, prix facultatif, destinataire, tags, indicateurs « masqué » et « pour compte de tiers », workflow À acheter → Commandé → Livré → Emballé → Remis.
- Récupération du titre de l'URL avec protection SSRF (schémas, adresses internes, redirections, timeout, taille).
- Dashboard : budget global, déboursé, reste à payer, répartition par statut, filtre par tag, pagination, changement de statut en HTMX.
- Partage d'une liste en lecture seule ; cadeaux masqués réduits à leur nom côté serveur, sans fuite dans le HTML.
- PWA : manifeste, icônes 192/512, service worker minimal sans cache hors ligne.
- Profils `dev` (SQLite) et `prod` (PostgreSQL, cookies `Secure`, `X-Forwarded-*`).
- Modèle de données documenté dans `docs/database.puml`, wrapper Maven (`mvnw`), tests JUnit 5 / Mockito / MockMvc.

### Changed
- `pom.xml` repris d'un autre projet : retrait de JJWT et de `webclient`, ajout de Thymeleaf, version 0.1.0.
- `Dockerfile` et `docker-compose.yml` : profil `prod`, variable `INVITATION_KEY` obligatoire, retrait des variables JWT et administrateur.
- `.github/copilot-instructions.md` réécrit pour deux profils (`dev` SQLite, `prod` Docker + PostgreSQL).

### Fixed
- Aucun (première version).
