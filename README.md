# DiscreteMathAnalyzer

Ein Java-basiertes Tool zur mathematischen Analyse von Relationen auf endlichen Grundmengen. Das Projekt demonstriert die softwareseitige Umsetzung und den Beweis von Konzepten aus der Diskreten Mathematik.

## Funktionen
Das Programm analysiert eine gegebene Grundmenge $M$ und eine Relation $R$ auf folgende Eigenschaften:
* **Reflexivität** (Prüfung auf alle Diagonalelemente $(x,x)$)
* **Symmetrie** (Prüfung auf Spiegelbilder $(y,x)$)
* **Transitivität** (Erkennung von Ketten und Prüfung auf direkte Abkürzungen)

Zusätzlich wird ausgewertet, ob es sich um eine **Äquivalenzrelation** handelt. Bei Nicht-Erfüllung liefert der Algorithmus die exakten mathematischen Gegenbeispiele auf der Konsole.

## Struktur
* `OrderedPair.java`: Generische Repräsentation eines geordneten Paares $(x, y)$.
* `RelationAnalyzer.java`: Enthält die Kern-Algorithmen und Beweis-Schleifen.
* `Main.java`: Definition der Testdaten (Grundmenge und Paarmenge) und Ausführung.

## Technologie
* Java (Verwendung von Generics, HashSet und Kapselung)