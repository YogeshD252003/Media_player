package Media_player;

public class Media {
	String filesize;
	String filename;
	
	
	
	public Media(String filesize, String filename) {
		super();
		this.filesize = filesize;
		this.filename = filename;
	}

     void diplay() {
		System.out.println("FileSize : "+filesize);
		System.out.println("Filename : "+filename);
	}
     
     
     
	
	}



class AudioFile extends Media
{
	int duration;

	@Override
	void diplay() {
		// TODO Auto-generated method stub
		super.diplay();
		System.out.println("File_Duration : "+duration);
	}

	public AudioFile( String filename,String filesize,int duration) {
		super(filesize, filename);
	    this.duration=duration; 
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "AudioFile [File_name :"+filename +", File_size :"+filesize+", Duration :"+duration+"]";
	}
	
	
	
}


class VidioFile extends Media
{
	int resolution;
	int frame_rate;
	@Override
	void diplay() {
		// TODO Auto-generated method stub
		super.diplay();
		System.out.println("Resolution : "+ resolution);
		System.out.println("Frame_rate : "+frame_rate);
	}
	public VidioFile(String filesize, String filename,int resolution,int frame_rate) {
		super(filesize, filename);
		this.resolution=resolution;
		this.frame_rate=frame_rate;
		
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "VidioFile [File_name :"+ filename +", File_size :"+ filesize+", Resolution :"+ resolution+"Frame_rate : "+ frame_rate +"]";
	}
	
	
	
}

class play
{
	void playing(Media ref) {
		ref.diplay();
		
	}
}
	



