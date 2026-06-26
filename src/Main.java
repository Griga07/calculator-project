import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Тесты ---");
        System.out.println("5 + 3 = " + calculate(5, 3, "+"));   // ожидается: 8
        System.out.println("5 / 2 = " + calculate(5, 2, "/"));   // ожидается: 2
        System.out.println("10 - 3 = " + calculate(10, 3, "-")); // ожидается: 7
        System.out.println("4 * 6 = " + calculate(4, 6, "*"));   // ожидается: 24
        System.out.println("--- Конец тестов ---");

        Scanner scanner = new Scanner(System.in);
        while (true){
            String str = scanner.nextLine();
            if (str.equals("exit")){
                break;
            }
            String[] number = str.split(" ");
            try {
                int numb1 = Integer.parseInt(number[0]);
                int numb2 = Integer.parseInt(number[2]);
                String oper = number[1];
                calculate(numb1,numb2,oper);
            }catch (NumberFormatException e){
                System.out.println("ошибка");
            }

        }
    }
    private static int calculate(int a,int b,String operator){
        int number1=a;
        int number2=b;
        int result = 0;
        String operation=operator;
            switch (operation){
                case "+":
                    result = number1+number2;
                    break;
                case "-":
                    result = number1-number2;
                    break;
                case "*":
                    result = number1*number2;
                    break;
                case "/":
                    try {
                        result = number1/number2;
                    }catch (Exception e){
                        System.out.println("Ошибка бро,на ноль делить нельзя");
                    }
                    break;
            }
        if (result != 0){
            System.out.println(number1+" "+operator+" "+number2+" = "+result);
        }
        return result;
    }

}

