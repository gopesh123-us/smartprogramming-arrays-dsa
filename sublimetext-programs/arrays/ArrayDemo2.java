import java.util.Arrays;


class ArrayDemo2 {

	public static void main(String[] args)
	{
		System.out.println("Hello!! - ArrayDemo");
		
		int[] a = new int[]{12,24,22}; 

		System.out.println(Arrays.toString(a));

		Student[] students = new Student[3];
		students[0] = new Student("Gopesh Sharma", 20);
		students[1]= new Student("Ram Kumar", 35);
		students[2]= new Student("Sunita Sharma", 30);

		for (int i = 0; i < students.length; i++){

			System.out.println(students[i].getName());
			System.out.println(students[i].getAge());

		}
	
	}
}

class Student  {

	private String name;
	private int age;

	public Student(String theName, int theAge){
		this.name = theName;
		this.age = theAge;
	}

	public String getName(){
		return this.name;
	}

	public int getAge(){
		return this.age;
	}

	public void setName(String theName){
		this.name = theName;
	}

	public void setAge(int theAge){
		this.age = theAge;
	}

}