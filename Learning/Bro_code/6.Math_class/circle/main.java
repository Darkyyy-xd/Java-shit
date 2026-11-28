import java.util.Scanner;
public class main {
    public static void main (String args[]) {
        
        double volume;
        Scanner scanner = new Scanner(System.in);
        double area;
        double circumference;

        System.out.println("Enter the radius of the circle: ");
        double radius = scanner.nextDouble();
        
        area = Math.PI * Math.pow(radius,2);
        circumference = 2 * Math.PI * radius;
        volume = (4.0/3.0) * Math.PI * Math.pow(radius, 3);
        //System.out.print("The area of the circle with radius " +radius+ " " + " is "+area+ " and circumference is " +circumference+"\n");
    
        //System.out.print("And the volume of the circle is: " +volume);
        
        System.out.printf("THe area of circle is: %.2f\n" ,area);
        System.out.printf("and circumference is: %.2f\n",circumference);
        System.out.printf("The volume of a the circle is: %.2f\n",volume);
}
}
