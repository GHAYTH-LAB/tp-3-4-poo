# Exercice 1 – Formes géométriques : réponses

## 1.1 Les valeurs et méthodes de l'interface

- `PI` est automatiquement `public static final` : c'est une constante accessible depuis l'interface.
- `surface()` et `perimetre()` sont automatiquement `public abstract`.
- `afficherInfos()` est publique. Comme elle a un corps, les classes qui implémentent `Forme` peuvent l'utiliser directement.

## 1.2 Si on retire `public` dans `Cercle`

Le compilateur signale que `surface()` dans `Cercle` ne peut pas réduire la visibilité de la méthode déclarée dans `Forme`. Les méthodes d'interface étant publiques, leur implémentation doit l'être aussi.

## 1.3 La méthode `default`

`Cercle` et `Rectangle` héritent de `afficherInfos()` et n'ont pas besoin de la réécrire.

## 1.4 Pourquoi `new Forme()` ne fonctionne pas

Une interface ne peut pas être instanciée : il faut créer un objet d'une classe qui l'implémente.

## 1.5 Questions de réflexion

**Pourquoi `surface()` et `perimetre()` n'ont-elles pas de corps ?**

Le calcul varie selon la forme. L'interface annonce ce que chaque forme doit savoir faire ; `Cercle` et `Rectangle` précisent comment le faire.

**Pourquoi ne peut-on pas écrire `new Forme()` ?**

`Forme` décrit un contrat, mais ne fournit pas les calculs nécessaires pour toutes les formes. On crée donc un objet d'une classe concrète qui implémente ce contrat.

**Quel est l'avantage d'un tableau de `Forme` ?**

On peut ranger plusieurs types de formes dans le même tableau et les parcourir de la même façon. Si on ajoute un `Triangle`, la boucle d'affichage n'a pas besoin de changer.

**Quand choisir une interface ou une classe abstraite ?**

- Une interface convient pour définir des capacités communes que des classes différentes peuvent adopter. Une classe peut en implémenter plusieurs.
- Une classe abstraite est pratique quand des classes proches partagent des attributs, un constructeur ou du code. En Java, une classe ne peut hériter que d'une seule classe.
