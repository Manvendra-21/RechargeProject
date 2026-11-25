import java.util.Comparator;

public class PriceComparator implements Comparator<Plan> {
    @Override
    public int compare(Plan p1, Plan p2) {
        return Double.compare(p1.getPrice(), p2.getPrice());
    }
}
