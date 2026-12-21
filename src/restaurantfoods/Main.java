package restaurantfoods;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("------------------------------");

        Pizza pepperoniPizza = new Pizza("Pepperoni pizza", 20, true, true, true, false, false, false);
        System.out.println(pepperoniPizza.describeToppings());
        System.out.println(pepperoniPizza.getName());
        pepperoniPizza.makeLactoseIntolerantFriendly();
        pepperoniPizza.printInfo();

        Pizza cheesePizza = new Pizza();
        System.out.println("\nPizza Before Setters:");
        cheesePizza.printInfo();
        cheesePizza.setName("Cheesy pizza");
        cheesePizza.setSize(-30);
        cheesePizza.setSize(35);
        cheesePizza.setHasTomato(true);
        System.out.println("Pizza After Setters:");
        cheesePizza.printInfo();

        Burger cheeseburger = new Burger("Cheeseburger", 1500, false, true, false, true, true, true, true);
        cheeseburger.printInfo();
        cheeseburger.convertToVegan();
        cheeseburger.printInfo();
        Burger bigMac = new Burger();
        bigMac.setName("Big Mac");
        System.out.println(bigMac.getName());
        bigMac.setHasBeef(true);
        bigMac.setHasCheese(true);
        System.out.println("Burger will take " + bigMac.checkTimeToCook() + " minutes to cook.");

        System.out.println("\nCreate a Chef");
        System.out.print("Enter chef name: ");
        String name = sc.nextLine();
        System.out.print("Enter chef salary: ");
        int salary = sc.nextInt();
        System.out.print("Enter chef height: ");
        float height = sc.nextFloat();
        System.out.print("Can he cook Pizza? (true or false): ");
        boolean canCookPizza = sc.nextBoolean();
        System.out.print("Can he cook Burgers? (true or false): ");
        boolean canCookBurger = sc.nextBoolean();
        Chef userChef = new Chef(name, salary, height, canCookPizza, canCookBurger);
        System.out.println("Created chef: " + userChef.getName());

        while(true){
            System.out.print("Check skills - 1, Train chef - 2, Exit - 3: ");
            int choice = sc.nextInt();
            if(choice == 1){
                System.out.println(userChef.describeSkills());
            }else if(choice == 2){
                userChef.trainingCamp();
            } else if(choice == 3){
                System.out.println("Closed.");
                break;
            }else{
                System.out.println("Invalid choice.");
            }
        }

        Chef adam = new Chef("Adam", 100000, 180.1f, true, true);
        Chef rookie = new Chef();
        rookie.setName("Leo");
        rookie.setSalary(45000);
        rookie.setHeight(172.5F);
        Chef[] chefs = {adam, userChef, rookie};
        Chef.printAndTrainChefs(chefs);
        System.out.println("Total: " + Chef.getCount() + ((Chef.getCount() == 1) ? " chef." : " chefs."));

        sc.close();
    }
}
