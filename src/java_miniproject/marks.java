import java.util.Scanner;
class Marks{
public static void main(String[]args){

Scanner sc = new Scanner(System.in);

	int sub1, sub2, sub3, sub4, sub5;
	int Total;
	int percentage;
	
	System.out.println("Enter marks of subject 1: ");
	sub1 = sc.nextInt();

 	System.out.print("Enter marks for Subject 2: ");
        sub2 = sc.nextInt();

        System.out.print("Enter marks for Subject 3: ");
        sub3 = sc.nextInt();

        System.out.print("Enter marks for Subject 4: ");
        sub4 = sc.nextInt();

        System.out.print("Enter marks for Subject 5: ");
        sub5 = sc.nextInt();

	total = sub1 + sub2 + sub3 + sub4 + sub5;

        percentage = (total / 500.0) * 100;


        System.out.println("Subject 1 Marks: " + sub1);
        System.out.println("Subject 2 Marks: " + sub2);
        System.out.println("Subject 3 Marks: " + sub3);
        System.out.println("Subject 4 Marks: " + sub4);
        System.out.println("Subject 5 Marks: " + sub5);

        System.out.println("Total Marks: " + total + "/500");
        System.out.println("Percentage: " + percentage + "%");

 
    }
}