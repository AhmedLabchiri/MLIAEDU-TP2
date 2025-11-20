# 📘 TP Spring -- Injection de Dépendances (Spring DI)

## 🎯 Objectif du TP

Ce TP a pour objectif de comprendre :

-   Le concept d'**Injection de Dépendances (DI)**\
-   La gestion des **beans Spring**
-   L'utilisation des annotations **@Component**, **@Autowired**,
    **@Configuration**, **@ComponentScan**
-   La création d'une application structurée en couches (**DAO**,
    **Metier**, **Présentation**)

Le programme permet de tester une architecture simple où la couche
métier dépend d'une couche d'accès aux données (**DAO**).

------------------------------------------------------------------------

## 🧱 Architecture du projet

    springdi/
    │
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   ├── dao/
    │   │   │   │   ├── Daoimpl.java
    │   │   │   │   ├── Daoimpl2.java
    │   │   │   │   └── Idao.java
    │   │   │   │
    │   │   │   ├── metier/
    │   │   │   │   ├── Imetier.java
    │   │   │   │   └── MetierImpl.java
    │   │   │   │
    │   │   │   └── presentation/
    │   │   │       └── Presentation2.java
    │   │   │
    │   │   └── resources/
    │   │
    │   └── test/
    │       └── java/
    │           └── org.example/
    │               └── AppTest.java
    │
    ├── pom.xml
    └── .gitignore

------------------------------------------------------------------------

## 🏷️ Fonctionnement global

### **1. La couche DAO**

Contient l'interface `IDao` et deux implémentations possibles (dans le
cadre du TP) :

-   `DaoImpl`
-   `DaoImpl2`

Les classes DAO sont annotées avec :

``` java
@Component("dao")
public class DaoImpl implements IDao { ... }
```

------------------------------------------------------------------------

### **2. La couche Métier**

`MetierImpl` dépend d'un `IDao`.\
Exemple :

``` java
@Component
public class MetierImpl implements Imetier {

    @Autowired
    private IDao dao;

    @Override
    public double calcul() {
        return dao.getData() * 5;
    }
}
```

------------------------------------------------------------------------

### **3. La couche Présentation**

``` java
@Configuration
@ComponentScan(basePackages = {"dao","metier"})
public class Presentation2 {
    public static void main(String[] args){
        ApplicationContext context =
            new AnnotationConfigApplicationContext(Presentation2.class);

        Imetier metier = context.getBean(Imetier.class);
        System.out.println("Resultat = "+ metier.calcul());
    }
}
```

------------------------------------------------------------------------

## 🚀 Exécution du projet

### **Prérequis**

-   Java 17 ou +
-   Maven
-   IntelliJ IDEA

### **Lancer l'application**

Depuis IntelliJ :

    Run → Run 'Presentation2'

Ou en ligne de commande :

``` bash
mvn clean install
```

------------------------------------------------------------------------

## 🧠 Notions Spring utilisées

-   `@Component` → transforme une classe en **bean Spring**
-   `@Autowired` → injection automatique de dépendances
-   `@Configuration` → classe contenant la configuration Spring
-   `@ComponentScan` → indique où Spring doit chercher les beans
-   `ApplicationContext` → conteneur Spring gérant les objets

------------------------------------------------------------------------

## 📌 Résultat attendu

Exemple de sortie console :

    Resultat = 45.0

------------------------------------------------------------------------

## 👤 Auteur

Ahmed Labchiri -- Étudiant en Génie Logiciel\
TP sur l'architecture Spring et l'injection de dépendances.
