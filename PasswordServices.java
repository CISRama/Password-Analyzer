import java.util.*;

public class PasswordServices {

    public static void main(String[] args) {

        // declare and initialize variables
        int x = 0;
        double len;

        // do-while loop to keep showing the menu
        do {
            System.out.println("Welcome to our password services project");
            System.out.println("To generate passwords, please enter 1");
            System.out.println("To check the strength of your password, please enter 2");
            System.out.println("To generate passwords and check their strengths, please enter 3");
            System.out.println("To exit the program, please enter 0");

            // Scanner to read user input
            Scanner input = new Scanner(System.in);

            // variable for menu choice
            int Choice = input.nextInt();

            switch (Choice) {

                // case 0: exit the program
                case 0:
                    System.out.println("Message: Program ended");
                    break;

                // case 1: generate passwords only
                case 1:
                    System.out.println("Enter the password length:");

                    // check if input is a double number
                    if (input.hasNextDouble()) {
                        len = input.nextDouble();

                        // check if length is an integer
                        if (len % 1 != 0) {
                            System.out.println("Length should be a positive integer");
                            break;
                        }

                        // check if length is positive
                        if (len <= 0) {
                            System.out.println("Length should be a positive integer");
                            break;
                        }

                        // generate and print passwords
                        String[] passwords = generatePasswords(len);
                        printPasswords(passwords);
                    }
                    break;

                // case 2: check password strength
                case 2:
                    System.out.println("Enter your password:");
                    String password = input.next();

                    // check strength of the password
                    int score = checkStrength(password);

                    // print password strength
                    printStrength(score);
                    break;

                // case 3: generate passwords and check their strength
                case 3:
                    System.out.println("Enter the password length:");
                    len = input.nextDouble();

                    // check if length is an integer
                    if (len % 1 != 0) {
                        System.out.println("Password length should be a positive integer");
                        break;
                    }

                    // check if length is positive
                    if (len <= 0) {
                        System.out.println("Length should be a positive integer");
                        break;
                    }

                    // generate passwords
                    String[] passwords = generatePasswords(len);

                    // array to store strength scores
                    int[] scores = new int[passwords.length];

                    // calculate strength for each password
                    for (int i = 0; i < passwords.length; i++) {
                        scores[i] = checkStrength(passwords[i]);
                    }

                    // print passwords with their strength
                    printPasswords(passwords, scores);
                    System.out.println("");
                    break;

                // default case for invalid input
                default:
                    System.out.println("Error: Invalid entry");
            }

        } while (x != 4);
    }

    /**
     * This method generates three random passwords
     * using Math.random()
     *
     * @param len password length
     * @return array of generated passwords
     */
    public static String[] generatePasswords(double len) {

        // declare variables
        int i, j;
        String[] passwords = new String[3];

        // all possible characters for password
        String passwordChars =
                "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz!@#$%^&*()_+,./?";

        // loop to generate each password
        for (i = 0; i < passwords.length; i++) {

            // StringBuilder to build password
            StringBuilder pass = new StringBuilder((int) len);

            // loop to add random characters
            for (j = 0; j < (int) len; j++) {
                int randomIndex = (int) (Math.random() * passwordChars.length());
                pass.append(passwordChars.charAt(randomIndex));
            }

            // store generated password
            passwords[i] = pass.toString();
        }

        return passwords;
    }

    /**
     * This method prints passwords only
     *
     * @param passwords array of passwords
     */
    public static void printPasswords(String[] passwords) {
        System.out.println("Here are a few options:");
        for (String pass : passwords) {
            System.out.println(pass);
        }
    }

    /**
     * This method prints passwords with their strength messages
     *
     * @param passwords array of passwords
     * @param scores array of strength scores
     */
    public static void printPasswords(String[] passwords, int[] scores) {
        for (int i = 0; i < passwords.length; i++) {
            System.out.println(passwords[i] + " " + getStrengthMessage(scores[i]));
        }
    }

    /**
     * This method checks the strength of a password
     *
     * @param s password string
     * @return score of the password
     */
    public static int checkStrength(String s) {

        // boolean flags for password conditions
        boolean upperCase = false;
        boolean lowerCase = false;
        boolean digit = false;
        boolean symbol = false;

        // score variable
        int score = 0;
        int i = 0;

        // loop through each character in the password
        while (i < s.length()) {
            char ch = s.charAt(i);

            // check character type
            if (Character.isUpperCase(ch)) {
                upperCase = true;
            } else if (Character.isLowerCase(ch)) {
                lowerCase = true;
            } else if (Character.isDigit(ch)) {
                digit = true;
            } else {
                symbol = true;
            }
            i++;
        }

        // increase score based on conditions
        if (upperCase) score++;
        if (lowerCase) score++;
        if (digit) score++;
        if (symbol) score++;
        if (s.length() >= 8) score++;

        return score;
    }

    /**
     * This method prints password strength message
     *
     * @param score password score
     */
    public static void printStrength(int score) {
        System.out.println(getStrengthMessage(score));
    }

    /**
     * This method returns the strength message
     *
     * @param score password score
     * @return strength message
     */
    private static String getStrengthMessage(int score) {

        if (score == 5) {
            return "This is a very good password!";
        } else if (score == 4) {
            return "This is a good password, but you can still do better";
        } else if (score == 3) {
            return "This is a medium password, try making it better";
        } else {
            return "This is a weak password, you should find a new one!";
        }
    }
}
