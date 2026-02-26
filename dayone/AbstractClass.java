package week4.dayone;

public abstract class AbstractClass implements DatabaseConnection {
	
	@Override
	public void connect() {
		System.out.println("I am connect method from Abstract class");
		
	}
	
	abstract void abstractMethod();
	

}
