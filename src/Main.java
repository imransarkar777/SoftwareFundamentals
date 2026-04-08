import java.util.Scanner;

public class Main {

    int[] food_id = {1,2,3,4,5};
    String[] food_name = {"Fried Rice", "Chicken Burger", "Sandwich", "French Fries", "Soft Drink"};
    double[] food_price = {6.50, 5.00, 4.50, 3.50, 2.00};


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Segi University Virtual Cafe...!");
        menu();
        System.out.println("Enter your choice: ");
            int choice_Menu = scanner.nextInt();

        do {

            switch (choice_Menu) {
                    case 1:
                        menu();
                        break;
                    case 2:
                        place_order();
                        break;
                    case 3:
                        total_bill();
                        break;
                    case 4:
                        order_summary();
                        break;
                    case 5:
                    System.out.println("Thank you for using the system. Goodbye!");
                    break;
                    default:
                        System.out.println("Invalid menu choice. Please enter a number from 1 to 5.");


            }


        } while ( !(choice_Menu == 5));


        System.out.println(choice_Menu);


    }

    public static void menu(){
        System.out.println("===== University Cafeteria Ordering System =====");
        System.out.println("1. Display Food Menu");
        System.out.println("2. Place Order");
        System.out.println("3. Calculate Total Bill");
        System.out.println("4. Display Order Summary");
        System.out.println("5. Exit System");
    }

    public static void place_order(){

        System.out.println("Place Order");
        System.out.println("Enter Food ID: ");

    }

    public static void order_summary(){

        System.out.println("Order Summary");
    }
    public static void total_bill(){
        System.out.println("Total Bill");
    }



}