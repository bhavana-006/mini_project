import java.util.Scanner;

class Scholarship {

public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("Enter Your Income:");
int income = sc.nextInt();


System.out.println("Enter Your Marks:");
int marks = sc.nextInt();


	
if(marks>=70)	{
if(income<=800000){
System.out.print("eligible for scolarship ");
} else{
System.out.print("You'r not eligible for scholarship : your income is too High ");
}
}else{
System.out.print("Your not eligible for scholarship : your marks are too Low ");
}

 }
}