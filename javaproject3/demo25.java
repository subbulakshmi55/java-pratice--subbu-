class demo25{
    public static void main(String[] args){
        //overloaded methods
        String pizza = pizzamaking("Flat crust","cheddar");
        System.out.print(pizza);
        


    }
    static String pizzamaking(String bread){
        return bread + " " + "pizza";
    }
     static String pizzamaking(String bread,String cheese){
        return bread + " " +cheese + " " + "pizza";
    }
}