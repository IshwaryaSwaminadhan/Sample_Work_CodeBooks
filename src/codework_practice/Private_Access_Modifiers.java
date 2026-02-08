package codework_practice;

public class Private_Access_Modifiers {
	
	String name;
	int rollno;
	
	void display() {
		
		System.out.println(name);
		System.out.println(rollno);
		
	}
	
	public void setValues(String str, int num){
		
	name = str;
	rollno = num;
	
		
	}
		
}
 class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Private_Access_Modifiers codeio = new Private_Access_Modifiers();		
		codeio.setValues("Krishna", 48595);
		codeio.display();
		
		Private_Access_Modifiers viewer = new Private_Access_Modifiers();
		 viewer.name ="Radha";
		 viewer.rollno = 48596;
		 viewer.display();


	}

}
