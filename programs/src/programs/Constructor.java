package programs;

public class Constructor {
	static String companyname = "vcube";
	String EmpName;
	double salary;

	Constructor(String b, double d) {
		EmpName = b;
		salary = d;
		{
			System.out.println("no arg consructor calling");
		}

	}

	void display() {

		System.out.println("companyname=" + companyname);
		System.out.println("Empname=" + EmpName);
		System.out.println("salary =" + salary);

	}

	Constructor(String Companyname,String EmpName,double salary){
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("method is started");
		Constructor c = new Constructor("vijay", 10000.0);
		Constructor c2 = new Constructor("dhruva", 10000.0);
		Constructor c3 = new Constructor("King", 20000.0);

		System.out.println("companyname=" + companyname);
		System.out.println("Empname=" + c.EmpName);
		System.out.println("salary =" + c.salary);
		c2.display();
	}
void vijay(){

}
}
