package codework_practice;

 class Mycode{
	
	 int xzp = 45;
static String htd = "sanam";
	 
	 String toronto() {
		 
		System.out.println("hey "+htd);
		
		return htd;
		 
	 }
	
}

public class Sample_work extends Mycode {
	
    private String name;
    private int age;
    
  
    static int x ;

    int instvar; /* assigning instance variable working purpose->They belong to an instance of the class and
     are created when an object is instantiated.*/
    
    public static int add(int a, int b) {
        return a + b;
    }
    
    // Constructor
    public Sample_work(String names, int sameage) {
        this.name = names;
        this.age = sameage;
        
    }
    // another constructor
    
    public Sample_work(){
    
    /* this constructor for the instance variable because above constructor 
     * already we used for the another object creation part so */
    	
    }
    // Method
    public void greet() {
    	
    	Sample_work.x=75; /* this about static variable task*/
        System.out.println("Hello, my name is " + name);
        System.out.println("Hello, my age is " + age);
        System.out.println("Hey i am static variable" + x);
       //System.out.println(myage);
    }

    public static void main(String[] args) {

    	Sample_work person1 = new Sample_work("John", 30);
    	Sample_work person2 = new Sample_work("Mary", 25);
    	
    	//This part regarding Instance Variable working process
    	
    	 Sample_work instobj = new Sample_work();
    	 instobj.instvar=9999;
    	  System.out.println(instobj.instvar);

        person1.greet();
        person2.greet();
        
        
      //This part regarding static Variable working process 
        
        Sample_work.x=54968;
        
        System.out.println(Sample_work.x);
         
        int result = Sample_work.add(3, 5);
        System.out.println(result);  // Outp
        
    	// For class Mycode got extends so here we gave example
    	try {
			System.out.println("hey "+htd);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	// About Arrays and its variable declaration
       	
    	int [] my_arr_var_name = {45,5,9,5,6,9,3,5,7,2};
    	
    	int sammon1 = my_arr_var_name[0];
    	
    	int length = my_arr_var_name.length;
    	
    	System.out.println("Hey this is your Array and it holds interger type of data = "+sammon1);
    	
    	System.out.println("Hey here you are used to find the lenght of an array = "+length);
    	
        // variable declaration or assigning type1
        
        String myname;
        myname = "Jonita Gandhi";
        
        System.out.println("Hey i am biggest fan of "+myname);
        System.out.println(myname);
        
        /*variable declaration or assigning type2 (first u assign some value in variable then u
         *  assign another value for that same variable it will take 2nd assigned value)  */ 
        
      int myage = 25;        
        myage = 30;
       
        System.out.println(myage);
        
        /*variable declaration or assigning type2 -->If you don't want others (or yourself) to overwrite existing values, 
         * use the final keyword (this will declare the variable as "final" or "constant", which means unchangeable and read-only): */ 
       final int urage = 65;
     
        System.out.println(urage);
        
        /*Other types of variable declarations */
        
        char cook = 'Y';
        boolean eat = true;
        float decs = 19.66f;
         System.out.println(eat);
         System.out.println(decs);
         System.out.println(cook);
        
         /* Operators (Arithmetic,Assigning, logical, Comparison,bitwise operators and most imp-->Unary Operator )  */
         
         int numr1 = 20;
         numr1+=2; // formula --> numr1 = numr1 +2 
         
         System.out.println("Hey some different formula == "+numr1);
         int numr2 = 50;
         
         // Unary Operators (++ ,--)
         System.out.println("Here your's Decrement Operator results "+ --numr2);// -1+numr2=-1+50=49
         
         System.out.println("Here your's Increment Operator results "+ ++numr2);/* 1+numr2=1+49 = 50 (it get above SOP results as 
         numr2 because it over ride the first assigned values and it takes last value that get assigned to 'numr2') */
       
         int add = (numr1+numr2)/2;
         int multi = numr1*numr2;
         
         System.out.println(+add);
         System.out.println("Here your Multiply Result ==  " +multi);
         
        int $projectcost = 5000;
        float $paidamount = 2000.56678f;
        
        float $Pendingamount = $projectcost-$paidamount;
        
        System.out.println("Total Pending Amount is for Enquiry ID = "+$Pendingamount);
        
        int x=45;
        int y=50;
        boolean z=(x>=y);
        
        System.out.println(!(x>y && y<x)); //Logical Operators
        System.out.println(!(x<y && y>x)); //Logical Operators
        
        System.out.println("Comparsion Operator converted like formula using Z variable :" + z);
        
        System.out.println(x>=y); //Comparison Operators
        System.out.println(x <= y); //Comparison Operators
        System.out.println(x == y);
        
       
        Integer a = 100;
        Integer b = 100;

        Integer c = 200;
        Integer d = 200;

        // Comparing references
        System.out.println("Comparing references for 100: " + (a == b));  // Outputs: true
        System.out.println("Comparing references for 200: " + (c == d));  // Outputs: false

        // Comparing values
        System.out.println("Comparing values for 100: " + (a.equals(b)));  // Outputs: true
        System.out.println("Comparing values for 200: " + (c.equals(d)));  // Outputs: true       

        
        int g=10;  
        System.out.println(g++);//10 (11)  
        System.out.println(++g);//12  
        System.out.println(g--);//12 (11)   
        
        int p =12;
        System.out.println(g+p);
        
  /* Operators Operations here we are going to perform and
  * types of Operators -->Arithmetic,Assignment,Comparision,Unary,Bitwise and Logical Operators */
        
     //Arithmetic Operators
        int w1 = 200 , w2 = 500;
        float w = w1 + w2;
        int q=w1-w2;
        int s= w1*w2;
        int u=w2/w2;
        int r =w2%w1;
        System.out.println("this is Add Operator = "+w);        
        System.out.println(w1+w2);
        System.out.println("This is Subtract Operator = " +q);
        System.out.println("This is Multiply Operator = " +s);
        System.out.println("This is Division Operator = " +u);
        System.out.println("This is Module Operator = " +r);
        System.out.println(++r);
        System.out.println(--u);
      //Assigment Operators 
        int d1=200;
        int d2=400;
        
        d1 +=500;//d1=d1+500;
        System.out.println("Assignment Addition Operator = "+d1);
        d2 -=100; //d2=d2-100;
        System.out.println("Assignment Substract Operator = "+d2);
        d2 *=2;//d2=d2*2;
        System.out.println("Assignment Multiply Operator = "+d2);
        d1 /=100;//d1=d1/100;
        System.out.println("Assignment Division Operator = "+d1);
        
       // Comparison Operators
        
       int x1 = 200;
       int x2 = 300;
       System.out.println(x1==x2); 
       System.out.println(x1>=x2);
       System.out.println(x1<=x2);
       System.out.println(x1!=x2);
       System.out.println(x1>x2);
       
      /* Logical Operators (AND(&&),OR(||),NOT(!)) -->Here it checks the first condition if it is 'true'
       *  it goes and check Second Condition otherwise it fails at first condition it won't go to the second condition */
       
       int y1 = 300;
       int y2 = 100;
       System.out.println(y1>y2 && y2<y1);
       System.out.println(y2>y1 || y1>y2);
       System.out.println(!(y1<y2 && y2>y1));//This Logical NOT(!) operator reverse the results what we got...
       
       /* Bitwise Operators ((AND(&),OR(|),NOT(!)) -->Here it checks the both conditions even first condition got failed */
       
       int f1 = 25 ;
       int f2 = 50;
       
       System.out.println(f1>f2 & f2<f1);
       System.out.println(f1>f2 | f2>f1);
       System.out.println (!(f1>f2 & f2>f1));
       
       /* Flow Control Loops in Java -->If,Else,Switch,For loop */
       
       // IF statement 
       
       if(!(f1==f2)){
    	   
     	   System.out.println("Hey it is not equal ! then it's okay Dude");
       }
       
       // IF-ELSE statement
       
     if(f2>f1) {
     	System.out.println("Given number if greater= "+f2);
      }
      else {
    	System.out.println("Oops!you catch it dude");
      }
     
     // IF-ELSE-IF statement 
   
     if(f1>=(f2/f1)) {
     
      System.out.println("Hey you are comparison Operator u know ? got it must be true");
    }
     else if((f2%f1)==0){
    	 
    	 System.out.println("Hey you came so far buddy with else if condition ladder");
    	 
     }
     else {
    	 
    	 System.out.println("Okay! Reached Destination....Thank you");
     }
     
     /*  Another Example  */
     
     if(f1<=(f2/f1)) {
         
         System.out.println("Hey you are comparison Operator u know ? got it must be true");
       }
        else if((f2%f1)==0){
       	 
       	 System.out.println("Hey you came so far buddy with else if condition ladder");
       	 
        }
        else {
       	 
       	 System.out.println("Okay! Reached Destination....Thank you");
        }
  /*  Another Example 2  */
     
     if(f1<=(f2/f1)) {
         
         System.out.println("Hey you are comparison Operator u know ? got it must be true");
       }
        else if((f2%f1)==1){
       	 
       	 System.out.println("Hey you came so far buddy with else if condition ladder");
       	 
        }
        else {
       	 
       	 System.out.println("Okay! Reached Destination....Thank you");
        }
     
   /* NESTED IF-ELSE Another Example 3 (Here we implemented the inside 'IF' loop we are added if-else loop  ) */
      if(f2>f1) {
    	  
    	     if(f2%f1==0) {
    	    	 System.out.println("Hey you came under the inside of the if-else condition");  	    	 
    	     }
    	     else {
    	    	 System.out.println("Hey you reached it .... ! Yeah got it Buddy");
    	     }
      }
      else {
    	  
    	  System.out.println("Hey, ok then whatsup");
    	  
      }
      
      // Switch Program --> Switch statement to check size

      int numcheck = 25 ;
      
      String Size ;
      
      switch(numcheck) {
         
      case 24 :
      Size ="Not able to fit";
      break;
      
      case 40 :
      Size ="Unable to fit";
      break;
      
      case 25 :
      Size ="Hey buddy you found me -->So this is your switch case";
      break;
     
      default:
      Size ="Hey buddy you won't found -->You lost at somewhere";
      
      }
      
     System.out.println(Size);
     
     /* Loops --> Do While Loops  */
     
     /* Stimulating Coin Tosses */
     
     int headscount= 0 , tosscount = 0 ;
     
     do {
    	 int toss = Math.random()<0.5 ? 0:1 ;
    	 if(toss==0) {
    		 tosscount++;
    	 }
    	 else {
    		 headscount++;
    	 }
     	 System.out.println("your random toss number "+toss);
     }
     
     while (tosscount<4 && headscount<4) ;
     
     System.out.println("Your's Toss count " +tosscount);
     System.out.println("Your's Head Count " +headscount);
     
     
     /* For Loop*/
     
     int sum =0;
     int n = 5;
     
     for(int i=0 ; i<=n; i++) {
    	 
    	 sum=sum+1;
    	 
     	 System.out.println("Hey buddy this is simple for loop....awesome....="+sum);
     	 
     }
     
     /* Nested For Loop*/
    
     for(int i=0;i<=3;i++) {
    	 
       System.out.println("Hey this is your first line that executed in Nested For Loop .. " +i);
    	 
    	 for(int j=0; j<=i;j++) {
    		 
    		 System.out.println("Hey buddy you caught me --> Haha this is your 'Nested For Loop' = -_-........"+j);
    		 
    	 }
     	 
     }
     
     /*<----------For Multi-Dimensional Arrays -----------> */
     
     // Declaration and initialization of a two-dimensional array
     int[][] matrix = {
         {1, 2, 3},
         {4, 5, 6},
         {7, 8, 9}
     };

     // Accessing elements of the array using row and column indexes
     System.out.println("Element at row 1, column 2: " + matrix[1][2]);

     // Modifying an element
     matrix[0][1] = 10;

     // Iterating through the array
     System.out.println("Updated matrix:");
     for (int i = 0; i < matrix.length; i++) {
    	
         for (int j = 0; j < matrix[i].length; j++) {
             System.out.print(matrix[i][j] + " ");
         }
         System.out.println();  // Move to the next row
         
      }  
     
     
     
     
     
     
   }
   
}








