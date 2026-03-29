import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Encrypt File");
        System.out.println("2. Decrypt File");

        int choice = sc.nextInt();

        System.out.println("Enter input file path:");
        String input = sc.next();

        System.out.println("Enter output file path:");
        String output = sc.next();

        if (choice == 1) {
            FileEncryption.encryptFile(input, output);
        } else if (choice == 2) {
            FileDecryption.decryptFile(input, output);
        } else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}//cd src
//javac *.java
//java LoginGUI(output ka liya )