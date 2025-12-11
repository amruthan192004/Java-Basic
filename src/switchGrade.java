import java.util.Scanner;

public class switchGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Marks from 1 to 100");
        int grade = sc.nextInt();
        switch (grade)
            {
              case 90:
              System.out.println("A grade");
              break;
              case 80:
                  System.out.println("B grade");
                  break;
                  case 70:
                      System.out.println("C grade");
                      break;
                      case 60:
                          System.out.println("D grade");
                          break;
                          case 50:
                              System.out.println("E grade");
                              break;
                              case 40:
                                  System.out.println("Fail");
                                  break;
                default:
                    System.out.println("enter invaild marks ");
            }
            }

        }
