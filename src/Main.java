import java.sql.Array;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        List<String> history = new ArrayList<>();

        System.out.println("=== Java 계산기 ===");

        while (running) {

            showMenu();

            int menuNumber = readMenuNumber(scanner);

            switch (menuNumber) {
                case 1:
                    boolean runningCalc = true;
                    while (runningCalc) {
                        double firstNumber = readNumber(scanner, "첫 번째 숫자를 입력하세요: ");

                        String operator = readOperator(scanner);

                        double secondNumber = 0;
                        if (!operator.equals("sqrt")) {
                            secondNumber = readNumber(scanner, "두 번째 숫자를 입력하세요: ");
                        }

                        try {
                            double result = calculate(firstNumber, operator, secondNumber);
                            String resultString;
                            if (operator.equals("sqrt")) {
                                resultString = firstNumber + "의 제곱근: " + result;
                            } else {
                                resultString = firstNumber + " " + operator + " " + secondNumber + " = " + result;
                            }
                            history.add(history.size() + 1 + ") " + resultString);
                            System.out.println("결과: " + resultString);
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }

                        System.out.println();

                        String isCalc = readContinue(scanner);
                        if (isCalc.equals("n")) {
                            runningCalc = false;
                        }
                    }
                    break;
                case 2:
                    for (String s : history) {
                        System.out.println(s);
                    }
                    break;
                case 3:
                    history.clear();
                    System.out.println("계산 이력을 모두 삭제했습니다.");
                    break;
                case 0:
                    running = false;
                    System.out.println("계산기를 종료합니다.");
                    scanner.close();
                    break;
                default:
                    System.out.println("잘못된 메뉴 번호입니다. 다시 선택해주세요.");
            }
        }
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("=== 계산기 메뉴 ===");
        System.out.println("1. 계산하기");
        System.out.println("2. 계산 이력 보기");
        System.out.println("3. 이력 지우기");
        System.out.println("0. 종료");
        System.out.print("선택: ");
    }

    private static int readMenuNumber(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("메뉴는 숫자로 입력해주세요.");
                System.out.print("선택: ");
                scanner.nextLine(); // 잘못된 입력 제거
            }
        }
    }

    private static double calculate(double firstNumber, String operator, double secondNumber) {
        switch (operator) {
            case "+":
                return firstNumber + secondNumber;
            case "-":
                return firstNumber - secondNumber;
            case "*":
                return firstNumber * secondNumber;
            case "/":
                if (secondNumber == 0) {
                    throw new IllegalArgumentException("0으로 나눌 수 없습니다.");
                }
                return firstNumber / secondNumber;
            case "%":
                if (secondNumber == 0) {
                    throw new IllegalArgumentException("0으로 나눌 수 없습니다.");
                }
                return firstNumber % secondNumber;
            case "^":
                return Math.pow(firstNumber, secondNumber);
            case "sqrt":
                return Math.sqrt(firstNumber);
            default:
                throw new IllegalArgumentException("지원하지 않는 연산자입니다.");
        }
    }

    private static double readNumber(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("숫자를 입력해주세요.");
                scanner.nextLine(); // 잘못된 입력 제거
            }
        }
    }

    private static String readOperator(Scanner scanner) {
        while (true) {
            System.out.print("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
            String op = scanner.next();

            if (op.equals("+") || op.equals("-") || op.equals("*") || op.equals("/") ||
                    op.equals("%") || op.equals("^") || op.equals("sqrt")) {
                return op;
            }

            System.out.println("잘못된 연산자입니다. 다시 입력해주세요.");
        }
    }

    private static String readContinue(Scanner scanner) {
        while (true) {
            System.out.print("계속 계산하시겠습니까? (y/n): ");
            String isContinue = scanner.next();

            if (isContinue.equals("y") || isContinue.equals("n")) {
                return isContinue;
            }

            System.out.println("잘못된 명령입니다. 다시 입력해주세요.");
        }
    }
}
