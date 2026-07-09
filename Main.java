import java.util.ArrayList;
import java.util.Scanner;

class User {

    private String username;
    private String mobile;
    private String password;
    private String simProvider;
    private double walletBalance;

    public User(String username,
                String mobile,
                String password,
                String simProvider) {

        this.username = username;
        this.mobile = mobile;
        this.password = password;
        this.simProvider = simProvider;
        this.walletBalance = 0;
    }

    public String getUsername() {
        return username;
    }

    public String getMobile() {
        return mobile;
    }

    public String getPassword() {
        return password;
    }

    public String getSimProvider() {
        return simProvider;
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    public void addMoney(double amount) {
        walletBalance += amount;
    }
}

class Plan {

    private int id;
    private String type;
    private double amount;
    private String data;
    private int validity;

    public Plan(int id,
                String type,
                double amount,
                String data,
                int validity) {

        this.id = id;
        this.type = type;
        this.amount = amount;
        this.data = data;
        this.validity = validity;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public int getValidity() {
        return validity;
    }

    public String getData() {
        return data;
    }

    public String getType() {
        return type;
    }

    public void display() {

        System.out.println(
                id + " | " +
                type + " | ₹" +
                amount + " | " +
                data + " | " +
                validity + " Days");
    }
}

class Recharge {

    private String mobile;
    private double amount;
    private String status;

    public Recharge(String mobile,
                    double amount,
                    String status) {

        this.mobile = mobile;
        this.amount = amount;
        this.status = status;
    }

    public void display() {

        System.out.println(
                "Mobile : " + mobile +
                " | Amount : ₹" +
                amount +
                " | Status : " +
                status);
    }
}

class Offer {

    public static void showOffers() {

        System.out.println("\n===== TODAY OFFERS =====");

        System.out.println(
                "Recharge ₹299 and get 2GB Extra Data");

        System.out.println(
                "Recharge ₹599 and get OTT Subscription");

        System.out.println(
                "Recharge ₹999 and get Unlimited Calls");

        System.out.println(
                "Special Festival Cashback Available");
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<User> users =
            new ArrayList<>();

    static ArrayList<Recharge> history =
            new ArrayList<>();

    static ArrayList<Plan> plans =
            new ArrayList<>();

    static User currentUser = null;

    static {

        plans.add(
                new Plan(
                        1,
                        "Daily Data",
                        199,
                        "1.5GB/Day",
                        28));

        plans.add(
                new Plan(
                        2,
                        "Unlimited",
                        299,
                        "2GB/Day",
                        28));

        plans.add(
                new Plan(
                        3,
                        "Family Plan",
                        599,
                        "3GB/Day",
                        56));

        plans.add(
                new Plan(
                        4,
                        "Annual Plan",
                        2999,
                        "2.5GB/Day",
                        365));
    }

    public static void register() {

        System.out.print("Enter Username : ");
        String name = sc.nextLine();

        System.out.print("Enter Mobile : ");
        String mobile = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        System.out.println("\n===== SELECT SIM PROVIDER =====");
        System.out.println("1. Jio");
        System.out.println("2. Airtel");
        System.out.println("3. BSNL");
        System.out.println("4. Vi");

        System.out.print("Enter Choice : ");
        int choice = sc.nextInt();
        sc.nextLine();

        String simProvider = "";

        switch (choice) {

            case 1:
                simProvider = "Jio";
                break;

            case 2:
                simProvider = "Airtel";
                break;

            case 3:
                simProvider = "BSNL";
                break;

            case 4:
                simProvider = "Vi";
                break;

            default:
                System.out.println(
                        "Invalid SIM Provider");
                return;
        }

        users.add(
                new User(
                        name,
                        mobile,
                        password,
                        simProvider));

        System.out.println(
                "Registration Successful");
    }

    public static void login() {

        System.out.print("Enter Mobile : ");
        String mobile = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        for (User u : users) {

            if (u.getMobile().equals(mobile)
                    &&
                    u.getPassword().equals(password)) {

                currentUser = u;

                System.out.println(
                        "Login Successful");

                System.out.println(
                        "SIM Provider : "
                                + currentUser.getSimProvider());

                return;
            }
        }

        System.out.println(
                "Invalid Credentials");
    }

    public static void addMoney() {

        System.out.print(
                "Enter Amount : ₹");

        double amount = sc.nextDouble();

        sc.nextLine();

        currentUser.addMoney(amount);

        System.out.println(
                "Money Added Successfully");

        System.out.println(
                "Current Wallet Balance : ₹"
                        + currentUser.getWalletBalance());
    }

    public static void showPlans() {

        System.out.println(
                "\n===== AVAILABLE PLANS =====");

        for (Plan p : plans) {

            p.display();
        }
    }

    public static void recharge() {

        showPlans();

        System.out.print(
                "\nChoose Plan Id : ");

        int id = sc.nextInt();

        sc.nextLine();

        boolean found = false;

        for (Plan p : plans) {

            if (p.getId() == id) {

                found = true;

                System.out.println(
                        "\n==============================");

                System.out.println(
                        "     RECHARGE SUCCESSFUL");

                System.out.println(
                        "==============================");

                System.out.println(
                        "Mobile : "
                                + currentUser.getMobile());

                System.out.println(
                        "SIM Provider : "
                                + currentUser.getSimProvider());

                System.out.println(
                        "Plan : "
                                + p.getType());

                System.out.println(
                        "Amount : ₹"
                                + p.getAmount());

                System.out.println(
                        "Data : "
                                + p.getData());

                System.out.println(
                        "Validity : "
                                + p.getValidity()
                                + " Days");

                System.out.println(
                        "\nSMS Notification");

                System.out.println(
                        "Recharge Successful for ₹"
                                + p.getAmount());

                history.add(
                        new Recharge(
                                currentUser.getMobile(),
                                p.getAmount(),
                                "SUCCESS"));

                break;
            }
        }

        if (!found) {

            System.out.println(
                    "Invalid Plan ID");
        }
    }

    public static void customerCare() {

        System.out.println(
                "\n===== CUSTOMER CARE =====");

        System.out.println(
                "Airtel : 121");

        System.out.println(
                "Jio : 198");

        System.out.println(
                "Vi : 199");

        System.out.println(
                "BSNL : 1800-180-1503");
    }

    public static void viewHistory() {

        System.out.println(
                "\n===== RECHARGE HISTORY =====");

        if (history.isEmpty()) {

            System.out.println(
                    "No Recharge History Found");

            return;
        }

        for (Recharge r : history) {

            r.display();
        }
    }

    public static void userMenu() {

        while (true) {

            System.out.println(
                    "\n===== USER MENU =====");

            System.out.println(
                    "1. Add Money");

            System.out.println(
                    "2. Show Plans");

            System.out.println(
                    "3. Recharge");

            System.out.println(
                    "4. Offers");

            System.out.println(
                    "5. Customer Care");

            System.out.println(
                    "6. Recharge History");

            System.out.println(
                    "7. Logout");

            System.out.print(
                    "Enter Choice : ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:
                    addMoney();
                    break;

                case 2:
                    showPlans();
                    break;

                case 3:
                    recharge();
                    break;

                case 4:
                    Offer.showOffers();
                    break;

                case 5:
                    customerCare();
                    break;

                case 6:
                    viewHistory();
                    break;

                case 7:
                    currentUser = null;

                    System.out.println(
                            "Logout Successful");

                    return;

                default:
                    System.out.println(
                            "Invalid Choice");
            }
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println(
                    "\n===== MOBILE RECHARGE SYSTEM =====");

            System.out.println(
                    "1. Register");

            System.out.println(
                    "2. Login");

            System.out.println(
                    "3. Exit");

            System.out.print(
                    "Enter Choice : ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:
                    register();
                    break;

                case 2:
                    login();

                    if (currentUser != null) {

                        userMenu();
                    }

                    break;

                case 3:

                    System.out.println(
                            "Thank You");

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
}