class MainClass8 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
	}
}

interface DocumentWorkFlow
{
	void writeContent();
	void approveDocument();
}

abstract DraftDocument implements DocumentWorkFlow
{
	public void writeContent(){
		System.out.println("Write your content");
	}
}

class ApproveDocument extends DraftDocument
{
	public void approveDocument(){
		System.out.println();
	}
}