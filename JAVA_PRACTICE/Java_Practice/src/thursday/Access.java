package thursday;

public class Access {
	private int privateNum=10;
	int defaultNum;
	protected int proetectedNum;   // we use getter method to call the private values.
	public int publicNum;
	int getPrivateNum()
	{
		return this.privateNum;
	}

}
  