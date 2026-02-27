import java.util.Scanner;
public class class_ {
    //
    String name;
    int roll_no;
    String section;

    //initializer students information from class
    class_(String name, int roll_no, String section){
        this.name = name;
        this.roll_no = roll_no;
        this.section = section;
    }

    //method for printing details of student 
    public void printDetails(){
        System.out.print("Student Details : ");
        System.out.println("Name : " + this.name + " , " + "Roll no : " + this.roll_no + " , " + "Section : " + section );
    }

    //Main class or starting point
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name :");
        String name = sc.nextLine();
        System.out.print("Enter Roll no :");
        int roll_no = sc.nextInt();
        System.out.print("Enter section :");
        String section = sc.next();



        class_ s1 = new class_(name , roll_no , section);

        s1.printDetails();

        sc.close();

    }
}