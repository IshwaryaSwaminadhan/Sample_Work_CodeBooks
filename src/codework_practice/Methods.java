package codework_practice;

public class Methods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		natPrint(10);
		add();
		adds(10,15);
		System.out.println(sum(45,25));
		System.out.println("You have called the add method");
 
		/* Parameterized Non-void Function here return we used for perform additional functionality*/
		
		int res = sum(10,15); /* here we are storing the return type result */
		res = res *10; /* using the return type from the sum() parameterized Non-void Function/method
		 we perform another operation according to our use */
		System.out.println(res);
		
	}
	
	/* Void Function without any Parameters*/
public static void add() {
		int a =10;
		int b =5;
		int c = a+b;		
		System.out.println(c);
	}
/* Void Function with Parameters*/

public static void adds(int a , int b) {
	
	int c= a+b;
	
	System.out.println(c);
	
	
}

/* Parameterized Non-void Function --> Here before method name we keep 'int' referring that 
 * we are going to return output as integer data type*/
/* Parameterized Non-void Function --> here return we used for perform additional functionality*/
public static int sum(int b, int c) {
	
	int a = b+c;

	//System.out.println(a);
	return a;
	
}

/* Recursions */

public static void natPrint(int n) {
    // Base Case
    if (n == 1) {
        System.out.println(1);
    }
    // Recursive Case
    else {
        System.out.println(n);
        natPrint(n - 1); 
    }
}



}


