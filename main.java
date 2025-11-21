 
import java.util.Scanner ;

class Calculator
{


 public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in) ;

        System.out.println("ENTER FIRST NUMBER:");
        int num1 = sc.nextInt() ;

        System.out.println("ENTER SECOND NUMBER:");
        int num2 = sc.nextInt() ;

        System.out.println("1. ADDITION");
        System.out.println("2. SUBSTRACTION");
        System.out.println("3. MULTIPLICATION");
        System.out.println("4. DIVIDE");
        System.out.println("ENTER YOUR CHOICE :");

        int ch = sc.nextInt() ;
        System.out.println("ENTER FIRST NUMBER:");
        int num1 = sc.nextInt() ;

        System.out.println("ENTER SECOND NUMBER:");
        int num2 = sc.nextInt() ;

        switch(ch)
        {
        case 1:
            {
                add(num1,num2) ;
                break ;

            }

        case 2:
            {
                sub(num1,num2) ;
                break ;
            }

        case 3:
        {
            multiplication(num1,num2) ;
            break ;
        }   

        case 4:
        {
            divide(num1,num2) ;
            break;
        } 

         default:
         {
            System.out.println("YOU HAVE ENTERED WRONG DATA");
            break ;
         }   

        }
    

    }

    public static void add(double a , double b)
    {
        System.out.println("ANSWER IS :"+(a+b));
    }

    public static void sub(double a ,double b)
    {
        System.out.println("ANSWER IS:"+(a-b));
    }

    public static void multiplication(double a , double b)
    {
        System.out.println("ANSWER IS:"+(a*b));
    }

    public static void divide(double a , double b)
    {
        System.out.println("ANSWER IS:"+(a/b));
    }
}
