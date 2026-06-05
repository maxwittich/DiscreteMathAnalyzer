import java.util.Objects;

/**
 * Repräsentiert ein geordnetes mathematisches Paar (x, y).
 * Verwendet Generics <T>, um flexibel mit Integern, Strings etc. zu arbeiten.
 */
public class OrderedPair<T> {
    private final T first;
    private final T second;

    public OrderedPair(T first, T second) {
        this.first = Objects.requireNonNull(first, "Das erste Element darf nicht null sein.");
        this.second = Objects.requireNonNull(second, "Das zweite Element darf nicht null sein.");
    }

    public T getFirst() {
        return first;
    }

    public T getSecond() {
        return second;
    }

    /**
     * WICHTIG: Definiert, wann zwei Paare mathematisch gleich sind.
     * Ein Paar ist gleich, wenn 'first' und 'second' übereinstimmen.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderedPair<?> that = (OrderedPair<?>) o;
        return first.equals(that.first) && second.equals(that.second);
    }

    /**
     * WICHTIG: Generiert einen eindeutigen Hash-Wert basierend auf dem Inhalt.
     * Ohne diese Methode funktioniert das Speichern in einem HashSet nicht korrekt.
     */
    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}