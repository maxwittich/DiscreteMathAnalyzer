import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== DISCRETE MATH ANALYZER ===");
        System.out.println("Testlauf:\n");


        // 1. Grundmenge M = {1, 2, 3} definieren
        Set<Integer> domain = new HashSet<>();
        domain.add(1);
        domain.add(2);
        domain.add(3);

        // 2. Paarmenge R definieren
        // R = {(1,1), (2,2), (3,3), (1,2), (2,1), (2,3)}
        Set<OrderedPair<Integer>> relation = new HashSet<>();
        relation.add(new OrderedPair<>(1, 1));
        relation.add(new OrderedPair<>(2, 2));
        relation.add(new OrderedPair<>(3, 3));
        relation.add(new OrderedPair<>(1, 2));
        relation.add(new OrderedPair<>(2, 1));
        relation.add(new OrderedPair<>(2, 3));

        // 3. Analyzer instanziieren
        RelationAnalyzer<Integer> analyzer = new RelationAnalyzer<>(domain, relation);

        // 4. Analyse durchführen und Beweise auf der Konsole ausgeben
        System.out.println("Prüfe Eigenschaften:");
        boolean reflexive = analyzer.isReflexive();
        boolean symmetric = analyzer.isSymmetric();
        boolean transitive = analyzer.isTransitive();

        System.out.println("\nDetail-Zusammenfassung:");
        System.out.println("- Reflexiv:   " + (reflexive ? "Ja" : "Nein"));
        System.out.println("- Symmetrisch: " + (symmetric ? "Ja" : "Nein"));
        System.out.println("- Transitiv:   " + (transitive ? "Ja" : "Nein"));

        System.out.println("\nErgebnis:");
        if (analyzer.isEquivalenceRelation()) {
            System.out.println("[ERFOLG] Die Relation ist eine Äquivalenzrelation!");
        } else {
            System.out.println("[INFO] Keine Äquivalenzrelation.");
        }
    }
}
