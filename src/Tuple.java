import java.util.Objects;

public class Tuple<E, F> {
    E first;
    F second;
    public Tuple(E fist, F second){
        this.first = fist;
        this.second = second;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Tuple<?, ?> t)) return false;

        return Objects.equals(this.first, t.first)
                && Objects.equals(this.second, t.second);
    }
    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }
    @Override
    public String toString(){
        return first.toString() + " : " + second.toString();
    }
}
