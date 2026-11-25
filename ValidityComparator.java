import java.util.Comparator;

public class ValidityComparator implements Comparator<Plan> {
    @Override
    public int compare(Plan p1, Plan p2) {
        return Integer.compare(p2.getValidityDays(), p1.getValidityDays());
    }
}
