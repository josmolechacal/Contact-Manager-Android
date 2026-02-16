# Architecture de l'Application

## 🏗️ Architecture MVVM (Modèle-Vue-ViewModel)

Cette application utilise une architecture simplifiée basée sur les bonnes pratiques Android.

## 📦 Structure des Packages

### `model/`
Contient les classes de données (POJO - Plain Old Java Objects)
- **Contact.java**: Représente un contact avec ses attributs (id, nom, téléphone, email, adresse, timestamp)

### `adapter/`
Contient les adaptateurs pour les RecyclerView
- **ContactAdapter.java**: Gère l'affichage de la liste des contacts et les interactions (clic, édition, suppression)

### Activités Principales

#### **MainActivity.java**
- **Rôle**: Écran principal de l'application
- **Responsabilités**:
  - Afficher la liste des contacts
  - Écouter les changements en temps réel de Firebase
  - Gérer la navigation vers les autres écrans
  - Gérer la suppression de contacts

#### **AddEditContactActivity.java**
- **Rôle**: Écran pour ajouter ou modifier un contact
- **Responsabilités**:
  - Validation des données entrées
  - Ajouter un nouveau contact dans Firebase
  - Mettre à jour un contact existant
  - Gestion des champs obligatoires

#### **ContactDetailsActivity.java**
- **Rôle**: Écran de détails d'un contact
- **Responsabilités**:
  - Afficher toutes les informations d'un contact
  - Permettre d'appeler le contact
  - Permettre d'envoyer un email

## 🔥 Intégration Firebase

### Firebase Realtime Database
L'application utilise Firebase Realtime Database pour:
- **Stockage des données**: Tous les contacts sont stockés dans le cloud
- **Synchronisation en temps réel**: Les changements sont reflétés instantanément
- **Pas de backend nécessaire**: Firebase gère tout automatiquement

### Structure des Données Firebase
```
root/
└── contacts/
    ├── -NxxxxxxxxxxxX/
    │   ├── name: String
    │   ├── phone: String
    │   ├── email: String
    │   ├── address: String
    │   └── timestamp: Long
    └── -NyyyyyyyyyyyY/
        └── ...
```

### Opérations CRUD

#### **Create (Créer)**
```java
String key = databaseReference.push().getKey();
databaseReference.child(key).setValue(contact);
```

#### **Read (Lire)**
```java
databaseReference.addValueEventListener(new ValueEventListener() {
    @Override
    public void onDataChange(@NonNull DataSnapshot snapshot) {
        // Traiter les données
    }
});
```

#### **Update (Mettre à jour)**
```java
databaseReference.child(contactId).setValue(contact);
```

#### **Delete (Supprimer)**
```java
databaseReference.child(contactId).removeValue();
```

## 🎨 Interface Utilisateur

### Material Design Components
- **FloatingActionButton**: Bouton pour ajouter un contact
- **RecyclerView**: Liste scrollable des contacts
- **CardView**: Carte pour chaque contact
- **TextInputLayout**: Champs de saisie avec Material Design

### Layouts
- **activity_main.xml**: Layout principal avec RecyclerView
- **item_contact.xml**: Layout d'un élément de la liste
- **activity_add_edit_contact.xml**: Formulaire d'ajout/édition
- **activity_contact_details.xml**: Écran de détails

## 🔄 Flux de Données

### Ajout d'un Contact
```
User Input → Validation → Firebase Database → Listener → Update UI
```

### Modification d'un Contact
```
Click Edit → Load Data → User Modifies → Save → Firebase → Update UI
```

### Suppression d'un Contact
```
Click Delete → Confirmation Dialog → Firebase Remove → Listener → Update UI
```

## 📱 Permissions

### Déclarées dans AndroidManifest.xml
- **INTERNET**: Pour se connecter à Firebase
- **ACCESS_NETWORK_STATE**: Pour vérifier la connexion

### Permissions Implicites
- **CALL_PHONE**: Via Intent.ACTION_DIAL (pas besoin de permission)
- **SEND_EMAIL**: Via Intent.ACTION_SENDTO (pas besoin de permission)

## 🔐 Sécurité

### Mode Développement (Actuel)
- Règles Firebase en mode "test"
- Lecture/Écriture ouvertes à tous

### Recommandations pour Production
1. Implémenter Firebase Authentication
2. Règles de sécurité strictes:
```json
{
  "rules": {
    "contacts": {
      "$uid": {
        ".read": "$uid === auth.uid",
        ".write": "$uid === auth.uid"
      }
    }
  }
}
```

## 🧪 Tests

### Tests Manuels à Effectuer
1. ✅ Ajouter un contact avec tous les champs
2. ✅ Ajouter un contact avec seulement les champs obligatoires
3. ✅ Modifier un contact existant
4. ✅ Supprimer un contact
5. ✅ Vérifier la synchronisation entre plusieurs appareils
6. ✅ Tester sans connexion Internet
7. ✅ Appeler un contact
8. ✅ Envoyer un email à un contact

## 📈 Évolutions Futures

### Fonctionnalités Additionnelles
- [ ] Authentification utilisateur (Firebase Auth)
- [ ] Recherche et filtrage
- [ ] Import/Export de contacts
- [ ] Photos de profil
- [ ] Cache local (Room Database)
- [ ] Mode hors ligne avec synchronisation
- [ ] Groupes de contacts
- [ ] Favoris
- [ ] Historique des modifications

### Améliorations Techniques
- [ ] Utiliser ViewModel et LiveData
- [ ] Implémenter Repository Pattern
- [ ] Ajouter des tests unitaires
- [ ] Utiliser Kotlin Coroutines
- [ ] Migration vers Jetpack Compose

## 🛠️ Outils de Développement

### Android Studio
- Version recommandée: Arctic Fox ou supérieure
- SDK minimum: API 24 (Android 7.0)
- SDK cible: API 34 (Android 14)

### Gradle
- Gradle: 8.1.0
- Gradle Plugin: 8.1.0

### Bibliothèques Principales
- Firebase BOM: 32.5.0
- AppCompat: 1.6.1
- Material Components: 1.10.0
- RecyclerView: 1.3.2

## 📚 Ressources

### Documentation Officielle
- [Firebase Android](https://firebase.google.com/docs/android/setup)
- [Material Design](https://material.io/develop/android)
- [Android Developers](https://developer.android.com)

### Tutoriels Utiles
- Firebase Realtime Database
- RecyclerView et Adapters
- Material Design Components
- Android Intents

---

**Cette architecture est évolutive et peut être améliorée selon les besoins du projet.**
