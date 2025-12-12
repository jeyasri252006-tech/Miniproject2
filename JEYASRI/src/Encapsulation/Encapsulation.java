package Encapsulation;
class Student{
	private int age=10;
	int age2=28;
	public int getAge() {
		return age;
	}

public void setge(int newage) {
		age=newage;
		}
}
public class Encapsulation {

	public static void main(String[] args) {
		Student s=new Student();
		Student a=new Student();
		System.out.println(s.age2);
		s.setge(20);
		a.setge(45);
		System.out.println("s.age");
		Student S=new Student();
		System.out.println(s.getAge());
		System.out.println(a.getAge());
	}

}
