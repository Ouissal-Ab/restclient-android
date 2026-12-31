# RestClient : gestion de comptes bancaires

## Objectif

Créer une application Android qui permet de gérer des comptes bancaires en communiquant avec un serveur. L'utilisateur peut :

- afficher la liste des comptes, au format JSON ou XML ;
- ajouter un compte ;
- modifier un compte ;
- supprimer un compte.

## Captures d'écran

### 1. Liste des comptes au format JSON

<img src="Screenshots/Image1.png" width="250" alt="Liste des comptes au format JSON">

Écran principal à l'ouverture de l'application. Le format JSON est sélectionné. Chaque compte affiche son identifiant, son solde, son type et sa date de création, avec les boutons **Modifier** et **Supprimer**.

### 2. Ajout d'un compte

<img src="Screenshots/Image2.png" width="250" alt="Fenêtre d'ajout d'un compte">

Le bouton **+** ouvre la fenêtre « Ajouter un compte ». L'utilisateur saisit le solde (ici 1500) et choisit le type du compte : COURANT ou EPARGNE.

### 3. Liste après l'ajout, au format XML

<img src="Screenshots/Image3.png" width="250" alt="Liste après l'ajout, au format XML">

Le nouveau compte (ID 5, solde 1500.00, type COURANT) apparaît à la fin de la liste. Le format XML est sélectionné.

### 4. Modification d'un compte

<img src="Screenshots/Image4.png" width="250" alt="Fenêtre de modification d'un compte">

Le bouton **Modifier** ouvre la fenêtre « Modifier un compte ». Le solde du compte 5 est remplacé par 2000 et son type par EPARGNE.

### 5. Liste après la modification

<img src="Screenshots/Image5.png" width="250" alt="Liste après la modification">

Le compte 5 affiche ses nouvelles valeurs : solde 2000.00 et type EPARGNE. Son identifiant et sa date de création n'ont pas changé.

### 6. Confirmation de suppression

<img src="Screenshots/Image6.png" width="250" alt="Confirmation de suppression">

Le bouton **Supprimer** affiche une demande de confirmation, pour éviter une suppression par erreur. L'utilisateur choisit **Oui** ou **Non**.

### 7. Liste après la suppression

<img src="Screenshots/Image7.png" width="250" alt="Liste après la suppression">

Le compte 5 a été supprimé et n'apparaît plus dans la liste, qui se termine maintenant par le compte 4.