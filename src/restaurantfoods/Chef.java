package restaurantfoods;

public class Chef {
    private String name;
    private int salary;
    private float height;
    private boolean canCookPizza;
    private boolean canCookBurger;
    private static int count;

    public Chef(){
        System.out.println("\nCreated new Chef.");
        count++;
    }

    public Chef(String name, int salary, float height, boolean canCookPizza, boolean canCookBurger){
        System.out.println("\nCreated new Chef.");
        this.name = name;
        this.salary = salary;
        this.height = height;
        this.canCookPizza = canCookPizza;
        this.canCookBurger = canCookBurger;
        count++;
    }

    public String describeSkills(){
        return name + " can cook " + (canCookBurger ? (canCookPizza ? "Burgers and Pizzas." : "Burgers.") : (canCookPizza ? "Pizzas." : "Nothing."));
    }


    public void trainingCamp(){
        if(canCookPizza && canCookBurger){
            System.out.println(name + " is already a master.");
        }else if(!canCookBurger){
            canCookBurger = true;
            System.out.println(name + " learned burger recipe.");
        }else{
            canCookPizza = true;
            System.out.println(name + " learned pizza recipe.");
        }

    }

    public static void printAndTrainChefs(Chef[] chefs){
        System.out.println("\n--- All Chefs ---");
        for (Chef chef : chefs) {
            System.out.println(chef.getName()
                    + " | Salary: " + chef.getSalary()
                    + " | Height: " + chef.getHeight());
            System.out.println(chef.describeSkills());
            chef.trainingCamp();
        }
    }

    public void setName(String name){this.name = name;}
    public String getName(){return this.name;}

    public void setSalary(int salary){ this.salary = salary; }
    public int getSalary(){return this.salary;}

    public void setHeight(float height){this.height = height;}
    public float getHeight(){return this.height;}

    public void setCanCookPizza(boolean canCookPizza){this.canCookPizza = canCookPizza;}
    public boolean getCanCookPizza(){return canCookPizza;}

    public void setCanCookBurger(boolean canCookBurger){this.canCookBurger = canCookBurger;}
    public boolean getCanCookBurger(){return canCookBurger;}

    public static int getCount(){return count;}

}
