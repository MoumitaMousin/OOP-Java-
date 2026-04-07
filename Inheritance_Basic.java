import java.util.*;

class Student{
  String name;
  String id;
  
  void setStudent(String name, String id){
    this.name = name;
    this.id = id;
  }
}

class Result extends Student{
  int marks;
  
  void setMarks(int marks){
    this.marks = marks;
  }
  void display(){
    System.out.println("Name:" + name);
    System.out.println("ID:" + id);
    System.out.println("Marks:" + marks);
  }
}


public class Main {
    public static void main(String[] args) {
      // Student S1 = new Student();
      
      // S1.setStudent("Ritu","1350");
      // System.out.println("Name: " + S1.name + " " +"ID:" + S1.id);
      
      Result r1 = new Result();
      r1.setStudent("Ritu","1350");
      r1.setMarks(80);
      r1.display();
      r1.display();
    }
}
