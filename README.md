# Application de Gestion de Contacts avec Firebase

## 📱 Description
Application Android complète de gestion de contacts avec Firebase Realtime Database. Permet d'ajouter, modifier, supprimer et visualiser des contacts avec leurs informations (nom, téléphone, email, adresse).

## ✨ Fonctionnalités
- ✅ Ajouter de nouveaux contacts
- ✅ Modifier les contacts existants
- ✅ Supprimer des contacts avec confirmation
- ✅ Voir les détails d'un contact
- ✅ Appeler directement depuis l'application
- ✅ Envoyer un email depuis l'application
- ✅ Synchronisation en temps réel avec Firebase
- ✅ Interface Material Design moderne
- ✅ Liste vide avec message informatif

## 🛠️ Technologies Utilisées
- Java
- Firebase Realtime Database
- Android SDK
- Material Design Components
- RecyclerView
- CardView

## 📋 Prérequis
- Android Studio Arctic Fox ou version ultérieure
- JDK 8 ou supérieur
- Compte Firebase (gratuit)
- Appareil Android ou émulateur (API 24+)

## 🚀 Installation et Configuration

### Étape 1: Cloner/Importer le Projet
1. Ouvrir Android Studio
2. File → Open → Sélectionner le dossier `ContactManagerApp`
3. Attendre la synchronisation Gradle

### Étape 2: Configurer Firebase

#### A. Créer un Projet Firebase
1. Aller sur [Firebase Console](https://console.firebase.google.com/)
2. Cliquer sur "Ajouter un projet"
3. Nommer votre projet (ex: "Contact Manager")
4. Désactiver Google Analytics (optionnel)
5. Cliquer sur "Créer le projet"

#### B. Ajouter l'Application Android
1. Dans la console Firebase, cliquer sur l'icône Android
2. Entrer le nom du package: `com.example.contactmanager`
3. Télécharger le fichier `google-services.json`
4. **IMPORTANT**: Remplacer le fichier `app/google-services.json` par celui téléchargé

#### C. Configurer Realtime Database
1. Dans Firebase Console, aller dans "Realtime Database"
2. Cliquer sur "Créer une base de données"
3. Choisir un emplacement (ex: europe-west1)
4. Commencer en "Mode test" (pour le développement)

**Règles de sécurité pour le mode test:**
```json
{
  "rules": {
    ".read": true,
    ".write": true
  }
}
```

**⚠️ IMPORTANT**: Ces règles sont pour le développement uniquement! Pour la production, utilisez:
```json
{
  "rules": {
    "contacts": {
      ".read": "auth != null",
      ".write": "auth != null",
      "$contactId": {
        ".validate": "newData.hasChildren(['name', 'phone', 'timestamp'])"
      }
    }
  }
}
```

### Étape 3: Structure de la Base de Données
La structure Firebase sera automatiquement créée:
```
contacts/
  ├─ -NxxxxxxxxxxxX/
  │   ├─ name: "John Doe"
  │   ├─ phone: "0612345678"
  │   ├─ email: "john@example.com"
  │   ├─ address: "123 Rue de Paris"
  │   └─ timestamp: 1234567890
  └─ -NyyyyyyyyyyyY/
      └─ ...
```

## 🎮 Utilisation

### Lancer l'Application
1. Connecter un appareil Android ou lancer un émulateur
2. Cliquer sur le bouton "Run" dans Android Studio
3. Sélectionner votre appareil
4. L'application se lancera automatiquement

### Fonctionnalités Principales

#### Ajouter un Contact
1. Appuyer sur le bouton "+" (FAB)
2. Remplir le nom et le téléphone (obligatoires)
3. Optionnellement: email et adresse
4. Appuyer sur "Enregistrer"

#### Modifier un Contact
1. Dans la liste, cliquer sur l'icône "crayon" d'un contact
2. Modifier les informations
3. Appuyer sur "Mettre à jour"

#### Supprimer un Contact
1. Dans la liste, cliquer sur l'icône "corbeille"
2. Confirmer la suppression

#### Voir les Détails
1. Cliquer sur un contact dans la liste
2. Utiliser les boutons "Appeler" ou "Email" pour interagir

## 📁 Structure du Projet
```
ContactManagerApp/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/contactmanager/
│   │       │   ├── adapter/
│   │       │   │   └── ContactAdapter.java
│   │       │   ├── model/
│   │       │   │   └── Contact.java
│   │       │   ├── MainActivity.java
│   │       │   ├── AddEditContactActivity.java
│   │       │   └── ContactDetailsActivity.java
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   ├── activity_add_edit_contact.xml
│   │       │   │   ├── activity_contact_details.xml
│   │       │   │   └── item_contact.xml
│   │       │   └── values/
│   │       │       ├── strings.xml
│   │       │       ├── colors.xml
│   │       │       └── themes.xml
│   │       └── AndroidManifest.xml
│   ├── build.gradle
│   └── google-services.json
├── build.gradle
└── settings.gradle
```

## 🔧 Dépannage

### Problème: Erreur de synchronisation Gradle
**Solution**: 
- Vérifier la connexion Internet
- File → Invalidate Caches / Restart
- Build → Clean Project puis Build → Rebuild Project

### Problème: Firebase ne se connecte pas
**Solution**:
- Vérifier que `google-services.json` est dans `app/`
- Vérifier le nom du package dans `build.gradle`
- Vérifier que les règles de la base de données autorisent l'accès

### Problème: L'application crash au démarrage
**Solution**:
- Vérifier les logs dans Logcat (Android Studio)
- Vérifier que Firebase est correctement configuré
- Vérifier les permissions dans AndroidManifest.xml

### Problème: Les contacts ne s'affichent pas
**Solution**:
- Vérifier la connexion Internet
- Vérifier dans Firebase Console que les données existent
- Vérifier les règles de sécurité Firebase

## 📊 Testez avec des Données Exemple

Vous pouvez ajouter manuellement des données de test dans Firebase Console:

1. Aller dans Realtime Database
2. Cliquer sur "+"
3. Ajouter cette structure:
```json
{
  "contacts": {
    "contact1": {
      "name": "Marie Dupont",
      "phone": "0612345678",
      "email": "marie@example.com",
      "address": "10 Rue de la Paix, Paris",
      "timestamp": 1704067200000
    },
    "contact2": {
      "name": "Pierre Martin",
      "phone": "0687654321",
      "email": "pierre@example.com",
      "address": "25 Avenue des Champs, Lyon",
      "timestamp": 1704067200000
    }
  }
}
```

## 🔐 Sécurité (Pour Production)

Pour une application en production, implémentez:
1. **Firebase Authentication** pour gérer les utilisateurs
2. **Règles de sécurité strictes** dans Firebase
3. **Validation des données** côté client et serveur
4. **Chiffrement des données sensibles**

## 📝 Améliorations Possibles

- Recherche de contacts
- Tri des contacts (par nom, date)
- Import/Export de contacts
- Photos de profil
- Groupes de contacts
- Partage de contacts
- Sauvegarde locale (Room Database)
- Mode hors ligne
- Thème sombre/clair

## 📞 Support

Pour toute question:
- Vérifier la documentation Firebase
- Consulter Stack Overflow
- Vérifier les logs dans Logcat

## 📄 Licence

Ce projet est fourni à des fins éducatives.

---

**Bon développement! 🚀**
