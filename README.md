# Developpement-Android-avec-JNI

##  Description
Ce laboratoire a pour objectif de découvrir l’intégration du code natif **C++** dans une application Android en utilisant **JNI (Java Native Interface)** et le **NDK (Native Development Kit)**.

L’application permet d’exécuter des fonctions natives écrites en C++ depuis Java.

---

##  Technologies utilisées

- Android Studio
- Java (Android)
- C++ (JNI)
- Android NDK
- CMake
- Gradle (Kotlin DSL)



##  Fonctionnalités implémentées

L’application propose 4 fonctions natives :

### 1️⃣ Message depuis C++
```
Hello from C++ via JNI !
```

### 2️⃣ Calcul de factorielle
```
factorial(10) → 3628800
```

### 3️⃣ Inversion de chaîne
```
JNI is powerful! → !lufrewop si INJ
```

### 4️⃣ Somme d’un tableau
```
[10, 20, 30, 40, 50] → 150
```

---

##  Résultat

L’application affiche :

```
Hello from C++ via JNI !
Factoriel de 10 = 3628800
Texte inverse : !lufrewop si INJ
Somme du tableau = 150

<img width="552" height="645" alt="1" src="https://github.com/user-attachments/assets/b3e66a9c-25d0-4623-bbe3-d0fc6593b86f" />


## Étapes principales du laboratoire

1. Création du projet Android avec support C++
2. Configuration de Gradle et CMake
3. Écriture du code natif en C++
4. Déclaration des méthodes natives en Java
5. Création de l’interface utilisateur (XML)
6. Compilation et exécution sur un émulateur
7. Vérification des logs via Logcat

---

##  Compilation et exécution

1. Ouvrir le projet dans Android Studio  
2. Synchroniser Gradle  
3. Lancer un émulateur ou connecter un téléphone  
4. Cliquer sur ▶️ Run  

---




##  Objectif pédagogique

- Comprendre JNI  
- Intégrer du code C++ dans Android  
- Manipuler le NDK et CMake  
- Relier Java et C++  

---

