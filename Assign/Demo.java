package Assign;

public class Demo {
    public static void main(String[] args) {
        int a =10,b=5,c=5,x,y;
        try{
            x = a/(b-c);
            System.out.println(x);
            y= a/(b+c);
            System.out.println(y);
        }
        catch(ArithmeticException e){
            System.out.println("Division by zero error");
        }
        y= a/(b+c);
         System.out.println(y);
    }
}
