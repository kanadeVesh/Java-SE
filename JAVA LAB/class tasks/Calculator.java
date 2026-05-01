class Calculator{
  int a;
  int b;
  
  public void add(){
     this.a=5;
	 this.b=10;
	 System.out.println("Addition is :"+(this.a+this.b));
  }
  
  public static void main(String[] args){
     Calculator c=new Calculator();
	 c.add();
  }
}