class MainClass9 
{
	public static void main(String[] args) 
	{
		WhatsApp w=new WhatsApp();
		w.signIn();
		w.downloadFile();
	}
}

interface WebApp
{
    void signIn();
}
interface MobileApp
{
	void downloadFile();
}

class WhatsApp implements WebApp,MobileApp
{
	@Override
	public void signIn(){
		System.out.println("Signed In");
	}
	@Override
	public void downloadFile(){
		System.out.println("File Downloaded");
	}
}
