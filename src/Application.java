import java.util.Scanner;

public class Application {
    private final Scanner scanner = new Scanner(System.in);
    private final Calculator calculator = new Calculator();
    private static final int NUMBER_ONE = 0;
    private static final int NUMBER_TWO = 2;
    private static final int OPERATOR = 1;
    private static final String EXIT = "exit";
    private static final String MISTAKE = "ОШИБКА";
    public void run(){
        while (true) {
            String input = scanner.nextLine().trim();
            if (input.equals(EXIT)) {
                System.out.println();
                break;
            }
            processInput(input);
        }
    }
    private void processInput(String input){
        String[] number = input.split(" ");
        try {
            int numb1 = Integer.parseInt(number[NUMBER_ONE]);
            int numb2 = Integer.parseInt(number[NUMBER_TWO]);
            String oper = number[OPERATOR];
            int result = calculator.calculate(numb1,numb2,oper);
            print(numb1,numb2,oper,result);
        }catch (NumberFormatException e){
            System.out.println(MISTAKE);
        }
    }
    private void print(int numb1,int numb2,String operator,int result){
        if (numb2 != 0){
            System.out.println(numb1 +" "+ operator +" "+ numb2 +" = " +result);
        }

    }

}
