package tptyAITS;


	 class Car {
		double price;
		String name;
		String type;
		String color;
		
		public Car(double price, String name, String type, String color)
		{
			super();
			this.price = price;
			this.name = name;
			this.type = type;
			this.color = color;
		}

	/**
	 * @return the price
	 */
	public double getPrice() {
		return price;
	}
	/**
	 * @param price the price to set
	 */
	public void setPrice(double price) {
		this.price = price;
	}
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @return the type
	 */
	public String getType() {
		return type;
	}
	/**
	 * @param type the type to set
	 */
	public void setType(String type) {
		this.type = type;
	}
	/**
	 * @return the color
	 */
	public String getColor() {
		return color;
	}
	/**
	 * @param color the color to set
	 */
	public void setColor(String color) {
		this.color = color;
	}
	public void OnRoadPrice()
	{
		double ins,rto,ef;
		
		ins=(price*8.5)/100;
		rto=(price*16.5)/100;
		ef=(price*12.5)/100;
		price=price+ins+rto+ef;
	}
	public void festivalDiscount(double percent)
	{
		price = (price*percent)/100;
		
	}
	}
	public class GtrStrEx {

		public static void main(String[] args)
			{
				Car obj1 = new Car(75000.0,"xuv700","diesal","meroon");
				System.out.println("Details of Car :");
				System.out.println("*");
				System.out.println("\tCar Brand Name :"+obj1.getName());
				System.out.println("\tColor :"+obj1.getColor());
				System.out.println("\tCar type :"+obj1.getType());
				System.out.println("\tEx-ShowRoom Price is:"+obj1.getPrice());
				obj1.OnRoadPrice();
				System.out.println("\tOn Road Price is:"+obj1.getPrice());
			}
		}