import java.io.*;

abstract class bank{
	public abstract void name();
	public void code(){
		System.out.println("sh");
	}
}

class details extends bank{
	 public void name(){
		System.out.println("hi");
	}
	public void code(){
		System.out.println("bye");
	}

}

class main{
	public static void main(String []args){
		details obj=new details();
		obj.name();
		obj.code();
		
	}
}
