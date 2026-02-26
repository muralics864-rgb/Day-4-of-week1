package week4.dayone;

public interface DatabaseConnection {
	
	void connect();
	void disconnect();
	void executeUpdate();
	
	default void implementDefault() {
		System.out.println("Am Default implement");
	}
	
	static void implementStatic() {
		System.out.println("Am Static implement");
		
	}

}
