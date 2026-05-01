class SmartPhoneUser 
{
	public static void main(String[] args) 
	{
		SmartPhone smartphone=new SmartPhone();
		
	}
}

interface Camera
{
	void clickPictures();
}
interface MusicPlayer
{
	void playMusic();
}

class SmartPhone implements Camera,musicPlayer
{
	@Override
		public void clickPictures(){
			System.out.println("Picture clicked");
		}
	@Override
		public void playMusic(){
			System.out.println("Music playing...");
		}
}
