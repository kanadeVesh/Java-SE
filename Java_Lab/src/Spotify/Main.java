package Spotify;

public class Main {
     public static void main(String[] args) {
		Song s0=new Song("s0","Khatta flow",234);
		Song s1=new Song("s1","Juddas",434);
		Song s2=new Song("s2","lukka chuppi",156);
		
	Playlist p=new Playlist();
	p.addSong(s0);
	p.addSong(s1);
	p.addSong(s2);
	
	System.out.println("total duration in sec:"+p.getDuration()+"\nFormatted duration:"+p.getDuration(true));
	}
}
