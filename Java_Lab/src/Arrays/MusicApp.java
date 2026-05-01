package Arrays;

public class MusicApp {
	public static void updateRecentPlayed(String song[],String newSong){
        for(int i=1;i<song.length;i++){
            song[i-1]=song[i];
        }
        song[song.length-1]=newSong;
        for(int i=0;i<song.length;i++){
            System.out.print(song[i]+" ");
        }
        
    }
    public static void main(String[] args){
        String song[]={"A","B","C","D","E"};
        String newSong="F";
        updateRecentPlayed(song,newSong);
        
    }
}
