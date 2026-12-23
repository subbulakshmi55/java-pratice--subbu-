
class test2 {

    public static void main(String[] args) {
        //string methods
        String name = "Subbu";
        int length = name.length();
        System.out.println(length);
        char letter = name.charAt(0);
        System.out.println(letter);
        int indexof = name.indexOf("u");
        System.out.println(indexof);
        int lastindex = name.lastIndexOf("u");
        System.out.println(lastindex);
        name = name.toUpperCase();
        System.out.println(name);
        name = name.toLowerCase();
        System.out.println(name);
        name = name.replace('u', 'o');
        System.out.println(name);
    }
}
