import java.util.Scanner;

public class JavaCalculator {
    public static double addNumbers(double [] nums){
        double sum = 0;
        for(double num: nums){
            sum += num;
        }
        return sum;
    }
    public static double multiplyNumbers(double [] nums){
        double mul = 1;
        for(double num: nums){
            mul *= num;
        }
        return mul;
    }
    public static double subtractNumbers(double [] nums){
        double result = nums[0];
        for(int i=1; i< nums.length; i++){
            result -= nums[i];
        }
        return result;
    }
    public static double divideNumbers(double [] nums){
        double result = nums[0];
        for(int i = 1; i< nums.length; i++){
            result /= nums[i];
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many numbers? ");
        int size = sc.nextInt();
        double [] numbers = new double[size];
        for(int i=0; i< size; i++){
            System.out.println("Please enter the "+ (i+1) +"th number:");
            numbers[i] = sc.nextDouble();
        }
        System.out.println("Please enter the operator (+, -, /, *): ");
        char operator = sc.next().charAt(0);
         double result = 0;

         switch (operator){
             case '+':
                 result = addNumbers(numbers);
                 break;
             case '-':
                 result = subtractNumbers(numbers);
                 break;
             case '/':
                 if(numbers[size - 1] == 0) System.out.println("Last number cannot be zero!");
                 else{result = divideNumbers(numbers);}
                 break;
             case '*':
                 result = multiplyNumbers(numbers);
                 break;

         }
        System.out.println("Result: " + result);


    }
}
