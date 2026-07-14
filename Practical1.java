public class first{
    public static void main(String[]args){
        System.out.println("Hello World!!");
        System.out.println();

        int age =20;
        double salary= 35000.75;
        char grade ='A';
        boolean isStudent =true;
        String name ="Ritvik";

        System.out.println("Name: "+ name);
        System.out.println("Age: "+ age);
        System.out.println("Grade: "+ grade);
        System.out.println("Salary: "+ salary);
        System.out.println("Student: "+ isStudent);
        System.out.println();
        System.out.println();
        // IMPLICIT TYPE CASTING
        int number =20;
        double result = number;
        System.out.println("IMPLICIT TYPE CASTING:");
        System.out.println("Integer Value: "+number);
        System.out.println("Integer to Double:"+result);
        System.out.println();
        System.out.println();

        //EXPLICIT TYPE CASTING
        double marks =89.75;
        int totalMarks =(int)marks;
        System.out.println("EXPLICIT TYPE CASTING:");
        System.out.println("Double Value: "+marks);
        System.out.println("Double to Integer: "+totalMarks);





    }
}