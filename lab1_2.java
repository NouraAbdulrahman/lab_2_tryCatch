import java.util.InputMismatchException;
import java.util.Scanner;
public class lab1_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Q1----------------------------------------------------------------------------
        try {
            System.out.println(" Q1 ENTER FIRST NUMBER ");
            int number = input.nextInt();
            System.out.println("ENTER THE SECOND NUMBER ");
            int number2 = input.nextInt();
            int sum = number + number2;
            System.out.println(number + "+" + number2 + "=" + sum);
            int subtract = number - number2;
            System.out.println(number + "-" + number2 + "=" + subtract);
            int multiplay = number * number2;
            System.out.println(number + "*" + number2 + "=" + multiplay);
            int divide = number / number2;
            System.out.println(number + "/" + number2 + "=" + divide);
            int remainder = number % number2;
            System.out.println(number + "%" + number2 + "=" + remainder);
        } catch (InputMismatchException e) {
            System.out.println("please enter number integer ");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("again please enter number integer");
        }
        //Q2--------------------------------------------------------------------
        try {
            System.out.println("Q2 ENTER THE NUMBER ");
            int n = input.nextInt();
            for (int i = 1; i <= 10; i++) {
                System.out.println(n + "*" + i + "=" + (n * i));
            }
        } catch (InputMismatchException e) {
            System.out.println("please enter number integer ");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("please enter number integer ");
        }
        //Q3------------------------------------------------------------------

        try {
            System.out.println("Please enter the number Radius for example 7.5 ");
            double Radius = input.nextInt();
            double Perimeter = 2 * Math.PI * Radius;
            double area = Math.PI * Radius * Radius;

            System.out.println("Perimeter = " + Perimeter);
            System.out.println("Area is = " + area);
        } catch (InputMismatchException e) {
            System.out.println("please enter number ");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("again please enter number");
        }
        //Q4-----------------------------------------------------------------------

        try {
            System.out.println("Q4 ENTER THE COUNT OF NUMBER ");
            int countNumber = input.nextInt();
            int sum1 = 0;
            for (int i = 1; i <= countNumber; i++) {
                System.out.println("ENTER THE integer");
                int n1 = input.nextInt();
                sum1 += n1;
            }
            double average = (double) sum1 / countNumber;
            System.out.println("THE average is " + average);
        } catch (InputMismatchException e) {
            System.out.println("please enter number ");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("again please enter number");
        }
        //Q5--------------------------------------------------------------------------
        try {

            System.out.println("Input the First number ");
            int num1 = input.nextInt();
            System.out.println("Input the Second number ");
            int num2 = input.nextInt();
            System.out.println("Input the Third number ");
            int num3 = input.nextInt();
            int sum2 = num1 + num2;
            if (sum2 == num3) {
                throw new Exception("THE result is: true");
            } else
                System.out.println("THE result is: False");
        } catch (InputMismatchException e) {
            System.out.println("please enter number ");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("again please enter number");
        }
        //Q6 مااضفت هنا بسب حتي لو دخل  المسخدم رقم راح يحولها الي نص


        System.out.println("Q6 input a ward ");
        String WORD = input.next();
        String reverse = "";
        for (int i = WORD.length() - 1; i >= 0; i--) {
            reverse += WORD.charAt(i);
        }
        System.out.println("Reverse word: " + reverse);
        // Q9-------------------------------------------------------------------------
        try {
            System.out.println("Q9 Input a string: ");
            String text = input.nextLine();
            System.out.println("Input a number: ");
            int index = input.nextInt();
            System.out.println(text.charAt(index));
        } catch (InputMismatchException e) {
            System.out.println("please enter number ");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("again please enter number");
        }
        //Q10---------------------------------------------------------------
        double width = 5.5;
        double Height = 8.5;
        double Area = width * width;
        double Perimeter1 = 2 * (width + width);
        System.out.println("Area is 5.5 * 8.5 =" + Area);
        System.out.println("Perimeter is 2*(5.5+8.5)=" + Perimeter1);

        //Q11-------------------------------------------------------------------
        try {
            System.out.println("ENTER THE FIRST integer ");
            int num4 = input.nextInt();
            System.out.println("Enter the Second integer ");
            int num5 = input.nextInt();
            if (num4 != num5) {
                System.out.println(num4 + "!=" + num5);
                if (num4 < num5) {
                    System.out.println(num4 + "<" + num5);
                    if (num4 <= num5) {
                        System.out.println(num4 + "<=" + num5);
                    }
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("please enter number ");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("again please enter number");
        }

        //Q12------------------------------------------------------------------------
       try{
        System.out.println("input The second ");
        int seconds = input.nextInt();
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int ramainingSocnd = seconds % 60;
        System.out.printf("%02d:%02d:%02d%n", hours, minutes, seconds);
        } catch (InputMismatchException e) {
            System.out.println("please enter number ");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("again please enter number");
        }
        //Q13--------------------------------------------------------------------------
       try {
           System.out.println("Enter first number ");
           int n1 = input.nextInt();
           System.out.println("Enter Second number ");
           int n2 = input.nextInt();
           System.out.println("Enter third number ");
           int n3 = input.nextInt();
           System.out.println("Enter fourth number ");
           int n4 = input.nextInt();
           if (n1 == n2 && n1 == n3 && n1 == n4) {
               System.out.println("Number are equal");
           } else
               System.out.println("Number are NOT equal!");
       } catch (InputMismatchException e) {
        System.out.println("please enter number ");
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("again please enter number");
    }

        //Q14----------------------------------------------------------------------------
      try {
          System.out.println("Test Data Input a NUMBER ");

          int test = input.nextInt();
          if (test > 0) {
              System.out.println("Number is positive");
          } else if (test < 0) {
              System.out.println("Number is Negative ");
          } else
              System.out.println("Number is Zero");
        } catch (InputMismatchException e) {
        System.out.println("please enter number ");
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("again please enter number");
    }
        //Q15-----------------------------------------------------------------------------
    try {
        System.out.println("enter the number till the user wants ,End loop use -1");

        int positiveNumber = 0;
        int NegativeNumber = 0;
        int zeroNumber = 0;
        while (true) {
            int number8 = input.nextInt();
            if (number8 == -1) {
                break;
            }
            if (number8 > 0) {
                positiveNumber++;
            } else if (number8 < 0) {
                NegativeNumber++;
            } else {
                zeroNumber++;
            }

        }
        System.out.println(positiveNumber + " positive");
        System.out.println(NegativeNumber + " negative");
        System.out.println(zeroNumber + " zero");
    } catch (InputMismatchException e) {
        System.out.println("please enter number integer ");
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("again please enter number");
    }


        //Q16--------------------------------------------------------------------
      try{
          int num = 0;
        int reversenum = 0;
        System.out.println("Input your number and press enter: ");
        num = input.nextInt();
        while (num != 0) {
            reversenum = reversenum * 10;
            reversenum = reversenum + num % 10;
            num = num / 10;
        }

        System.out.println("Reverse of input number is: " + reversenum);
           } catch (InputMismatchException e) {
            System.out.println("please enter number ");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("again please enter number");
        }

        //Q17----------------------------------------------------------------------
       try {
           System.out.println("enter the number ");

           int first = input.nextInt();
           int max = first;
           int min = first;

           for (int i = 1; i < 4; i++) {
               int num11 = input.nextInt();
               max = Math.max(max, num11);
               min = Math.min(min, num11);
           }

           System.out.println("The large number : " + max);
           System.out.println("the small number : " + min);
          } catch (InputMismatchException e) {
        System.out.println("please enter number ");
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("again please enter number");
    }

        //Q18 -----------------------------------------------------------------
        String text1 = "java bootcamp";
        char target = 'a';
        int count = 0;
        for (int i = 0; i < text1.length(); i++) {
            if (text1.charAt(i) == target) {
                System.out.println("تم العثور على الحرف في الإندكس: " + i);
                count++;
            }
        }

        System.out.println("Number of a : " + count);



        try {
            System.out.println("ENTER THE NUMBER ");
            int number1 = input.nextInt();
            check(number1);
        } catch (InputMismatchException e) {
            System.out.println("please enter number integer ");
        }

        try {
            System.out.println("ENTER temperature in Centigrade");
            double temperature = input.nextDouble();
            Fahrenheit(temperature);
        } catch (InputMismatchException e) {
            System.out.println("please enter number integer ");
        }


    }


    //Q7-----------------------------------------------------
    public static void check(int number1) throws Exception {

        if (number1 % 2 == 0) {
            System.out.println("the number is even");

        } else
            System.out.println("the number is odd");
    }

    //Q8------------------------------------------------------------------
    public static void Fahrenheit(double temperature) throws Exception {

        double Fahrenheit = (temperature * 9 / 5) + 32;
        System.out.println("THE Temperature in Fahrenheit " + Fahrenheit);

    }
}


