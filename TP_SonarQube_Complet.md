# TP : Mise en place et Analyse avec SonarQube

## Objectif de l’activité
Mettre en place SonarQube en local (Docker), créer un projet, générer un token, lancer l’analyse d’un projet Java Maven, puis interpréter les résultats (Quality Gate, bugs, odeurs de code, vulnérabilités, couverture…).

---

## Étape 1 — Démarrer SonarQube en local (Docker)

### 1.1 Créer les volumes Docker (persistance)
Ces volumes gardent les données SonarQube entre les redémarrages (plugins, logs, index…).

**Commande (Windows / Linux / Mac) :**
```powershell
docker volume create sonarqube_data
docker volume create sonarqube_logs
docker volume create sonarqube_extensions
```

> [!NOTE]
> Sans volumes, tout est perdu quand le conteneur est supprimé (projets, règles, historiques…).

### 1.2 Lancer SonarQube
Nous utiliserons l'édition **Community LTS**.

**Commande :**
```powershell
docker run -d --name sonarqube -p 9000:9000 `
  -v sonarqube_data:/opt/sonarqube/data `
  -v sonarqube_logs:/opt/sonarqube/logs `
  -v sonarqube_extensions:/opt/sonarqube/extensions `
  sonarqube:lts-community
```

> [!TIP]
> Si le port 9000 est occupé, utilisez `-p 9001:9000` et accédez à `http://localhost:9001`.

### 1.3 Vérifier l’accès web
Ouvrir : [http://localhost:9000](http://localhost:9000)
- **Identifiants par défaut :** `admin` / `admin`
- SonarQube vous demandera de changer le mot de passe immédiatement.

---

## Étape 2 — Comprendre l’écran “Overview” et le Quality Gate

Le tableau de bord affiche si le projet respecte les critères minimaux (bugs, vulnérabilités, coverage, duplications).

- **Quality Gate Failed :** Trop de bugs ou couverture insuffisante.
- **Quality Gate Passed :** Conditions satisfaites.

> [!IMPORTANT]
> L'objectif n'est pas "zéro problème" immédiat, mais de corriger les **Bugs** et **Vulnérabilités** en priorité.

---

## Étape 3 — Créer un projet SonarQube (Mode Manuel)

1. Aller dans **Projects** (barre du haut).
2. Cliquer sur **Create Project** -> **Manually**.
3. Renseigner les informations suivantes :
   - **Project display name :** `Student_Project`
   - **Project key :** `student-project-key`

---

## Étape 4 — Choisir “Analyser localement”

Une fois le projet créé, SonarQube propose plusieurs méthodes d'analyse. Choisissez **Locally**.

---

## Étape 5 — Générer un token (Obligatoire)

1. Donnez un nom au token (ex: `ProjectToken`).
2. Définissez une expiration (ex: 30 jours).
3. Cliquez sur **Generate** et **copiez précieusement le token**.

---

## Étape 6 — Choisir le scanner Maven et exécuter l’analyse

### 6.1 Préparation du projet
Assurez-vous d'avoir un projet Maven prêt. Vous pouvez utiliser le dossier `student-project` créé pour ce TP.

### 6.2 Exécuter la commande
Ouvrez un terminal dans le dossier `student-project` (où se trouve le `pom.xml`) et lancez la commande suivante (remplacez `VOTRE_TOKEN` par le token généré) :

**Commande (Windows PowerShell) :**
```powershell
mvn clean verify sonar:sonar `
  -Dsonar.projectKey=student-project-key `
  -Dsonar.host.url=http://localhost:9000 `
  -Dsonar.login=VOTRE_TOKEN
```

---

## Étape 7 — Consulter les résultats

Retournez sur l'interface SonarQube :
- **Issues :** Liste détaillée des Bugs, Code Smells, etc.
- **Security Hotspots :** Points de sécurité à valider.
- **Measures :** Métriques de complexité et duplication.
- **Code :** Visualisation des lignes de code posant problème.

---

## Dépannage (Problèmes fréquents)
- **401 Unauthorized :** Token invalide ou expiré.
- **Connection refused :** Vérifiez que Docker tourne et que l'URL est correcte.
- **Analyse lente :** Attendez que SonarQube ait fini son initialisation après le démarrage du conteneur.
