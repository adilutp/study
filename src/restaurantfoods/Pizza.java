package restaurantfoods;

public class Pizza {
    private String name;
    private int size;
    private boolean hasSauce;
    private boolean hasCheese;
    private boolean hasPepperoni;
    private boolean hasTomato;
    private boolean hasSausage;
    private boolean hasChicken;

    public Pizza(){
        System.out.println("\nCreated new Pizza.");
        this.name = "Blank Pizza";
        setSize(15);
        this.hasSauce = true;
        this.hasCheese = true;
    }

    public Pizza(String name, int size, boolean sauce, boolean cheese, boolean pepperoni, boolean tomato, boolean sausage, boolean chicken){
        System.out.println("\nCreated new Pizza.");
        this.name = name;
        setSize(size);
        this.hasSauce = sauce;
        this.hasCheese = cheese;
        this.hasPepperoni = pepperoni;
        this.hasTomato = tomato;
        this.hasSausage = sausage;
        this.hasChicken = chicken;
    }

    public String describeToppings(){
        int toppings = ((hasPepperoni ? 1 : 0) + (hasChicken ? 1 : 0) + (hasTomato ? 1 : 0) + (hasSausage ? 1 : 0));
        if(toppings == 1){
            return name + " has 1 topping.";
        }else{
            return name + " has " + toppings + " toppings.";
        }
    }

    public void makeLactoseIntolerantFriendly(){
        hasCheese = false;
        System.out.println(name + " won't have cheese anymore.");
    }

    public void printInfo(){
        System.out.println("Name: " + name
                + " | Size: " + size
                + " | Sauce: " + hasSauce
                + " | Cheese: " + hasCheese
                + " | Tomato: " + hasTomato
                + " | Pepperoni: " + hasPepperoni
                + " | Sausage: " + hasSausage
                + " | Chicken: " + hasChicken);
    }

    public void setName(String name){ this.name = name; }
    public String getName(){ return this.name; }

    public void setSize(int size){
        if(size >= 15){
            this.size = size;
        }else{
            System.out.println("Pizza size too small (" + size + ").");
        }
    }
    public int getSize(){return this.size;}

    public void setHasCheese(boolean hasCheese){this.hasCheese = hasCheese;}
    public boolean getHasCheese(){return hasCheese;}

    public void setHasSauce(boolean hasSauce){this.hasSauce = hasSauce;}
    public boolean getHasSauce(){return hasSauce;}

    public void setHasPepperoni(boolean hasPepperoni){this.hasPepperoni = hasPepperoni;}
    public boolean getHasPepperoni(){return hasPepperoni;}

    public void setHasTomato(boolean hasTomato){this.hasTomato = hasTomato;}
    public boolean getHasTomato(){return hasTomato;}

    public void setHasSausage(boolean hasSausage){this.hasSausage = hasSausage;}
    public boolean getHasSausage(){return hasSausage;}

    public void setHasChicken(boolean hasChicken){this.hasChicken = hasChicken;}
    public boolean getHasChicken(){return hasChicken;}

}