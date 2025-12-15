package recursion_1;
/**
 *
 * @author Koushik
 */
public class Recursion_1 {
    

    public static void main(String[] args) {
        System.out.println("Program started");
        int result = factorial(8);
        System.out.println("Result : "+result);
    }

    public static int factorial(int a)
    {   
        if(a == 0 || a == 1) return 1;       
        return a * factorial(a-1);
    }
}
