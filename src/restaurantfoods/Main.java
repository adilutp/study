package restaurantfoods;

public class Main {
    public static void main(String[] args) {
        Pizza pepperoniPizza = new Pizza("Pepperoni pizza", 20, true, true, true, false, false, false);
        Pizza cheesePizza = new Pizza();
        cheesePizza.setName("Cheesy pizza");
        cheesePizza.setSize(30);
        cheesePizza.setHasTomato(true);
        cheesePizza.checkToppings();
        cheesePizza.makeLactoseIntolerantFriendly();

        Burger cheeseburger = new Burger("Cheeseburger", 1500, false, true, false, true, true, true, true);
        cheeseburger.convertToVegan();
        Burger bigMac = new Burger();
        bigMac.setName("Big Mac");
        bigMac.setHasBeef(true);
        bigMac.setHasCheese(true);
        System.out.println("Burger will take " + bigMac.checkTimeToCook() + " minutes to cook.");

        Chef adam = new Chef("Adam", 100000, 180.1F, true, false);
        System.out.println(Chef.getCount() + ((Chef.getCount() == 1) ? " chef." : " chefs."));
        adam.checkSkills();
        adam.trainingCamp();
        adam.checkSkills();
    }
}
