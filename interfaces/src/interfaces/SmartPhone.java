 package interfaces;

public  class SmartPhone implements Camera,Musicplayer {
	@Override
public void takephoto() {
		System.out.println("Photo is successfull.........");
	}
	@Override
 public void playmusic()
 {
	 System.out.println("Music is starts Playing...........");
 }
}
class main{
	public static void main(String args[]) {
		SmartPhone s=new SmartPhone();
		s.takephoto();
		s.playmusic();
	}
}
