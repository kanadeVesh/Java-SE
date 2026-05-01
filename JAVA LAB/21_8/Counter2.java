/*
Counter in a Function Call
A function incrementCounter() has a local variable count initialized to 0,
and each time the function is called, it increments count and prints it.
What output will be produced if the function is called 3 times in a row?
How would the behavior change if count were declared as a static variable instead of a local variable?

*/
class Counter2{
	static int count;
   public static void incrementCounter(){
	   count++;
	   System.out.println("count: "+count);
   }
   
   public static void main(String []args){
	   incrementCounter();
	   incrementCounter();
	   incrementCounter();
   }
}