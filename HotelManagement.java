import java.util.Scanner;

public class HotelManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] itemName = new String[100];
        int[] qty = new int[100];
        int[] price = new int[100];
        int[] amount = new int[100];

        int count = 0;
        char ch = 'Y';

        do {

            int category, choice;
            String item = "";
            int itemPrice = 0;

            System.out.println("\n=================================");
            System.out.println("      HOTEL MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Veg");
            System.out.println("2. Non-Veg");
            System.out.println("3. Juice");
            System.out.println("4. Ice Cream");
            System.out.println("=================================");

            System.out.print("Select Category : ");
            category = sc.nextInt();

            switch(category) {

            // ---------------- VEG ----------------

            case 1:

                System.out.println("\n******** VEG MENU ********");
                System.out.println("1. Idli                 Rs.30");
                System.out.println("2. Dosa                 Rs.50");
                System.out.println("3. Pongal               Rs.60");
                System.out.println("4. Poori                Rs.70");
                System.out.println("5. Veg Meals            Rs.120");
                System.out.println("6. Veg Fried Rice       Rs.130");
                System.out.println("7. Veg Noodles          Rs.140");
                System.out.println("8. Paneer Butter Masala Rs.180");

                System.out.print("Choose Item : ");
                choice = sc.nextInt();

                System.out.print("Quantity : ");
                qty[count] = sc.nextInt();

                switch(choice) {

                    case 1:
                        item = "Idli";
                        itemPrice = 30;
                        break;

                    case 2:
                        item = "Dosa";
                        itemPrice = 50;
                        break;

                    case 3:
                        item = "Pongal";
                        itemPrice = 60;
                        break;

                    case 4:
                        item = "Poori";
                        itemPrice = 70;
                        break;

                    case 5:
                        item = "Veg Meals";
                        itemPrice = 120;
                        break;

                    case 6:
                        item = "Veg Fried Rice";
                        itemPrice = 130;
                        break;

                    case 7:
                        item = "Veg Noodles";
                        itemPrice = 140;
                        break;

                    case 8:
                        item = "Paneer Butter Masala";
                        itemPrice = 180;
                        break;

                    default:
                        System.out.println("Invalid Item");
                        continue;
                }

                itemName[count] = item;
                price[count] = itemPrice;
                amount[count] = qty[count] * itemPrice;

                System.out.println(item + " Added Successfully");
                System.out.println("Amount = Rs." + amount[count]);

                count++;
                break;

            // ---------------- NON-VEG ----------------

            case 2:

                System.out.println("\n******** NON-VEG MENU ********");
                System.out.println("1. Chicken Biryani      Rs.180");
                System.out.println("2. Mutton Biryani       Rs.250");
                System.out.println("3. Chicken Fried Rice   Rs.160");
                System.out.println("4. Chicken Noodles      Rs.150");
                System.out.println("5. Fish Fry             Rs.170");
                System.out.println("6. Chicken 65           Rs.190");
                System.out.println("7. Grill Chicken        Rs.280");
                System.out.println("8. Egg Fried Rice       Rs.140");

                System.out.print("Choose Item : ");
                choice = sc.nextInt();

                System.out.print("Quantity : ");
                qty[count] = sc.nextInt();

                switch(choice) {

                    case 1:
                        item = "Chicken Biryani";
                        itemPrice = 180;
                        break;

                    case 2:
                        item = "Mutton Biryani";
                        itemPrice = 250;
                        break;

                    case 3:
                        item = "Chicken Fried Rice";
                        itemPrice = 160;
                        break;

                    case 4:
                        item = "Chicken Noodles";
                        itemPrice = 150;
                        break;

                    case 5:
                        item = "Fish Fry";
                        itemPrice = 170;
                        break;

                    case 6:
                        item = "Chicken 65";
                        itemPrice = 190;
                        break;

                    case 7:
                        item = "Grill Chicken";
                        itemPrice = 280;
                        break;

                    case 8:
                        item = "Egg Fried Rice";
                        itemPrice = 140;
                        break;

                    default:
                        System.out.println("Invalid Item");
                        continue;
                }

                itemName[count] = item;
                price[count] = itemPrice;
                amount[count] = qty[count] * itemPrice;

                System.out.println(item + " Added Successfully");
                System.out.println("Amount = Rs." + amount[count]);

                count++;
                break;            // ---------------- JUICE ----------------

            case 3:

                System.out.println("\n******** JUICE MENU ********");
                System.out.println("1. Apple Juice         Rs.80");
                System.out.println("2. Orange Juice        Rs.70");
                System.out.println("3. Mango Juice         Rs.90");
                System.out.println("4. Watermelon Juice    Rs.60");
                System.out.println("5. Pineapple Juice     Rs.85");
                System.out.println("6. Lemon Juice         Rs.40");
                System.out.println("7. Grape Juice         Rs.75");
                System.out.println("8. Mixed Fruit Juice   Rs.100");

                System.out.print("Choose Item : ");
                choice = sc.nextInt();

                System.out.print("Quantity : ");
                qty[count] = sc.nextInt();

                switch(choice) {

                    case 1:
                        item = "Apple Juice";
                        itemPrice = 80;
                        break;

                    case 2:
                        item = "Orange Juice";
                        itemPrice = 70;
                        break;

                    case 3:
                        item = "Mango Juice";
                        itemPrice = 90;
                        break;

                    case 4:
                        item = "Watermelon Juice";
                        itemPrice = 60;
                        break;

                    case 5:
                        item = "Pineapple Juice";
                        itemPrice = 85;
                        break;

                    case 6:
                        item = "Lemon Juice";
                        itemPrice = 40;
                        break;

                    case 7:
                        item = "Grape Juice";
                        itemPrice = 75;
                        break;

                    case 8:
                        item = "Mixed Fruit Juice";
                        itemPrice = 100;
                        break;

                    default:
                        System.out.println("Invalid Item");
                        continue;
                }

                itemName[count] = item;
                price[count] = itemPrice;
                amount[count] = qty[count] * itemPrice;

                System.out.println(item + " Added Successfully");
                System.out.println("Amount = Rs." + amount[count]);

                count++;
                break;

            // ---------------- ICE CREAM ----------------

            case 4:

                System.out.println("\n******** ICE CREAM MENU ********");
                System.out.println("1. Vanilla          Rs.50");
                System.out.println("2. Chocolate        Rs.60");
                System.out.println("3. Strawberry       Rs.55");
                System.out.println("4. Butterscotch     Rs.65");
                System.out.println("5. Black Currant    Rs.70");
                System.out.println("6. Mango            Rs.60");
                System.out.println("7. Kulfi            Rs.40");
                System.out.println("8. Cassata          Rs.80");

                System.out.print("Choose Item : ");
                choice = sc.nextInt();

                System.out.print("Quantity : ");
                qty[count] = sc.nextInt();

                switch(choice) {

                    case 1:
                        item = "Vanilla";
                        itemPrice = 50;
                        break;

                    case 2:
                        item = "Chocolate";
                        itemPrice = 60;
                        break;

                    case 3:
                        item = "Strawberry";
                        itemPrice = 55;
                        break;

                    case 4:
                        item = "Butterscotch";
                        itemPrice = 65;
                        break;

                    case 5:
                        item = "Black Currant";
                        itemPrice = 70;
                        break;

                    case 6:
                        item = "Mango";
                        itemPrice = 60;
                        break;

                    case 7:
                        item = "Kulfi";
                        itemPrice = 40;
                        break;

                    case 8:
                        item = "Cassata";
                        itemPrice = 80;
                        break;

                    default:
                        System.out.println("Invalid Item");
                        continue;
                }

                itemName[count] = item;
                price[count] = itemPrice;
                amount[count] = qty[count] * itemPrice;

                System.out.println(item + " Added Successfully");
                System.out.println("Amount = Rs." + amount[count]);

                count++;
                break;

            default:
                System.out.println("Invalid Category");
                continue;            }

            System.out.print("\nDo you want another item? (Y/N) : ");
            ch = sc.next().charAt(0);

        } while (ch == 'Y' || ch == 'y');

        int grandTotal = 0;

        System.out.println("\n===============================================");
        System.out.println("                FINAL BILL");
        System.out.println("===============================================");
        System.out.printf("%-25s %-8s %-8s %-10s%n",
                "Item", "Qty", "Price", "Amount");

        System.out.println("------------------------------------------------");

        for (int i = 0; i < count; i++) {

            System.out.printf("%-25s %-8d %-8d %-10d%n",
                    itemName[i],
                    qty[i],
                    price[i],
                    amount[i]);

            grandTotal += amount[i];
        }

        System.out.println("------------------------------------------------");
        System.out.println("Grand Total : Rs." + grandTotal);
        System.out.println("------------------------------------------------");
        System.out.println("        Thank You ! Visit Again");
        System.out.println("================================================");

        sc.close();
    }
}