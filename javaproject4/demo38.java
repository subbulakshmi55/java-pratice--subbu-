package javaproject4;

public class demo38 {
    public static void main(String[] args){
        //2D array = an array where each element is an array
        //            useful for storing a matrix of data
        String[] fruits={"banana", "apple","orange"};
        String[] vegies={"onion", "garlic", "ginger"};
        String[] dairy={"milk","cheese","paneer"};
        String[][] shoppingList={fruits,vegies,dairy};
        for(String[] foods: shoppingList){
            for(String food:foods){
                System.out.print(food + " ");
            }System.out.println();

        }
    }
    
}
