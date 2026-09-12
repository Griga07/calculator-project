public class Calculator {
    private static final String OPERATOR_PLUS = "+";
    private static final String OPERATOR_MINUS = "-";
    private static final String OPERATOR_MULTIPLY = "*";
    private static final String OPERATOR_DIVISION = "/";
    public static final String ERR_INVALID_FORMAT = "Ошибка: неверный формат. Используйте: число оператор число";
    private static final int ZERO = 0;
    public static final String ERR_DIVISION_BY_ZERO = "Ошибка: деление на ноль";
    public static int calculate(int firstNumber,int secondNumber,String operator){
        int result = 0;;
        switch (operator){
            case OPERATOR_PLUS:
                result =firstNumber+secondNumber;break;
            case OPERATOR_MINUS:
                result = firstNumber-secondNumber;break;
            case OPERATOR_MULTIPLY:
                result = firstNumber*secondNumber;break;
            case OPERATOR_DIVISION:
                try {
                    result = firstNumber/secondNumber;
                }catch (Exception e){
                    System.out.println("Ошибка бро,на ноль делить нельзя");
                }
                break;
        }
        return result;
        }
}
