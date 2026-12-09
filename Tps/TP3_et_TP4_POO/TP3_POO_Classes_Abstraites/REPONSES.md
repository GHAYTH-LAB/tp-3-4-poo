# TP3 – Classes abstraites : réponses aux questions

## 2.1 La classe abstraite
**Q2. `Vehicule v = new Vehicule("123 TU 4567", "Renault");`**
Erreur de compilation : `Vehicule is abstract; cannot be instantiated`. Une classe abstraite est incomplète
(elle contient des méthodes sans corps) : la JVM ne saurait pas quoi exécuter pour `calculerCoutLocation`
ou `afficherDetails`. On ne peut donc créer que des instances de sous-classes concrètes.

**Q3. Une classe abstraite peut-elle avoir un constructeur ?**
Oui. Le constructeur n'est jamais appelé directement avec `new`, mais il est appelé par `super(...)` depuis
les constructeurs des sous-classes. Il sert à initialiser les attributs communs (`immatriculation`, `marque`)
et à incrémenter `nbVehicules`.

## 2.2 Les sous-classes concrètes
**Q5. `afficherDetails()` en commentaire dans `Moto`**
Erreur : `Moto is not abstract and does not override abstract method afficherDetails() in Vehicule`.
Une classe concrète doit implémenter toutes les méthodes abstraites héritées.
Deux solutions :
1. Implémenter `afficherDetails()` dans `Moto` (solution utilisée).
2. Déclarer `Moto` comme `abstract` (mais on ne pourrait alors plus l'instancier).

## 2.3 Une sous-classe abstraite
**Q6. `VehiculeUtilitaire` sans `abstract`**
Erreur de compilation, pour la même raison qu'à la Q5 : elle n'implémente aucune des deux méthodes
abstraites héritées. Correction : `public abstract class VehiculeUtilitaire extends Vehicule`.

**Q7. Que doit contenir `Camion` pour être concrète ?**
Elle doit implémenter **toutes** les méthodes abstraites restantes : `calculerCoutLocation(int)` et
`afficherDetails()`, ainsi qu'un constructeur appelant `super(...)`.

## 2.4 Méthode concrète et polymorphisme
**Q8. `afficherFacture` peut-elle appeler des méthodes abstraites ?**
Oui. À l'exécution, `this` référence toujours un objet d'une sous-classe concrète, qui possède une
implémentation. L'appel est résolu dynamiquement vers la bonne version (patron « Template Method »).

**Q10. Comment la JVM choisit-elle la bonne version de `calculerCoutLocation` ?**
Elle se base sur le **type réel de l'objet** (et non sur le type de la référence) au moment de l'exécution.
Ce mécanisme s'appelle la **liaison dynamique** (*late binding / dynamic dispatch*), base du
**polymorphisme**.

**Q11. Appeler `peutTransporter(500)` uniquement sur les camions**
Le compilateur ne regarde que le type déclaré (`Vehicule`), qui ne possède pas `peutTransporter` ;
`flotte[i].peutTransporter(500)` ne compile donc pas. Technique : tester avec `instanceof Camion`
puis faire un **cast** `(Camion) flotte[i]` (*downcasting*).

## 2.5 Questions de réflexion
**Q12. Pourquoi une méthode abstraite ne peut-elle pas être `private`, `static` ou `final` ?**
- `private` : invisible dans les sous-classes, donc impossible à redéfinir.
- `static` : appartient à la classe, pas à l'objet ; elle n'est pas polymorphe (pas de redéfinition).
- `final` : interdit la redéfinition, ce qui contredit l'obligation de l'implémenter.

**Q13. Quand choisir une classe abstraite ?**
Quand on veut factoriser un état et un comportement communs (attributs, constructeur, méthodes concrètes)
tout en imposant à chaque sous-classe de fournir sa propre version de certaines méthodes, et qu'il n'a pas
de sens d'instancier la classe elle-même. Exemple : `Vehicule` — un « véhicule » générique n'existe pas,
son coût de location dépend du type, mais `immatriculation`, `marque`, `nbVehicules` et `afficherFacture`
sont communs à tous.
