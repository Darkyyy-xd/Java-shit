public class main {
    public static void main(String args[]) {

        // printf() = is a method used to format output
        // %[flag][width][.precision][specifier-format] 
        
        String Name = "Spiderman";
        char first_Letter = 's';
        int age = 38;
        double height = 60.5;
        boolean employed = true;

        System.out.printf("%s is swinging throught the neighbourhood\n",Name);
        System.out.printf("his name also starts with %c\n", first_Letter);
        System.out.printf("now he's %d years old\n" ,age);
        System.out.printf("height of %s is %f\n",Name,height);
        System.out.printf("Guess what?? you think he's employed? %b",employed);
    }
}
