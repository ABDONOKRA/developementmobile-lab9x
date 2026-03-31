# LAB 9 : Consommer un Web Service PHP 8 avec Volley et Gson

Ce projet est une application Android permettant de gérer une liste d'étudiants en communiquant avec un serveur backend PHP et une base de données MySQL.

## 🎯 Objectifs
- Créer une base de données MySQL.
- Développer un Web Service PHP (CRUD partiel).
- Consommer les services via la bibliothèque **Volley**.
- Parser les réponses JSON avec **Gson**.
- Afficher les données dans une `ListView`.

## 🛠️ Technologies utilisées
- **Android Studio** (Java)
- **Volley** : Gestion des requêtes HTTP.
- **Gson** : Sérialisation/Désérialisation JSON.
- **XAMPP/LAMPP** : Serveur Apache & MySQL.
- **PHP 8** : Langage backend.
- **MySQL** : Base de données.

## 📂 Configuration Backend (Serveur)

### 1. Base de données
Créez une base de données nommée `school1` et exécutez le script SQL suivant :
```sql
CREATE TABLE Etudiant (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(50),
    prenom VARCHAR(50),
    ville VARCHAR(50),
    sexe VARCHAR(10)
);
```

### 2. Structure des fichiers PHP
Placez les fichiers dans `/opt/lampp/htdocs/projet/` :
- `connexion/Connexion.php` : Connexion PDO à MySQL.
- `classes/Etudiant.php` : Modèle de données.
- `dao/IDao.php` : Interface d'accès aux données.
- `service/EtudiantService.php` : Logique métier.
- `ws/createEtudiant.php` : Endpoint pour l'ajout.
- `ws/loadEtudiant.php` : Endpoint pour la lecture.

### 3. Permissions (Linux/Fedora)
Assurez-vous que le serveur a les droits d'accès :
```bash
sudo chown -R daemon:daemon /opt/lampp/htdocs/projet
sudo chmod -R 755 /opt/lampp/htdocs/projet
```

## 📱 Configuration Android

### 1. Permissions & Network Security
Le fichier `AndroidManifest.xml` inclut :
- `android.permission.INTERNET`
- `android:usesCleartextTraffic="true"` (pour autoriser le HTTP local).

### 2. Connexion au serveur
- **Émulateur** : Utilisez l'IP `10.0.2.2` pour pointer vers le localhost du PC.
- **Appareil réel** : Utilisez l'adresse IP locale de votre machine (ex: `192.168.1.x`).

## 🚀 Comment lancer le projet ?
1. Démarrez **Apache** et **MySQL** via le panneau XAMPP.
2. Importez le projet dans **Android Studio**.
3. Synchronisez Gradle.
4. Lancez l'application sur un émulateur ou un smartphone.

## 📺 Démo Vidéo
https://github.com/ABDONOKRA/developementmobile-lab9x/issues/1


