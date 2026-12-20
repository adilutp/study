import restaurantfoods.Pizza;
import restaurantfoods.Chef;

void main() {
    Pizza pepperoniPizza = new Pizza("Pepperoni pizza", 20, true, true, true, false, false, false);
    System.out.println(pepperoniPizza.getName());
    System.out.println(pepperoniPizza.getSize());
    System.out.println(pepperoniPizza.getHasChicken());

    Pizza cheesePizza = new Pizza("Cheese pizza");
    cheesePizza.setSize(30);
    cheesePizza.setHasCheese(true);
    cheesePizza.cooking();

    System.out.println(Pizza.getCount());
}
