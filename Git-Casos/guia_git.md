# Guía rápida de Git (para entrega de casos POO)

## Objetivo
Explicar paso a paso cómo crear el repositorio local, realizar commits, trabajar con ramas y publicar en GitHub.

## Inicializar repositorio local
```bash
cd POO-Git-Casos
git init
git add .
git commit -m "Inicial: estructura del repositorio y casos"
```
- Añadir `.gitignore` para evitar subir archivos compilados (`*.class`) y archivos temporales.

## Flujo básico (branching)
```bash
# crear nueva rama para una funcionalidad
git checkout -b feature/caso3-cuenta
# trabajar, agregar cambios y commit
git add caso3/CuentaBancaria.java
git commit -m "feat(caso3): implementar lógica de depósito y retiro con validación"
# volver a main y fusionar
git checkout main
git merge --no-ff feature/caso3-cuenta -m "merge: feature/caso3-cuenta"
```
## Subir a GitHub (asumiendo que ya existe el repo remoto)
```bash
git remote add origin https://github.com/usuario/POO-Git-Casos.git
git push -u origin main
# para ramas de trabajo
git push origin feature/caso3-cuenta
```
## Ver historial y estado
```bash
git status
git log --oneline --graph --decorate --all
git diff HEAD~1..HEAD
```
