public class main {
    public static void main(String args[]){
        
        String name = "       This is a string!       ";

        int length = name.length(); // length() method is used to print the length of the total string
        char letter = name.charAt(0); // charAt() is to find the said character at the given index in the method
        int index = name.indexOf("s"); // indexOf() is the method to find the index at which the said char is
        int lastIndex = name.lastIndexOf("i"); // lastIndexOf() method finds the last index of the last char in the whole string
        //name = name.toUpperCase(); // toUpperCase() method changes all the lower case letters of a string into Upper case
        //name = name.toLowerCase(); // toLowerCase() method changed all the upper case letters of a string into Lower case
        //name = name.trim(); // trim() method trims all the wide space in the string
        //name = name.replace("i", "g"); // replace() replaces the given char with other mentioned one

        
        if(name.isEmpty()){
            System.out.println("The string is empty");
        }
        else {
            System.out.printf("The string is not empty!");
        }
    } 
}

