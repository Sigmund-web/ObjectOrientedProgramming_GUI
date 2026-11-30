import java.util.Random;

public class ArithmeticModel {
   
    Random randomNumber = new Random();

    int number1;
    int number2;

    public void GenerateNumber() {

        number1 = randomNumber.nextInt(100) + 1;
        number2 = randomNumber.nextInt(100) + 1;

    }

    public static int CalculateAnswer(int number1, int number2, String operation) {

        switch (operation) {

            case "+":
                return number1 + number2;

            case "-":
                return number1 - number2;

            case "×":
                return number1 * number2;

            case "÷":
                return number1 / number2;

            default:
                return 0;
        }
    }

}
