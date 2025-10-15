class Person{
	void introduce(){
		System.out.println("I am a person.");
	}
}
class Student extends Person{
	void Study(){
		System.out.println("I am studying.");
	}
}
class CollegeStudent extends Student{
	void attendlecture(){
		System.out.println("I am attending a college lectures. in SRGEC");
	}
}
public class MultilevelInheritancePerson{
	public static void main(String[]args){
		CollegeStudent cs = new CollegeStudent();
		cs.introduce();
		cs.Study();
		cs.attendlecture();
	}
}