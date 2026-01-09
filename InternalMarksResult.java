

import java.util.Scanner;
public class InternalMarksResult{
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
System.out.print("Enter Student Name:");
String name=sc.nextLine();
System.out.print("Enter marks for Subject 1:");
int m1=sc.nextInt();
System.out.print("Enter marks for Subject 2:");
int m2=sc.nextInt();
System.out.print("Enter marks for Subject 3:");
int m3=sc.nextInt();
int total=m1+m2+m3;
double average=total/3.0;
String result;
if(m1 >=35 && m2 >=35 && m3 >=35){
  result = "PASS";
}else{
  result = "FAIL";
}
String grade;
if(average >= 75) {
  grade = "Distinction";
} else if(average >=60) {
   grade = "First Class";
} else if(average >=50) {
   grade = "Second Class";
} else {
   grade = "No Grade";
}
System.out.println("\n---Internal Marks & Results---");
System.out.println("Student Name :"+name);
System.out.println("Total Marks :"+total);
System.out.println("Average :"+average);
System.out.println("Result :"+result);
System.out.println("Grade :"+grade);

sc.close();
}
}

  
 