package Spotify;

public class Playlist {
   Song song1;
   Song song2;
   Song song3;
   int count;
   
   public void addSong(Song song) {
	   if((song1!=null && song1.songId.equals(song.songId))||
		  (song2!=null && song2.songId.equals(song.songId))||
		  (song3!=null && song3.songId.equals(song.songId))){
		   System.out.println("Duplicate Song id detected");
		   return;
	   }
	   
	   if(song1==null) {
		   song1=song;
		   count++;
	   }else if(song2==null) {
		   song2=song;
		   count++;
	   }else if(song3==null) {
		   song3=song;
		   count++;
	   }else {
		   System.out.println("playList is full Maximum song limit completed");
	   }
   }
   
   public int getDuration() {
	   int total=0;
	   if(song1!=null)total+=song1.duration;
	   if(song2!=null)total+=song2.duration;
	   if(song3!=null)total+=song3.duration;
	   return total;
   }
   public String getDuration(boolean formatted) {
	   int minutes=getDuration()/60;
	   int sec=getDuration()%60;
	   
	   return minutes+" min "+sec+" sec ";
	   
   }
}
