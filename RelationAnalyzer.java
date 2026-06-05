import java.util.HashSet;
import java.util.Set;

/**
 * Analysiert eine mathematische Relation auf einer gegebenen Grundmenge.
 */
public class RelationAnalyzer<T> {
    private final Set<T> domain; // Die Grundmenge M
    private final Set<OrderedPair<T>> relation; // Die Paarmenge R

    public RelationAnalyzer(Set<T> domain, Set<OrderedPair<T>> relation) {
        this.domain = domain;
        this.relation = relation;
    }

    /**
     * PRÜFUNG 1: REFLEXIVITÄT
     * Definition: Für alle x aus M MUSS (x,x) in R sein.
     */
    public boolean isReflexive() {
        for (T x : domain) {
            // Baut das Test-Paar (x, x).
            OrderedPair<T> testPair = new OrderedPair<>(x, x);
            // Wenn es fehlt, ist die Relation NICHT reflexiv.
            if (!relation.contains(testPair)) {
                System.out.println("-> Nicht reflexiv: Gegenbeispiel " + testPair + " fehlt.");
                return false;
            }
        }
        System.out.println("-> Reflexiv: Alle Doppelgänger (x,x) sind vorhanden.");
        return true;
    }

    /**
     * PRÜFUNG 2: SYMMETRIE
     * Definition: Wenn (x,y) in R ist, MUSS auch (y,x) in R sein.
     */
    public boolean isSymmetric() {
        for (OrderedPair<T> pair : relation) {
            // Spiegelt das Paar zu (y, x).
            OrderedPair<T> reversePair = new OrderedPair<>(pair.getSecond(), pair.getFirst());
            // Wenn das Spiegelbild fehlt, ist es nicht symmetrisch.
            if (!relation.contains(reversePair)) {
                System.out.println("-> Nicht symmetrisch: Spiegelbild zu " + pair + " fehlt.");
                return false;
            }
        }
        System.out.println("-> Symmetrisch: Für jedes Paar existiert das Spiegelbild.");
        return true;
    }

    /**
     * PRÜFUNG 3: TRANSITIVITÄT
     * Definition: Wenn (x,y) in R und (y,z) in R, MUSS auch (x,z) in R sein.
     */
    public boolean isTransitive() {
        for (OrderedPair<T> p1 : relation) {
            for (OrderedPair<T> p2 : relation) {
                // Gibt es eine Kette: p1 endet wo p2 beginnt? (x -> y und y -> z).
                if (p1.getSecond().equals(p2.getFirst())) {
                    // Dann muss die Abkürzung existieren: (x -> z).
                    OrderedPair<T> shortcut = new OrderedPair<>(p1.getFirst(), p2.getSecond());
                    if (!relation.contains(shortcut)) {
                        System.out.println("-> Nicht transitiv: Kette " + p1 + " und " + p2 + " benötigt die Abkürzung " + shortcut);
                        return false;
                    }
                }
            }
        }
        System.out.println("-> Transitiv: Alle Ketten-Abkürzungen sind vorhanden.");
        return true;
    }

    /**
     * Kombinations-Prüfung: Äquivalenzrelation
     */
    public boolean isEquivalenceRelation() {
        // Eine Äquivalenzrelation muss alle drei Eigenschaften erfüllen.
        return isReflexive() && isSymmetric() && isTransitive();
    }
}
