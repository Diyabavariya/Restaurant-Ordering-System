import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

class InvalidQuantityFound extends Exception {
	int no;

	InvalidQuantityFound(int no) {
		this.no = no;
	}

	public String toString() {

		return "Error: InvalidQuantityFound: " + no + " Enter Quantity must be atleast one";
	}

}

interface Desert
{
	
	 void desert();
	
}
interface Starter
{
	public void starter();
}

interface MainCourse
{
	public void maincourse();
}

class Myhotel implements Desert,Starter,MainCourse {

	Scanner scan = new Scanner(System.in);

	HashMap<String, Integer> list = new HashMap<>();
	HashMap<String, Integer> myorder = new HashMap<>();

	Myhotel() {

		int mno=0;
		list.put("Mexican Panner", 200);
		list.put("Italian Gauge", 140);
		list.put("burn to hell", 140);
		list.put("Manchaoo soup", 100);
		list.put("tomato soup", 100);

		list.put("panner tikka", 200);
		list.put("panner butter masala", 140);
		list.put("panner burji", 200);
		list.put("panner tava", 100);
		list.put("panner tufani", 180);
		list.put("chapati Roti", 15);
		list.put("tandori Roti", 20);
		list.put("rumali Roti", 30);

		list.put("Browniee", 200);
		list.put("vanilla", 140);
		list.put("choco vanilla", 150);
		list.put("nitrogen cokkie", 100);

		while (mno != 5) {

			System.out.println("1. Starter ");
			System.out.println("2. Main Course");
			System.out.println("3. Desert");
			System.out.println("4. Check Order");
			
			System.out.println("5. Exit ");

			System.out.println("What do you like to Eat :");
			mno = scan.nextInt();

			switch (mno) {

			case 1:
				starter();
				break;
			case 2:
				maincourse();
				break;
			case 3:
				desert();
				break;
			case 4:
				mno=showOrder();
				break;

			case 5:
				mno=5;
				break;
			
			default:
				System.out.println("Select the No corrosponding to the  menu");
			}

		}

		System.out.println("\nWe hope your Service is comfortable for You..");

	}
	
	public void starter() {
		
		
		int quantity,ino;
		System.out.println("\n  *Starter Section*");
		System.out.println("1.Mexican Panner  200/-");
		System.out.println("2.Italian Gauge   140/-");
		System.out.println("3.burn to hell    140/-");
		System.out.println("4.Manchaoo soup   100/-");
		System.out.println("5.tomato soup     100/-");
		System.out.println("6.Exit from this section");

		System.out.println("Select item no:");
		ino = scan.nextInt();

		switch (ino) {

		case 1:
			quantity=askQuantity();
			myorder.put("Mexican Panner", quantity);
			starter();
			break;

		case 2:
			quantity=askQuantity();
			myorder.put("Italian Gauge", quantity);
			starter();
			break;

		case 3:
			quantity=askQuantity();
			myorder.put("burn to hell", quantity);
			starter();
			break;

		case 4:
			quantity=askQuantity();
			myorder.put("Manchaoo soup", quantity);
			starter();
			break;

		case 5:
			quantity=askQuantity();
			myorder.put("tomato soup", quantity);
			starter();
			break;
			
		case 6: break;
			
		default: System.out.println("Enter valid item no");
	
		}
		
	}

	

	
	public void maincourse() {

		int ino;
		int quantity;
		System.out.println("\n  *Main Course*");
		System.out.println("1.panner tikka          200/-");
		System.out.println("2.panner butter masala  140/-");
		System.out.println("3.panner burji    	200/-");
		System.out.println("4.panner tava		100/-");
		System.out.println("5.panner tufani		180/-");
		System.out.println("6.chapati Roti		15/-");
		System.out.println("7.tandori Roti		20/-");
		System.out.println("8.rumali Roti		30/-");
		System.out.println("9.Back to the Main Menu");
		
		System.out.println("Select item no:- ");
		ino = scan.nextInt();
		
		switch (ino) {

		case 1:
			quantity=askQuantity();
			myorder.put("panner tikka", quantity);
			maincourse();
			break;

		case 2:
			quantity=askQuantity();
			myorder.put("panner butter masala", quantity);
			maincourse();
			break;

		case 3:
			quantity=askQuantity();
			myorder.put("panner burji", quantity);
			maincourse();
			break;

		case 4:
			quantity=askQuantity();
			myorder.put("panner tava", quantity);
			maincourse();
			break;

		case 5:
			quantity=askQuantity();
			myorder.put("panner tufani", quantity);
			maincourse();
			break;

		
		case 6:
			quantity=askQuantity();
			myorder.put("chapati Roti", quantity);
			maincourse();
			break;

		case 7:
			quantity=askQuantity();
			myorder.put("tandori Roti", quantity);
			maincourse();
			break;
			
		case 8:
			quantity=askQuantity();
			myorder.put("rumali Roti", quantity);
			maincourse();
			break;
		
		case 9:
			break;
		
		default:
			System.out.println("Select valid item ");
			maincourse();
		}


	}



	public void desert() {

		int ino, quantity;
		System.out.println("\n  *Desert*");
		System.out.println("1.Browniee        200/-");
		System.out.println("2.vanilla         140/-");
		System.out.println("3.choco vanilla	  150/-");
		System.out.println("4.nitrogen cokkie 100/-");
		System.out.println("5.Back to the main Menu");

		System.out.println("Select item no:- ");
		ino = scan.nextInt();

		switch (ino) {

		case 1:
			quantity=askQuantity();
			myorder.put("Browniee", quantity);
			desert();
			break;

		case 2:
			quantity=askQuantity();
			myorder.put("vanilla", quantity);
			desert();
			break;

		case 3:
			quantity=askQuantity();
			myorder.put("choco vanilla", quantity);
			desert();
			break;

		case 4:
			quantity=askQuantity();
			myorder.put("nitrogen cokkie", quantity);
			desert();
			break;
		case 5: break;
			
		default:
			System.out.println("Select valid item ");
			desert();
		}

	
	}

	

	int askQuantity()
	{
		int quantity=0;
		
		while(quantity<=0)
		{	
			try
			{
				System.out.println("Enter the quanity:");
				quantity= scan.nextInt();
		
				if(quantity <= 0)
				{
					throw new InvalidQuantityFound(quantity);
				}
			
				else
				{
					break;
				}
			}
		
			catch(InvalidQuantityFound nq)
			{
				System.out.println(nq);
			
			}
		}
		
		return quantity;

	}
	
	int showOrder()
	{
		int c=0;
		float tb=0;
		Iterator<Map.Entry<String,Integer>> iterator=myorder.entrySet().iterator();
		if(!iterator.hasNext())
		{
			System.out.println("Your cart is empty, First Order Item");
			
			return 0;
		}
		
			
		System.out.println("Sr.no  Item Name  	  Quantity 	  price	  Total ");
		for(Map.Entry<String,Integer> order: myorder.entrySet())
		{
			System.out.println(++c+")	"+order.getKey()+"	   "+order.getValue()+"		  "+list.get(order.getKey()) +"	   "+(order.getValue()*list.get(order.getKey())));
			tb+=order.getValue()*list.get(order.getKey());
			
		}
			System.out.println("\nTOTAL BILL: "+tb);
			System.out.println("Press 'Y' to proceed for billing ");
			char ans=scan.next().charAt(0);
		
			if(ans=='Y') c=5;
			
			else c=0;
			
			
		
		
		
		return c;
		
	}
}



public class Innovative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Myhotel v = new Myhotel();

	}

}
