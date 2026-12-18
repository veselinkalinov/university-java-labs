# University Java Labs

Exercises and reference material from coursework at the Technical University of Sofia.

## Start with the product store exercise

[Store implementation](Lab/Lab_8/PresentStore.java) · [Exercise entry point](Lab/Lab_8/App.java)

The store adds products and deliveries together and writes state through Java object streams. Read `addProduct` and the persistence methods to see how the exercise keeps the lists aligned. The stored objects are intended for the local example.

```sh
javac -encoding UTF-8 -d out Lab/Lab_8/*.java
java -cp out Lab.Lab_8.App
```

Run from the root with a JDK. At the two prompts, enter `25` for the maximum price and `1` for the supplier ID. The first query lists the cup and card below that price. The second reports that supplier 1 has no products. The program writes `presentStore.dat` in the working directory. Run it in a disposable copy if you need to preserve an existing data file.

## Where the material came from

- [Lab](Lab/) contains exercises, including the linked store.
- [Lectures](Lectures/) contains reference material and course examples. I do not claim authorship of those materials. Their reuse terms have not been independently established.
