# Projet Gacha — README de lancement

## Contenu fourni

- `imports/auth_users.json` : jeu d'utilisateurs de test pour l'API Auth
- `imports/invocation_catalog.json` : catalogue d'invocation de test
- `imports/players.json` : exemple de joueurs si l'API Joueur utilise MongoDB
- `imports/monsters.json` : exemple de monstres si l'API Monstres utilise MongoDB

## Prérequis

- Java 21
- Maven
- Docker Desktop
- Docker Compose

## Structure attendue

À la racine du projet :

- `ApiAuth/`
- `ApiJoueur/`
- `ApiMonstres/`
- `ApiInvocation/`
- `docker-dev-env/docker-compose.yml`

## 1. Compiler les 4 APIs

Depuis la racine du projet :

### API Auth
```bash
cd ApiAuth
mvn clean package
```

### API Joueur
```bash
cd ../ApiJoueur
mvn clean package
```

### API Monstres
```bash
cd ../ApiMonstres
mvn clean package
```

### API Invocation
```bash
cd ../ApiInvocation
mvn clean package
```

## 2. Lancer le projet avec Docker Compose

Depuis le dossier contenant le `docker-compose.yml` :

```bash
docker compose up --build
```

## 3. Vérifier que les conteneurs tournent

```bash
docker compose ps
```

Les services attendus sont :

- `api-auth`
- `api-joueur`
- `api-monstres`
- `api-invocation`
- `mongo-auth`
- `mongo-joueur`
- `mongo-monstres`
- `mongo-invocation`

## 4. Importer les données Mongo de test

### 4.1 API Auth

Connexion au conteneur Mongo Auth :

```bash
docker exec -it mongo-auth mongosh -u mongoadmin -p password --authenticationDatabase admin
```

Puis dans Mongo :

Comme `mongosh` n'accepte pas directement un fichier JSON brut en `insertMany`, le plus simple est souvent de copier-coller le contenu de `imports/auth_users.json` dans la commande :

```javascript
use authdb
db.auth_users.insertMany([
  { _id: "alice", password: "alice123" },
  { _id: "bob", password: "bob123" },
  { _id: "charlie", password: "charlie123" }
])
```

### 4.2 API Invocation

```bash
docker exec -it mongo-invocation mongosh -u mongoadmin -p password --authenticationDatabase admin
```

Puis :

```javascript
use invocationdb
db.invocation_catalog.drop()
```

Ensuite copier-coller le contenu du fichier `imports/invocation_catalog.json` dans :

```javascript
db.invocation_catalog.insertMany([
  {
    "_id": 1,
    "element": "FIRE",
    "hp": 1200,
    "atk": 450,
    "def": 300,
    "vit": 85,
    "skills": [
      {
        "num": 1,
        "dmg": 125,
        "ratio": { "stat": "ATK", "percent": 25.0 },
        "cooldown": 0,
        "lvlMax": 5
      },
      {
        "num": 2,
        "dmg": 250,
        "ratio": { "stat": "ATK", "percent": 27.5 },
        "cooldown": 2,
        "lvlMax": 7
      },
      {
        "num": 3,
        "dmg": 425,
        "ratio": { "stat": "ATK", "percent": 40.0 },
        "cooldown": 5,
        "lvlMax": 5
      }
    ],
    "lootRate": 0.3
  },
  {
    "_id": 2,
    "element": "WIND",
    "hp": 1500,
    "atk": 200,
    "def": 450,
    "vit": 80,
    "skills": [
      {
        "num": 1,
        "dmg": 200,
        "ratio": { "stat": "DEF", "percent": 10.0 },
        "cooldown": 0,
        "lvlMax": 4
      },
      {
        "num": 2,
        "dmg": 315,
        "ratio": { "stat": "DEF", "percent": 17.5 },
        "cooldown": 2,
        "lvlMax": 5
      },
      {
        "num": 3,
        "dmg": 525,
        "ratio": { "stat": "DEF", "percent": 20.0 },
        "cooldown": 6,
        "lvlMax": 7
      }
    ],
    "lootRate": 0.3
  },
  {
    "_id": 3,
    "element": "WATER",
    "hp": 2500,
    "atk": 150,
    "def": 200,
    "vit": 70,
    "skills": [
      {
        "num": 1,
        "dmg": 150,
        "ratio": { "stat": "HP", "percent": 5.0 },
        "cooldown": 0,
        "lvlMax": 7
      },
      {
        "num": 2,
        "dmg": 350,
        "ratio": { "stat": "HP", "percent": 7.0 },
        "cooldown": 2,
        "lvlMax": 4
      },
      {
        "num": 3,
        "dmg": 250,
        "ratio": { "stat": "ATK", "percent": 12.0 },
        "cooldown": 5,
        "lvlMax": 5
      }
    ],
    "lootRate": 0.3
  },
  {
    "_id": 4,
    "element": "WATER",
    "hp": 1200,
    "atk": 550,
    "def": 350,
    "vit": 80,
    "skills": [
      {
        "num": 1,
        "dmg": 150,
        "ratio": { "stat": "ATK", "percent": 27.5 },
        "cooldown": 0,
        "lvlMax": 6
      },
      {
        "num": 2,
        "dmg": 285,
        "ratio": { "stat": "ATK", "percent": 27.5 },
        "cooldown": 2,
        "lvlMax": 9
      },
      {
        "num": 3,
        "dmg": 550,
        "ratio": { "stat": "ATK", "percent": 60.0 },
        "cooldown": 4,
        "lvlMax": 4
      }
    ],
    "lootRate": 0.1
  }
])
```


## 5. URLs des APIs

- API Auth : `http://localhost:8081`
- API Joueur : `http://localhost:8082`
- API Monstres : `http://localhost:8083`
- API Invocation : `http://localhost:8084`

- Interface web : `http://localhost:8084/index.html`

## 6. Scénario de test avec le cmd

### Étape 1 — Connexion

```bash
curl -X POST http://localhost:8081/auth/login -H "Content-Type: application/json" -d "{\"username\":\"alice\",\"password\":\"alice123\"}"
```

La réponse doit contenir un token.

### Étape 2 — Validation du token

```bash
curl -X POST http://localhost:8081/auth/validate -H "Authorization: Bearer TON_TOKEN"
```

### Étape 3 — Profil joueur

```bash
curl http://localhost:8082/joueur/me -H "Authorization: Bearer TON_TOKEN"
```

### Étape 4 — Invocation

```bash
curl -X POST http://localhost:8084/invocations/me -H "Authorization: Bearer TON_TOKEN"
```

### Étape 5 — Historique

```bash
curl http://localhost:8084/invocations/me -H "Authorization: Bearer TON_TOKEN"
```

### Étape 6 — Monstres du joueur

```bash
curl http://localhost:8082/joueur/me/monsters -H "Authorization: Bearer TON_TOKEN"
```

### Étape 7 — Détail des monstres

```bash
curl http://localhost:8083/monsters/me -H "Authorization: Bearer TON_TOKEN"
```

## 7. Remarques utiles

- Le catalogue d'invocation doit être rempli, sinon l'API Invocation renvoie `Catalog is empty`.
- Les valeurs d'énumération doivent respecter la casse attendue par Java :
  - `FIRE`, `WATER`, `WIND`
  - `ATK`, `DEF`, `HP`, etc.
- Si le front web ne fonctionne pas depuis le navigateur, vérifier que le CORS est autorisé sur les contrôleurs.

