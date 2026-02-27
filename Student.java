public class Student {
    String name;
    int roll_no;
    String section;

    Student(String name, int roll_no, String section){
        this.name = name;
        this.roll_no = roll_no;
        this.section = section;
    }

    public void printDetails(){
        System.out.print("Student Details : ");
        System.out.println("Name : " + this.name + ", Roll no. : " + this.roll_no +", Section : " + this.section);
    }

    public static void main (String[] args ){
        //creating object 
        Student s1 = new Student("Alex ", 20 , "A ");
        s1.printDetails();
    }
}
