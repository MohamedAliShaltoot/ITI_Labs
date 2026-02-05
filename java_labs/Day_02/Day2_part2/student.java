
//name, age, track


 class Student{
	
	//attributes
 private String name;
	private String track;
	private int age;
	
	//constructors
	public Student(){
		
	}
	
	public Student(String _name,String _track,int _age){
		name=_name;
		track=_track;
		if(_age>6) {age=_age;}
	}
	
	//setters
	public void setName(String _name){
		name=_name;
	}
	public void setAge(int _age){
		if(age>16)age=_age;
		else{
			System.out.println("Warning [age < 16] will set your age to 16 \n \n");
			age=16;
		}
		
		
	}
	public void setTrack(String _track){
		track=_track;
	}
	
	//getters
	public String getName(){
		return name;
	}
	public String getTrack(){
		return track;
	}
	public int getAge(){
		return age;
	}
	// methods
	public void printDetails(){
		System.out.println("Your name is " + name +" ,your track is "+ track+" ,and your age is "+age);
	}
}

class Main{

public static void main(String [] args ){
	// objs with parameter constructor
	
Student s1 = new Student("Mohamed","mobile",23);
Student s2 = new Student("Ali","Data Managment",23);

// objs with default constructor

Student s3 = new Student();
s3.setAge(2);
s3.setName("Ahmed");
s3.setTrack("UI");

s1.printDetails();
s2.printDetails();
s3.printDetails();




}

}