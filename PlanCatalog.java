import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeSet;

public class PlanCatalog {
    private ArrayList<Plan> planList = new ArrayList<>();

    public PlanCatalog() {
        planList.add(new Plan28Days());
        planList.add(new Plan56Days());
        planList.add(new Plan84Days());
        planList.add(new TopUpPlan("T50", 50.0, 42.30));
        planList.add(new TopUpPlan("T100", 100.0, 88.50));
        planList.add(new BoosterDataPlan());
    }

    public ArrayList<Plan> getAllPlans() {
        return planList;
    }

    public Plan findPlanById(String id) throws PlanNotFoundException {
        for (Plan p : planList) {
            if (p.getPlanId().equalsIgnoreCase(id.trim())) {
                return p;
            }
        }
        throw new PlanNotFoundException("Plan ID '" + id + "' does not exist.");
    }

    public void showPlansSortedByPrice() {
        Collections.sort(planList, new PriceComparator());
        for (Plan p : planList) {
            System.out.println(p.getPlanSummary());
        }
    }

    public void showPlansSortedByValidity() {
        Collections.sort(planList, new ValidityComparator());
        for (Plan p : planList) {
            System.out.println(p.getPlanSummary());
        }
    }

    public void showUniquePriceTiers() {
        TreeSet<Double> prices = new TreeSet<>();
        for (Plan p : planList) {
            prices.add(p.getPrice());
        }
        System.out.println("Available Price Tiers (TreeSet): " + prices);
    }
}
