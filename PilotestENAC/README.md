# Pilotest ENAC-EPL — application Android

Application Android native minimale avec un écran d'accueil personnalisé et une WebView vers la page officielle Pilotest ENAC-EPL.

## Écran d'accueil
- Identité visuelle ENAC Training.
- Présentation de la préparation EPL.
- Bouton « Commencer l'entraînement » qui ouvre la page Pilotest fournie.
- Raccourcis visuels Psychotechnique et Psychomoteur (ils sont informatifs ; l'accès aux exercices se fait sur le site officiel).
- Bouton « Accueil » dans la barre supérieure de la WebView pour revenir à l'écran d'accueil.

## WebView
- JavaScript, DOM Storage et cookies activés pour le fonctionnement du site et la connexion.
- Navigation interne conservée dans la WebView pour `pilotest.com` et ses sous-domaines.
- Liens vers les autres domaines ouverts dans le navigateur externe.
- Bouton Retour Android : navigation dans l'historique du site, puis retour à l'accueil.

## Compiler
1. Décompresser l'archive.
2. Ouvrir le dossier `PilotestENAC` dans Android Studio.
3. Laisser Gradle synchroniser et installer les composants SDK proposés.
4. Lancer sur un téléphone Android ou un émulateur.
5. Pour générer l'APK : **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

Connexion Internet nécessaire. L'application utilise le site officiel et ne contourne aucune connexion, aucun abonnement ni aucune protection de Pilotest.


## Build APK automatically with GitHub Actions

The archive includes `.github/workflows/build-apk.yml`. Push the project to a GitHub
repository (branch `main` or `master`), then open **Actions → Build Pilotest ENAC-EPL APK**.
You can also run it manually with **Run workflow**. When the run finishes, download the
`PilotestENAC-debug-apk` artifact; it contains `app-debug.apk`.

The workflow installs JDK 17, Gradle 8.9 and Android SDK 35, then runs `assembleDebug`.
