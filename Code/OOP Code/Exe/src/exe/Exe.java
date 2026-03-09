
package exe;
   import java.util.Scanner; // Muhammad Abdullah 73052
     
public class Exe { 
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in); // Muhammad Abdullah 73052
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        Class1 a= new Class1();
        int result=a.factorial(n);
        System.out.println("Factorial is: "+result); // Muhammad Abdullah 73052
        a.pattern();
        int result2=a.length();
        System.out.println("Length of array is: "+result2);
        a.palindrome();
        a.Primenum();// Muhammad Abdullah 73052
        a.swap1();
        a.swap2();
    } // Muhammad Abdullah 73052
}
    
