public class AdminReport {
    public static void printPlanComparisonMatrix() {
        String[][] matrix = {
            {"Plan ID", "Validity", "Daily Quota", "Price"},
            {"P28",     "28 Days",  "1.5 GB/Day",  "Rs. 299"},
            {"P56",     "56 Days",  "1.5 GB/Day",  "Rs. 579"},
            {"P84",     "84 Days",  "1.5 GB/Day",  "Rs. 859"}
        };

        System.out.println("\n--- PLAN MATRIX (2D ARRAY REPORT) ---");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%-15s", matrix[i][j]);
            }
            System.out.println();
        }
    }
}
