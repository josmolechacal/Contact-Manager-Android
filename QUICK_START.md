# 🚀 Guide de Démarrage Rapide

## En 5 Minutes !

### 1️⃣ Ouvrir le Projet (1 min)
```
Android Studio → File → Open → Sélectionner le dossier ContactManagerApp
```

### 2️⃣ Créer un Projet Firebase (2 min)
1. Aller sur https://console.firebase.google.com/
2. Cliquer "Ajouter un projet"
3. Nom: "ContactManager" → Créer

### 3️⃣ Configurer Firebase pour Android (1 min)
1. Cliquer sur l'icône Android dans Firebase Console
2. Nom du package: `com.example.contactmanager`
3. Télécharger `google-services.json`
4. **Remplacer** le fichier `app/google-services.json` existant

### 4️⃣ Activer Realtime Database (30 sec)
1. Menu Firebase → Realtime Database
2. "Créer une base de données"
3. Choisir "Mode test"
4. Créer

### 5️⃣ Lancer l'App (30 sec)
1. Connecter votre téléphone ou lancer un émulateur
2. Cliquer sur Run ▶️
3. C'est prêt ! 🎉

## ⚠️ Point Important

**N'oubliez pas de remplacer le fichier `google-services.json` !**

Sans cela, l'application ne pourra pas se connecter à Firebase.

## 🎯 Premiers Tests

1. Appuyer sur le bouton "+" en bas à droite
2. Ajouter un contact de test:
   - Nom: Test User
   - Téléphone: 0612345678
   - Email: test@example.com
3. Sauvegarder

Votre premier contact apparaîtra dans la liste ! 🎊

## 📱 Fonctionnalités à Tester

- ✏️ Modifier un contact (icône crayon)
- 🗑️ Supprimer un contact (icône poubelle)
- 👁️ Voir les détails (cliquer sur le contact)
- 📞 Appeler (depuis les détails)
- ✉️ Envoyer un email (depuis les détails)

## 🆘 Problème ?

### L'app crash au démarrage
→ Vérifiez que vous avez bien remplacé `google-services.json`

### Les contacts ne s'affichent pas
→ Vérifiez votre connexion Internet
→ Vérifiez que Realtime Database est en "Mode test"

### Erreur Gradle
→ Build → Clean Project
→ Build → Rebuild Project

---

**Besoin d'aide ? Consultez le README.md complet !**
