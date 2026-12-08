# Exercice 2.2 / 2.3 – Étagère pleine : réponses

## Que se passe-t-il si on enlève le `try/catch` ?

`EtagerePleineException` hérite de `Exception` : c'est une exception vérifiée. Java demande donc qu'on la traite avec `try/catch` ou qu'on la déclare avec `throws`.

Sans l'un ni l'autre, le code ne compile pas : Java signale que cette exception doit être interceptée ou déclarée.

Dans la variante `MainClassThrows.java`, `main` déclare `throws EtagerePleineException`. Le code compile, mais l'exception remonte jusqu'à la JVM. Le programme s'arrête alors et affiche la pile d'appels.

## 2.3 Questions de réflexion

**Que devient la suite du bloc `try` lorsqu'une exception est levée ?**

Les instructions restantes dans le `try` sont sautées. Java cherche le `catch` qui correspond à l'exception, puis exécute `finally` s'il y en a un.

**Quelle est la différence entre `throw` et `throws` ?**

- `throw` déclenche une exception, par exemple `throw new EtagerePleineException(...)`.
- `throws` annonce dans la signature d'une méthode qu'elle peut transmettre cette exception à son appelant.

**Pourquoi placer le `catch` précis avant `catch (Exception e)` ?**

Java examine les `catch` dans l'ordre. Comme `Exception` est la classe parente, elle intercepte aussi les exceptions plus précises. Si elle vient en premier, les `catch` qui suivent deviennent inaccessibles et le compilateur refuse le code.

**Est-ce que `finally` s'exécute même sans exception ?**

Oui. `finally` s'exécute que le bloc `try` se termine normalement ou qu'une exception soit levée.
