package week4.dayone;

public class Execution extends AbstractClass {
	
	@Override
	public void connect() {
		// TODO Auto-generated method stub
		super.connect();
	}
	
	@Override
    void abstractMethod() {
		System.out.println("I am Execution Class - abstractMethod Method");
    }
	
	@Override
	public void disconnect() {
		System.out.println("I am Execution Class - Disconnect Method");
		
	}

	@Override
	public void executeUpdate() {
		// TODO Auto-generated method stub
		
	}

	public static void main(String[] args) {

		Execution obj1 = new Execution();

		obj1.connect();
		obj1.disconnect();
		obj1.executeUpdate();
		obj1.implementDefault();
		obj1.abstractMethod();
		DatabaseConnection.implementStatic();

	}



}
