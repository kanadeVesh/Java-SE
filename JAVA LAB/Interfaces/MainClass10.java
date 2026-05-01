class MainClass10 
{
	public static void main(String[] args) 
	{
		Gpay gpay=new Gpay();
		gpay.scanQR();
		gpay.makePayment();
	}
}

interface Payment
{
	void makePayment();
}

interface UpiPayment extends Payment
{
	void scanQR();
}

class Gpay implements UpiPayment
{
	@Override
	public void makePayment(){
		System.out.println("Payment Done successfully");
	}
	@Override
	public void scanQR(){
		System.out.println("QR Scanned. Ready to make Payment");
	}
}
