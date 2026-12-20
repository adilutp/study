import restaurantfoods.Pizza;
import restaurantfoods.Burger;
import restaurantfoods.Chef;

void main() {
    Pizza pepperoniPizza = new Pizza("Pepperoni pizza", 20, true, true, true, false, false, false);
    Pizza cheesePizza = new Pizza();
    cheesePizza.setName("Cheesy pizza");
    cheesePizza.setSize(30);
    cheesePizza.setHasTomato(true);
    cheesePizza.checkToppings();
    cheesePizza.makeLactoseIntolerantFriendly();

    Burger bigMac = new Burger();
    bigMac.setName("Big Mac");
    bigMac.setHasBeef(true);
    bigMac.setHasCheese(true);
    System.out.println(Burger.getCount() + ((Burger.getCount() == 1) ? " burger." : " burgers."));
}
