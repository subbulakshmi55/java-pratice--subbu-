package javaoopproject8;

public class Friend {
    String name;
     static int numOfFriends;

    Friend(String name){
        this.name=name;
        numOfFriends++;
        
    }
    static void showNoOfFriends(){
        System.out.println("YOU HAVE"+" "+numOfFriends+" "+"IN TOTAL!");
    }
    
}
