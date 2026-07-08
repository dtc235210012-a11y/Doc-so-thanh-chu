import java.util.Scanner;

public class NumberToWords {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number: ");
        int number = scanner.nextInt();

        if (number < 0 || number > 999) {
            System.out.println("Out of ability");
        } else {
            System.out.println(readNumber(number));
        }

        scanner.close();
    }


    // Hàm đọc số
    public static String readNumber(int number) {

        if (number < 10) {
            return readOneDigit(number);
        }

        else if (number < 20) {
            return readTeen(number);
        }

        else if (number < 100) {
            return readTwoDigits(number);
        }

        else {
            return readThreeDigits(number);
        }
    }


    // Bước 2: Đọc số có 1 chữ số
    public static String readOneDigit(int number) {

        switch (number) {
            case 0:
                return "zero";
            case 1:
                return "one";
            case 2:
                return "two";
            case 3:
                return "three";
            case 4:
                return "four";
            case 5:
                return "five";
            case 6:
                return "six";
            case 7:
                return "seven";
            case 8:
                return "eight";
            case 9:
                return "nine";
            default:
                return "Out of ability";
        }
    }


    // Bước 3: Đọc số từ 10 đến 19
    public static String readTeen(int number) {

        int ones = number % 10;

        switch (ones) {
            case 0:
                return "ten";
            case 1:
                return "eleven";
            case 2:
                return "twelve";
            case 3:
                return "thirteen";
            case 4:
                return "fourteen";
            case 5:
                return "fifteen";
            case 6:
                return "sixteen";
            case 7:
                return "seventeen";
            case 8:
                return "eighteen";
            case 9:
                return "nineteen";
            default:
                return "";
        }
    }


    // Bước 4: Đọc số từ 20 đến 99
    public static String readTwoDigits(int number) {

        int tens = number / 10;
        int ones = number % 10;

        String result = "";

        switch (tens) {
            case 2:
                result = "twenty";
                break;
            case 3:
                result = "thirty";
                break;
            case 4:
                result = "forty";
                break;
            case 5:
                result = "fifty";
                break;
            case 6:
                result = "sixty";
                break;
            case 7:
                result = "seventy";
                break;
            case 8:
                result = "eighty";
                break;
            case 9:
                result = "ninety";
                break;
        }

        if (ones != 0) {
            result += " " + readOneDigit(ones);
        }

        return result;
    }


    // Bước 5: Đọc số có 3 chữ số
    public static String readThreeDigits(int number) {

        int hundreds = number / 100;
        int remainder = number % 100;


        String result = readOneDigit(hundreds) + " hundred";


        if (remainder != 0) {

            result += " and ";

            result += readNumber(remainder);
        }


        return result;
    }
}