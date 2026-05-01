package Spotify;

public class Song {
   String songId;
    String title;
   int duration;
   public Song(String songId, String title, int duration) {
	if(duration>0) {
		this.songId = songId;
		this.title = title;
		this.duration = duration;
	}else {
		System.out.println("Durtion must be greater than zero");
		this.duration=0;
		System.exit(duration);
	}
   }
   
   
   
}
