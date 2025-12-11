import java.util.Scanner;

public class elseifmarks {
    public static void main(String[] args) {
        Scanner mark = new Scanner(System.in);
        System.out.println("Enter the marks from 1 to 100 :");
        int marks = mark.nextInt();
        if (marks <=100) {
            System.out.println(" A grade");
        } else if (marks <=80) {
            System.out.println(" B grade");
        } else if (marks <= 70) {
            System.out.println(" C grade");
        } else if (marks <= 60) {
            System.out.println(" D grade");
        } else if (marks <= 50) {
            System.out.println(" E grade");
        }
        else if (marks <= 40) {
            System.out.println(" Fail");
        }
         else {
            System.out.println(" not valid");
        }

        }
    }

