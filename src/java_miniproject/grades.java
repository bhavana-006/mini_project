import java.util.Scanner;

class Grade {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

			
System.out.println("Enter Your Marks:");
int mark = sc.nextInt();
		
String grade = null;
		
if(mark>=90) {
grade="A";
System.out.println("A");
			
}else if (mark>=70) {
grade="B";
System.out.println("B");
}else if(mark>=60)
{
grade="C";
System.out.println("C");

}else if(mark>=35) {
grade="D";
System.out.println("D");

}else {
System.out.println("F"+"Congratulation Your fail");
}
		

}
		
}