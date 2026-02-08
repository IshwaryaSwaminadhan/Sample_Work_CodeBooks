package codework_practice;

class ApplForm{
	
	String name;
	int rollno;
	
	public void display() {		
		System.out.println(name);
		System.out.println(rollno);		
	}
	
	public void SetValues(String str, int num){
		
		name = str;
		rollno = num;	
		
	}
		
}
public class Access_Modifiers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplForm codeio = new ApplForm();		
		codeio.SetValues("Krishna", 48595);
		codeio.display();
		
		ApplForm viewer = new ApplForm();
		 viewer.name ="Radha";
		 viewer.rollno = 48596;
		 viewer.display();

	}

}
