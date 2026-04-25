package Media_player;

import java.util.*;
public class Main {
	public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	System.out.println("----Media Player----");
	play p=new play();
	int choice;
	ArrayList<Media> arr=new ArrayList<>();
	while(true) {
		System.out.println();
		System.out.println("01: AudioFile");
		System.out.println("02: VidioFile");
		System.out.println("03:Show the detailes");
		System.out.println();
		System.out.print("Enter the choice : ");
		choice=sc.nextInt();
		
		switch(choice) {
		
		case 1:System.out.println();
			   sc.nextLine();
			   System.out.println("Enter the file name: ");
		       String name=sc.nextLine();
		       System.out.println("Enter the size : ");
		       String size=sc.nextLine();
		       System.out.println("Enter the duration : ");
		       int duration=sc.nextInt();
		       Media a=new AudioFile(name,size,duration);
		       arr.add(new AudioFile(name,size,duration));
		       break;
		       
		case 2:System.out.println();
		sc.nextLine();
			System.out.println("Enter the file name: ");
		     String name2=sc.nextLine();
	         System.out.println("Enter the size : ");
	         String size2=sc.nextLine();
	         System.out.println("Enter the resolution :");
	         int resolution=sc.nextInt();
	         System.out.println("Enter the frame rate");
	         int frame=sc.nextInt();
		     Media v= new VidioFile(size2,name2,resolution,frame); 
		     arr.add(new VidioFile(size2,name2,resolution,frame));
		     break;
		     
		case 3:System.out.println();
		       System.out.println("---The stored detailes---");
		       System.out.println();
		       for(Media m:arr) {
		    	   System.out.println(m);
		       }
		       System.out.println();
		}
	}
		
	}

}
