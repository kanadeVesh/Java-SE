class Test01{
 int a;
 int b;
 static String name;

 
 public static void print(){
 Test01 t=new Test01();
   System.out.println(t.a);
      System.out.println(t.b);
	     System.out.println(name);
 }
 
 
 }
 
 class Main{
	 public static void main(String []args){
	 Test01.print();
 }
}