import java.util.Scanner;
class GST{
public static void main(String[]args){

Scanner sc = new Scanner(System.in);

String productname;
double price, GST,gstAmount, finalprice;

System.out.println("Enter product name=");
productname= sc.nextLine();


System.out.println("Enter product price=");
price = sc.nextDouble();


System.out.println("Enter product GST Rate=");
GST = sc.nextDouble();

gstAmount = price + GST;

finalprice = price + gstAmount;

System.out.println("Product Name: " + productname);
System.out.println("Product price: " + price);
System.out.println("Product GST amount: " + gstAmount);
System.out.println("Product final price : " + finalprice);

sc.close();
}
}


