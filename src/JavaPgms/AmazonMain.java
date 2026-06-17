package JavaPgms;
interface Amazon
{
	void order();
}

class AmazonNow implements Amazon
{
	public void order()
	{
		System.out.println("10 mins delivery");
	}
}

class AmazonFresh implements Amazon
{
	public void order()
	{
		System.out.println("Amazon grocery delivery");
	}
}

class AmazonPharma implements Amazon
{
	public void order()
	{
		System.out.println("Amazon pharmacy delivery");
	}
}

class OnlineOrder
{
	static void buy(Amazon a)
	{
		a.order();
	}
}

public class AmazonMain {

	public static void main(String[] args) {
		AmazonNow an = new AmazonNow();
		AmazonFresh af = new AmazonFresh();
		AmazonPharma ap = new AmazonPharma();
		OnlineOrder.buy(ap);
		OnlineOrder.buy(af);
		OnlineOrder.buy(an);

	}

}
