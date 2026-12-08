# Exercice 2.1 – Exceptions prédéfinies

Voici les exceptions que vous verrez si vous exécutez séparément les exemples de la partie A :

| Situation | Exception affichée |
|---|---|
| Division entière par zéro (`10 / 0`) | `java.lang.ArithmeticException` |
| Accès à l'indice 3 d'un tableau de 3 entiers | `java.lang.ArrayIndexOutOfBoundsException` |
| `Integer.parseInt("12a")` | `java.lang.NumberFormatException` |
| Appel d'une méthode sur `null` | `java.lang.NullPointerException` |

- Sans `try/catch`, une exception non traitée arrête le programme.
- Si un `catch` intercepte l'exception, le programme reprend après le bloc `try/catch`.
- Le bloc `finally` s'exécute qu'une exception ait été levée ou non.
- Placez `catch (Exception e)` après les `catch` plus précis : sinon, ils ne pourraient jamais être atteints.
