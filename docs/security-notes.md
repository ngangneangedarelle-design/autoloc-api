# Security Notes - AutoLoc API

## 1. Route Rules

Configuration dans `SecurityConfig.java` avec `SecurityFilterChain` :

| Route | Accès | Résultat |
| :--- | :--- | :--- |
| `/api/public/**` | `permitAll()` | Tout le monde, même sans connexion |
| `/api/admin/**` | `hasRole("ADMIN")` | Seulement ADMIN |
| `/api/**` | `hasAnyRole("USER", "ADMIN")` | Il faut être connecté |
| Autre route | `authenticated()` | Il faut être connecté |

Authentification par **HTTP Basic Auth** : le client envoie `username:password` dans le header `Authorization` à chaque requête.

Utilisateurs en mémoire pour l'exercice :
- `student / student123` -> ROLE_USER
- `admin / admin123` -> ROLE_ADMIN

Ces identifiants sont uniquement pour le cours, à ne jamais utiliser en production.

## 2. Pourquoi `/api/admin/**` doit être avant `/api/**` ?

Spring Security teste les règles **dans l'ordre, de haut en bas**, et il s'arrête à la première règle qui correspond.

Si on mettait `/api/**` en premier :
- Une requête vers `/api/admin/report` correspondrait d'abord à `/api/**`
- Donc elle serait acceptée avec juste ROLE_USER
- La règle ADMIN ne serait jamais atteinte

En mettant `/api/admin/**` avant, on s'assure que la règle la plus spécifique est vérifiée en premier. C'est la règle : **du plus spécifique au plus général**.

## 3. 401 Unauthorized vs 403 Forbidden

Ce sont deux erreurs très différentes :

- **401 Unauthorized** = "Je ne sais pas qui tu es"
    - Tu n'es pas connecté, ou ton mot de passe est faux.
    - Exemple : `GET /api/hello` sans auth -> 401
    - Exemple : `GET /api/admin/report` sans auth -> 401

- **403 Forbidden** = "Je sais qui tu es, mais tu n'as pas le droit"
    - Tu es bien connecté, mais ton rôle ne suffit pas.
    - Exemple : `GET /api/admin/report` avec `student / student123` -> 403
    - Le USER est authentifié, mais il n'est pas ADMIN.

En résumé : 401 = problème d'authentification, 403 = problème d'autorisation.

## 4. Pourquoi les mots de passe sont encodés avec BCrypt ?

On ne stocke jamais un mot de passe en clair, même en mémoire.

- **BCrypt** est un algorithme de hachage à sens unique : on ne peut pas retrouver le mot de passe à partir du hash.
- Il ajoute un `salt` aléatoire à chaque fois, donc deux fois le même mot de passe donnent deux hash différents.
- Il est volontairement lent pour ralentir les attaques par force brute.

Dans le code :
```java
@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}