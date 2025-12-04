package Interface;
interface method{
	void webdesign();
	void webdevelopment();
}
  class Tech1 implements method
{
	public void webdesign()
	{
		System.out.println("Web designing development");
	}

}

 class Tech2 extends Tech1
{
	public void Webdevelopment()
	{
		System.out.println("This is backend");

public class Client1 extends Tech2 {

	public static void main(String[] args) {
		Tech2 t=new Tech2();
		t.webdesign();
        t.Webdevelopment();
	}

}

