package javaoopproject8;

public class main {
    public static void main(String[] args){
        Friend friend1 = new Friend("Dhanasri");
        Friend friend2 = new Friend("Tharika");
        Friend friend3 = new Friend("Snikuu");

        System.out.println(friend1.name);
        System.out.println(friend2.name);
        System.out.println(friend3.name);
        Friend.showNoOfFriends();
    }
    
}
