# Charte de collaboration

## Convention de nommage des branches
- `main` : branche principale
- `feature/<sujet>` : nouvelle fonctionnalité
- `fix/<sujet>` : correction
- `docs/<sujet>` : documentation

## Règles de commits
- Un commit = une modification ciblée
- Message explicite

## Critères de revue
- Le changement est clair et limité à un sujet
- Aucun secret ni fichier inutile

## Traitement des conflits
- `git pull --rebase origin main`
- Résoudre les conflits dans les fichiers, puis `git add`
- `git rebase --continue`, puis pousser

## Definition of Done
- Travail fait dans une branche
- Commits explicites
- Changement relu, fusionné dans `main` et publié
