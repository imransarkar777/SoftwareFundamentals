import java.util.Scanner;

public class aicafe {

    static final int MAX_ORDERS = 100;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] foodIDs = {1, 2, 3, 4, 5};
        String[] foodNames = {"Fried Rice", "Chicken Burger", "Sandwich", "French Fries", "Soft Drink"};
        double[] foodPrices = {6.50, 5.00, 4.50, 3.50, 2.00};

        int[] orderedFoodIDs = new int[MAX_ORDERS];
        int[] orderedQuantities = new int[MAX_ORDERS];
        int orderCount = 0;

        int choice;

        do {
            displayMainMenu();
            choice = readInt(scanner, "Enter your choice: ");
            System.out.println();

            switch (choice) {
                case 1:
                    displayFoodMenu(foodIDs, foodNames, foodPrices);
                    break;
                case 2:
                    orderCount = placeOrder(scanner, foodIDs, foodNames, foodPrices,
                            orderedFoodIDs, orderedQuantities, orderCount);
                    break;
                case 3:
                    calculateAndDisplayTotalBill(foodIDs, foodNames, foodPrices,
                            orderedFoodIDs, orderedQuantities, orderCount);
                    break;
                case 4:
                    displayOrderSummary(foodIDs, foodNames, foodPrices,
                            orderedFoodIDs, orderedQuantities, orderCount);
                    break;
                case 5:
                    System.out.println("Thank you for using the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid menu choice. Please enter a number from 1 to 5.");
            }

            System.out.println();
        } while (choice != 5);

        scanner.close();
    }

    public static void displayMainMenu() {
        System.out.println("===== University Cafeteria Ordering System =====");
        System.out.println("1. Display Food Menu");
        System.out.println("2. Place Order");
        System.out.println("3. Calculate Total Bill");
        System.out.println("4. Display Order Summary");
        System.out.println("5. Exit System");
    }

    public static void displayFoodMenu(int[] foodIDs, String[] foodNames, double[] foodPrices) {
        System.out.println("================ Food Menu ================");
        System.out.printf("%-8s %-20s %10s%n", "Food ID", "Food Item", "Price (RM)");
        System.out.println("-------------------------------------------");

        for (int i = 0; i < foodIDs.length; i++) {
            System.out.printf("%-8d %-20s %10.2f%n", foodIDs[i], foodNames[i], foodPrices[i]);
        }
    }

    public static int placeOrder(Scanner scanner, int[] foodIDs, String[] foodNames, double[] foodPrices,
                                 int[] orderedFoodIDs, int[] orderedQuantities, int orderCount) {
        if (orderCount >= orderedFoodIDs.length) {
            System.out.println("Order storage is full. No more orders can be added.");
            return orderCount;
        }

        char continueOrder;

        do {
            if (orderCount >= orderedFoodIDs.length) {
                System.out.println("Order storage is full. No more orders can be added.");
                break;
            }

            displayFoodMenu(foodIDs, foodNames, foodPrices);
            int foodID = readInt(scanner, "Enter Food ID: ");
            int foodIndex = findFoodIndex(foodIDs, foodID);

            if (foodIndex == -1) {
                System.out.println("Invalid Food ID. Please choose a valid item from the menu.");
            } else {
                int quantity;
                do {
                    quantity = readInt(scanner, "Enter quantity: ");
                    if (quantity <= 0) {
                        System.out.println("Quantity must be greater than 0.");
                    }
                } while (quantity <= 0);

                orderedFoodIDs[orderCount] = foodID;
                orderedQuantities[orderCount] = quantity;
                orderCount++;

                System.out.println("Order added successfully: " + foodNames[foodIndex] + " x " + quantity);
            }

            continueOrder = readYesNo(scanner, "Do you want to add another order? (Y/N): ");
            System.out.println();
        } while (continueOrder == 'Y');

        return orderCount;
    }

    public static void calculateAndDisplayTotalBill(int[] foodIDs, String[] foodNames, double[] foodPrices,
                                                    int[] orderedFoodIDs, int[] orderedQuantities, int orderCount) {
        if (orderCount == 0) {
            System.out.println("No orders have been placed yet.");
            return;
        }

        double subtotal = calculateSubtotal(foodIDs, foodPrices, orderedFoodIDs, orderedQuantities, orderCount);
        double discount = calculateDiscount(subtotal);
        double finalTotal = subtotal - discount;

        System.out.println("============= Total Bill =============");
        System.out.printf("Total Subtotal : RM %.2f%n", subtotal);
        System.out.printf("Discount       : RM %.2f%n", discount);
        System.out.printf("Final Payment  : RM %.2f%n", finalTotal);
    }

    public static void displayOrderSummary(int[] foodIDs, String[] foodNames, double[] foodPrices,
                                           int[] orderedFoodIDs, int[] orderedQuantities, int orderCount) {
        if (orderCount == 0) {
            System.out.println("No orders to display.");
            return;
        }

        double totalSubtotal = 0.0;

        System.out.println("====================== Order Summary ======================");
        System.out.printf("%-5s %-20s %-10s %-15s%n", "No.", "Food Item", "Quantity", "Subtotal (RM)");
        System.out.println("-----------------------------------------------------------");

        for (int i = 0; i < orderCount; i++) {
            int foodIndex = findFoodIndex(foodIDs, orderedFoodIDs[i]);
            double itemSubtotal = foodPrices[foodIndex] * orderedQuantities[i];
            totalSubtotal += itemSubtotal;

            System.out.printf("%-5d %-20s %-10d %-15.2f%n",
                    (i + 1), foodNames[foodIndex], orderedQuantities[i], itemSubtotal);
        }

        double discount = calculateDiscount(totalSubtotal);
        double finalTotal = totalSubtotal - discount;

        System.out.println("-----------------------------------------------------------");
        System.out.printf("%-37s RM %.2f%n", "Total Subtotal:", totalSubtotal);
        System.out.printf("%-37s RM %.2f%n", "Discount:", discount);
        System.out.printf("%-37s RM %.2f%n", "Final Total Payment:", finalTotal);
    }

    public static double calculateSubtotal(int[] foodIDs, double[] foodPrices,
                                           int[] orderedFoodIDs, int[] orderedQuantities, int orderCount) {
        double subtotal = 0.0;

        for (int i = 0; i < orderCount; i++) {
            int foodIndex = findFoodIndex(foodIDs, orderedFoodIDs[i]);
            subtotal += foodPrices[foodIndex] * orderedQuantities[i];
        }

        return subtotal;
    }

    public static double calculateDiscount(double subtotal) {
        if (subtotal > 20.0) {
            return subtotal * 0.10;
        }
        return 0.0;
    }

    public static int findFoodIndex(int[] foodIDs, int targetID) {
        for (int i = 0; i < foodIDs.length; i++) {
            if (foodIDs[i] == targetID) {
                return i;
            }
        }
        return -1;
    }

    public static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.next();
            }
        }
    }

    public static char readYesNo(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.next().trim().toUpperCase();
            if (input.equals("Y") || input.equals("N")) {
                return input.charAt(0);
            }
            System.out.println("Invalid input. Please enter Y or N.");
        }
    }
}
