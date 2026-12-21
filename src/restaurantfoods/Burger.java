package restaurantfoods;

public class Burger {
    private String name;
    private int cost;
    private boolean hasChicken;
    private boolean hasBeef;
    private boolean hasTofu;
    private boolean hasSauce;
    private boolean hasCheese;
    private boolean hasPickles;
    private boolean hasTomato;

    public Burger(){
        System.out.println("\nCreated new Burger.");

    }

    public Burger(String name, int cost, boolean hasChicken, boolean hasBeef, boolean hasTofu, boolean hasSauce, boolean hasCheese, boolean hasPickles, boolean hasTomato){
        System.out.println("\nCreated new Burger.");
        this.name = name;
        this.cost = cost;
        this.hasChicken = hasChicken;
        this.hasBeef = hasBeef;
        this.hasTofu = hasTofu;
        this.hasSauce = hasSauce;
        this.hasCheese = hasCheese;
        this.hasPickles = hasPickles;
        this.hasTomato = hasTomato;
    }

    public int checkTimeToCook(){
        return ((hasChicken ? 2 : 0) + (hasBeef ? 2 : 0) + (hasTofu ? 2 : 0));
    }

    public void printInfo(){
        System.out.println("Beef: " + hasBeef + ", Chicken: " + hasChicken +  ", Tofu: " + hasTofu);
    }
    public void convertToVegan(){
        hasChicken = false;
        hasBeef = false;
        hasCheese = false;
        hasTofu = true;
        System.out.println("Your " + name + " is now vegan.");
    }

    public void setName(String name){this.name = name;}
    public String getName(){return this.name;}

    public void setCost(int cost){ this.cost = cost; }
    public int getCost(){return this.cost;}

    public void setHasCheese(boolean hasCheese){this.hasCheese = hasCheese;}
    public boolean getHasCheese(){return hasCheese;}

    public void setHasSauce(boolean hasSauce){this.hasSauce = hasSauce;}
    public boolean getHasSauce(){return hasSauce;}

    public void setHasTomato(boolean hasTomato){this.hasTomato = hasTomato;}
    public boolean getHasTomato(){return hasTomato;}

    public void setHasPickles(boolean hasPickles){ this.hasPickles = hasPickles; }
    public boolean getHasPickles(){return this.hasPickles;}

    public void setHasChicken(boolean hasChicken){this.hasChicken = hasChicken;}
    public boolean getHasChicken(){return hasChicken;}

    public void setHasBeef(boolean hasBeef){this.hasBeef = hasBeef;}
    public boolean getHasBeef(){return hasBeef;}

    public void setHasTofu(boolean hasTofu){this.hasTofu = hasTofu;}
    public boolean getHasTofu(){return hasTofu;}


}
