package parameteriesandnoargumentconstructor;

public class Sample {
	int rollnumber;
	String name;
	public Sample() {
		this(34, "Akash");
 	}
 	public Sample(int rollnumber, String name) {
		this.rollnumber = rollnumber;
		this.name = name;
	}
}
