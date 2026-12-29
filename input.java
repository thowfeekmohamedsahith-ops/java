import java.util.Scanner ;

public class input{

    public static void main(String[] args) {

Scanner is = new Scanner (System.in);

        System.out.print("Enter your age : ");
        int age = is.nextInt();

        System.out.print("Enter your salary : ");
        double salary = is.nextDouble();

        System.out.println("Your age is : " + age);
        System.out.println("Your salary is : " + salary);

        is.close();
        
    }

}