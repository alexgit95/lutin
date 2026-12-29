## Why

Une fois tous les cadeaux d'une liste remis, la liste reste mélangée aux listes en cours et reste modifiable par erreur. Il faut pouvoir la clôturer : la figer, la ranger à part et la sortir des suivis actifs (alertes, budgets).

## What Changes

- Une liste d'achat peut être **archivée** (colonne nullable `archivee_le` sur `liste_achat`) et **désarchivée** par son propriétaire.
- Un bandeau sur la page de la liste propose « Archiver » lorsqu'elle contient au moins un cadeau et que tous sont à l'état `REMIS`. La règle est revérifiée côté serveur à l'archivage.
- Sur une liste archivée, l'ajout, la modification et la suppression de cadeau ainsi que le changement de statut sont refusés. Renommage, personnes, tags et partage restent possibles.
- La page « Mes listes » sépare les listes en cours et une section « Archives ».
- Les lecteurs (partage) ne voient plus du tout une liste archivée : elle disparaît de « Partagées avec moi » et son accès leur est refusé comme une liste non accessible.
- Une liste archivée sort des alertes de remboursement et des totaux du dashboard.
- Export/import : la nouvelle colonne est ajoutée aux descripteurs, `VERSION` du format incrémentée (les anciens exports sont refusés, comportement existant).

## Capabilities

### New Capabilities
- `list-archiving`: proposition, archivage et désarchivage d'une liste, lecture seule des cadeaux, séparation des listes, invisibilité pour les lecteurs, exclusion des alertes et totaux.

### Modified Capabilities

## Impact

- Domaine : `ListeAchat` (+ `archiveeLe`), `docs/database.puml`.
- Services : `ListeAchatService`, `AccesListeService`, `CadeauService`, `AlerteRemboursementService`, `RemboursementService`, `DashboardService`, `CadeauRepository`/`ListeAchatRepository` (requêtes filtrées).
- Web/Templates : `ListeController`, `HomeController`, `home.html`, page de la liste (bandeau).
- Transfert : `Tables` (colonne + `VERSION`), compatibilité de l'import.
- Tests JUnit/Mockito, `README.md`, `CHANGELOG.md`, version du `pom.xml`.
