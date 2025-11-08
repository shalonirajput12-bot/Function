import java.util.*;

public class printMyName{
    public static void myName(String name){
        System.out.println("My name is :"+name);
        return;
    }

    public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter your name :");
    String name= sc.nextLine();

    myName(name);

}

}

