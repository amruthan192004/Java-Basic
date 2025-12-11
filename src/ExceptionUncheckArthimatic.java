public class ExceptionUncheckArthimatic {
    public static void main(String[] args) //throws Exception (insted of try catch )
    {
        int a=5;
        int b=0;
        try // exception handling for UNckeck exception(Arthematic Exception )
        {
            int c=a/b;
            System.out.println(c);
        }
        catch (ArithmeticException e)
        {
            System.out.println();
            System.out.println(e);
        }
    }

    }
      /* Exception handling : distrubtion during the program Execution and solving is called handling
              it occurs only when the suitation is critical Suitation
           Types of Exception :
              1.Checked Exception :Exception occurs during the program excution  (whie compling )/complie time exception
              2.UnChecked Exception : occurs during Run time/Run time Exception
              3.Error : which can not solved by developers , but only with expert(complety terminated the program)

              -->>> This can be solved by 2 ways
               1. try catch method(try and catch are keyword)
                  ** we can create multiple  catch block for one try block
               2."throws"  keys used after the method signature
                 throw inside the method just to through  variable

         **finally keyword -->> executed even exception come or not , it will print by execution

         ur self from ,loc, edu, proj , excate proj , (tech ), stength and weekness(over come ), family background , long and short term gaoal
          answer for the project overcome with challenges


   throws and throw
   interface and abstarct class
   class and interface

 ^^^^ File.ReadAllLines
   read all lines at a time , ias alist oof string
   Syntax:
       List<String>lines = Files.raedALLLines(Paths.get("filename.txt"));
        *paths *files is a are classes
      -->>for each loop , while loop used for prohgramming  in array , list ,set

^^^^Delete the file
       File file =


       */
