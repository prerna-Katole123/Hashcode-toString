
public class SetEx {
	public static void main(String[] args) {
		Student s1=new Student("preru",1);
		//System.out.println(s1);
		Student s2=new Student("preru",1);
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s1.toString());
		System.out.println(s1.equals(s2));
	}

}
class Student
{
	private int id;
	private String name;
	private String address;
	public String toString()
	{
		return "name:"+name +"id:"+id;
	}
	public Student (String name,int id)
	{
	
		this.name=name;
		this.id=id;
	}
	
	
	public int getId() {
		return id;
		
			
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	 

	
}
