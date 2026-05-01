class SocialMediaPlatform 
{
	public static void main(String[] args) 
	{
		Photo photo=new Photo("Sunset Bliss","Emma","1080x720","Vintage");
		Video video=new Video("My vlog","Liam",300,"4k");
		photo.displayPhotoDetails();
		video.displayVideoDetails();
	}
}

class Content
{
	String title;
	String uploadedBy;
	
	Content(String title,String uploadedBy){
		this.title=title;
		this.uploadedBy=uploadedBy;
	}
	
	public void displayDetails(){
		System.out.println("Title:"+title);
		System.out.println("uploadedBy:"+uploadedBy);
	}
}

class Photo extends Content
{
	String resolution;
	String filterUsed;
	
	Photo(String title,String uploadedBy,String resolution,String filterUsed){
		super(title,uploadedBy);
		this.resolution=resolution;
		this.filterUsed=filterUsed;
	}
	public void displayPhotoDetails(){
		displayDetails();
		System.out.println("Resolution:"+resolution+"\nFilter Used:"+filterUsed);
	}
}

class Video extends Content
{
	int duration;
	String quality;
	
	Video(String title,String uploadedBy,int duration,String quality){
		super(title,uploadedBy);
		this.duration=duration;
		this.quality=quality;
	}
	
	public void displayVideoDetails(){
		displayDetails();
		System.out.println("Duration in Sec:"+duration+"\nQuality:"+quality);
	}
}

