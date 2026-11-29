import java.util.Scanner;

public class SimplifyFraction {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Fraction Simplificator");
        System.out.println("Input numerator value:");
        int numerator = sc.nextInt();
        System.out.println("Input denominator value:");
       int denominator = sc.nextInt();

       System.out.println("Original Fraction "+numerator+"/"+denominator);
       //int subtract = numerator;
        int temp = numerator;
        int subtract = denominator;

      do{
          if (temp < subtract) {


              subtract  = Math.abs(temp - subtract);
              temp = Math.abs(subtract - temp);
              //System.out.println(subtract+" "+temp);



          }else{
              subtract  = Math.abs(temp - subtract);
              temp = temp - subtract;
              //System.out.println(subtract+" "+temp);



          }


             //


      }while(subtract != temp);

       int newdenominator = denominator/temp;
       int newnumerator = numerator/temp;
       System.out.println("Simplify Fraction:"+newnumerator+"/"+newdenominator);

    }
}
