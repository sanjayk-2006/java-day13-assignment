import java.io.*;

class original{
	
	public void sound(){
		System.out.println("cat sound");
	}
}

class rewrite extends original{
	 public void sound(){
		System.out.println("dog sound");
	}
	

}

class main2{
	public static void main(String []args){
		original obj=new rewrite();
		obj.sound();

		
	}
}
