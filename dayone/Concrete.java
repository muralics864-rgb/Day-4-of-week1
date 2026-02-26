package week4.dayone;

public class Concrete implements DatabaseConnection {

	@Override
	public void connect() {

		System.out.println("Am Concrete class - Connect method");

	}

	@Override
	public void disconnect() {

		System.out.println("Am Concrete class - disconnect method");

	}

	@Override
	public void executeUpdate() {

		System.out.println("Am Concrete class - executeUpdate method");
	}

	public static void main(String[] args) {
		
		Concrete objConcreteClass = new Concrete();
		objConcreteClass.implementDefault();
		DatabaseConnection.implementStatic();
		objConcreteClass.connect();
		
		
	}
}
