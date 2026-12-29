## ADDED Requirements

### Requirement: Proposition d'archivage
Le système SHALL afficher au propriétaire, dans un bandeau de la page d'une liste en cours, une proposition d'archivage lorsque la liste contient au moins un cadeau et que tous ses cadeaux sont à l'état `REMIS`. Le bandeau SHALL être absent dans tous les autres cas.

#### Scenario: Tous les cadeaux remis
- **WHEN** le propriétaire ouvre une liste de 3 cadeaux tous `REMIS`
- **THEN** un bandeau propose d'archiver la liste

#### Scenario: Un cadeau non remis
- **WHEN** au moins un cadeau de la liste n'est pas `REMIS`
- **THEN** aucun bandeau d'archivage n'est affiché

#### Scenario: Liste vide
- **WHEN** la liste ne contient aucun cadeau
- **THEN** aucun bandeau d'archivage n'est affiché

### Requirement: Archivage d'une liste
Le propriétaire SHALL pouvoir archiver sa liste. Le serveur MUST revérifier à l'archivage que la liste contient au moins un cadeau et que tous sont `REMIS`, et refuser sinon. L'archivage SHALL enregistrer la date d'archivage.

#### Scenario: Archivage accepté
- **WHEN** le propriétaire archive une liste dont tous les cadeaux sont `REMIS`
- **THEN** la liste est archivée et la date d'archivage est enregistrée

#### Scenario: Condition devenue fausse
- **WHEN** le propriétaire archive une liste dont un cadeau n'est plus `REMIS`
- **THEN** l'archivage est refusé et la liste reste en cours

#### Scenario: Non propriétaire
- **WHEN** un utilisateur autre que le propriétaire tente d'archiver la liste
- **THEN** l'accès est refusé

### Requirement: Désarchivage d'une liste
Le propriétaire SHALL pouvoir désarchiver une liste archivée, qui redevient une liste en cours.

#### Scenario: Désarchivage
- **WHEN** le propriétaire désarchive une liste
- **THEN** elle redevient modifiable et apparaît parmi les listes en cours

### Requirement: Cadeaux en lecture seule
Sur une liste archivée, le système MUST refuser l'ajout, la modification et la suppression d'un cadeau ainsi que le changement de statut. Le renommage, les personnes, les tags et le partage SHALL rester possibles.

#### Scenario: Ajout refusé
- **WHEN** le propriétaire ajoute un cadeau à une liste archivée
- **THEN** l'opération est refusée

#### Scenario: Changement de statut refusé
- **WHEN** le propriétaire change le statut d'un cadeau d'une liste archivée
- **THEN** l'opération est refusée

#### Scenario: Modification ou suppression refusée
- **WHEN** le propriétaire modifie ou supprime un cadeau d'une liste archivée
- **THEN** l'opération est refusée

#### Scenario: Renommage autorisé
- **WHEN** le propriétaire renomme une liste archivée
- **THEN** le renommage est accepté

### Requirement: Listes en cours séparées des archives
La page des listes SHALL présenter les listes en cours et les listes archivées du propriétaire dans deux sections distinctes.

#### Scenario: Séparation
- **WHEN** le propriétaire possède une liste en cours et une liste archivée
- **THEN** la première apparaît dans la section des listes en cours et la seconde dans la section Archives

### Requirement: Liste archivée invisible aux lecteurs
Une liste archivée SHALL être invisible pour les lecteurs auxquels elle est partagée : absente de leurs listes partagées et refusée à l'accès avec le même refus qu'une liste non accessible. Les partages MUST être conservés et redevenir actifs au désarchivage.

#### Scenario: Absence de la liste partagée
- **WHEN** une liste partagée est archivée
- **THEN** le lecteur ne la voit plus dans « Partagées avec moi »

#### Scenario: Accès direct refusé
- **WHEN** le lecteur ouvre l'adresse d'une liste archivée
- **THEN** l'accès est refusé comme pour une liste non accessible

#### Scenario: Retour au désarchivage
- **WHEN** le propriétaire désarchive la liste
- **THEN** le lecteur la revoit sans nouveau partage

### Requirement: Exclusion des alertes et totaux
Une liste archivée SHALL être exclue des alertes de remboursement et des totaux du dashboard.

#### Scenario: Alerte
- **WHEN** une liste archivée contient un cadeau susceptible de déclencher une alerte de remboursement
- **THEN** aucune alerte n'est produite pour cette liste

#### Scenario: Totaux
- **WHEN** le dashboard calcule les indicateurs budgétaires
- **THEN** les cadeaux des listes archivées n'y sont pas comptés

### Requirement: Archivage dans l'export et l'import
L'export SHALL inclure la date d'archivage des listes et le numéro de version du format SHALL être incrémenté.

#### Scenario: Round-trip
- **WHEN** une liste archivée est exportée puis importée
- **THEN** elle est toujours archivée avec la même date

#### Scenario: Ancien format
- **WHEN** un fichier d'un format antérieur est importé
- **THEN** l'import est refusé pour version incompatible, comme pour tout changement de schéma
