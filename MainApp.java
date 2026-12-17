import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize Core Components
        UserDatabase userDb = new UserDatabase();
        PlanCatalog catalog = new PlanCatalog();
        OfferZone offerZone = new OfferZone();
        TransactionHistory history = new TransactionHistory();
        AccountLockManager lockManager = new AccountLockManager();

        RechargeService rechargeService = new RechargeService(userDb, catalog, offerZone, history);
        UsageService usageService = new UsageService(lockManager, userDb);

        // Start Background Daemon Threads
        AlertNotificationThread alertThread = new AlertNotificationThread();
        DailyDataResetThread resetThread = new DailyDataResetThread(userDb, lockManager);
        PlanExpiryThread expiryThread = new PlanExpiryThread(userDb, lockManager, alertThread);

        alertThread.start();
        resetThread.start();
        expiryThread.start();

        System.out.println("=== PREPAID MOBILE RECHARGE & DATA PACK ENGINE ===");
        System.out.println("Default Test Numbers: 9876543210 (Aarav) | 9123456780 (Priya)");

        boolean running = true;
        while (running) {
            System.out.println("\n1. View Plans (Sorted by Price)");
            System.out.println("2. View Plans (Sorted by Validity)");
            System.out.println("3. Recharge / Top-Up Mobile");
            System.out.println("4. Check Account Balance & Data Quota");
            System.out.println("5. Use Mobile Data (Manual MB)");
            System.out.println("6. Stream HD Video (Multithreaded Runnable Simulation)");
            System.out.println("7. Make a Voice Call");
            System.out.println("8. View Transaction History");
            System.out.println("9. View Thread States & 2D Plan Matrix");
            System.out.println("10. Register New Mobile User");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        catalog.showPlansSortedByPrice();
                        catalog.showUniquePriceTiers();
                        break;

                    case "2":
                        catalog.showPlansSortedByValidity();
                        break;

                    case "3":
                        System.out.print("Enter 10-digit Mobile Number: ");
                        String mob = sc.nextLine();
                        System.out.print("Enter Plan ID (P28/P56/P84/T50/T100/B19): ");
                        String pid = sc.nextLine();
                        System.out.print("Enter Promo Code (SAVE20/STUDENT50 or press Enter to skip): ");
                        String promo = sc.nextLine();
                        rechargeService.processRecharge(mob, pid, promo);
                        break;

                    case "4":
                        System.out.print("Enter Mobile Number: ");
                        UserAccount acc = userDb.getUser(sc.nextLine().trim());
                        System.out.println("User: " + acc.getUserName()
                                + " | Wallet: Rs." + acc.getWalletBalance()
                                + " | Talktime: Rs." + acc.getTalktimeBalance()
                                + " | Validity: " + acc.getRemainingDays() + " days"
                                + " | Daily Data Left: " + acc.getRemainingDailyDataMB() + " MB");
                        break;

                    case "5":
                        System.out.print("Enter Mobile Number: ");
                        UserAccount dataUser = userDb.getUser(sc.nextLine().trim());
                        System.out.print("Enter MB to consume: ");
                        double mb = Double.parseDouble(sc.nextLine().trim());
                        usageService.browseInternet(dataUser, mb);
                        break;

                    case "6":
                        System.out.print("Enter Mobile Number: ");
                        UserAccount streamUser = userDb.getUser(sc.nextLine().trim());
                        Thread streamThread = new Thread(new DataUsageSimulator(streamUser, lockManager));
                        streamThread.start();
                        streamThread.join(); // Wait for video stream simulation to complete
                        break;

                    case "7":
                        System.out.print("Enter Mobile Number: ");
                        UserAccount callUser = userDb.getUser(sc.nextLine().trim());
                        System.out.print("Enter Call Duration (minutes): ");
                        int mins = Integer.parseInt(sc.nextLine().trim());
                        usageService.makeVoiceCall(callUser, mins);
                        break;

                    case "8":
                        history.printAllTransactions();
                        break;

                    case "9":
                        ThreadStatusMonitor.printThreadStates(resetThread, expiryThread, alertThread);
                        AdminReport.printPlanComparisonMatrix();
                        StreamReportService.generateAdminAnalytics(userDb, history);
                        break;

                    case "10":
                        System.out.print("Enter New 10-digit Mobile Number: ");
                        String newMob = sc.nextLine().trim();
                        NumberValidator.validateMobile(newMob);
                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine().trim();
                        userDb.addUser(new UserAccount(newMob, name, 1000.0));
                        System.out.println("User registered successfully with Rs.1000 starting wallet!");
                        break;

                    case "0":
                        running = false;
                        resetThread.interrupt();
                        expiryThread.interrupt();
                        alertThread.interrupt();
                        System.out.println("Shutting down engine. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } catch (InvalidMobileException | PlanNotFoundException | InsufficientBalanceException
                    | PlanExpiredException | DataLimitExceededException e) {
                System.out.println("[ERROR] " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("[INPUT ERROR] Please enter a valid number.");
            } catch (InterruptedException e) {
                System.out.println("[THREAD ERROR] Simulation interrupted.");
            } finally {
                // Demonstrates finally block execution
            }
        }
        sc.close();
    }
}
