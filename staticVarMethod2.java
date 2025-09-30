package tptyAITS;

class Emp{
			int id;
			String name;
			int salary;
			String ceo;
			Emp(int id,String name,int salary,String ceo)
			{
				this.id=id;
				this.name=name;
				this.salary=salary;
				this.ceo=ceo;
			}
			void show()
			{
				System.out.println("ID:"+id+","+"Name:"+name+","+"Salary:"+salary+"&"+"CEO::"+ceo);
			}
}
	public class staticVarMethod2 {
	public static void main(String[] args) {
		Emp Pravalika = new Emp(1,"Pravalika",30000,"Vasu");
		Emp Charan = new Emp(2,"Charan",50000,"Teja");
		Emp Dilli = new Emp(3,"Dilli",40000,"Prasad");
		Pravalika.show();
		Charan.show();
		Dilli.show();
	}
}
