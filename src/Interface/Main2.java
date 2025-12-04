package Interface;
interface printable
{
	void print();
}
class document implements printable{
	public void print()
	{
		System.out.println("printing document...");
	}
}
public class Main2 {

	public static void main(String[] args) {
		document doc =new document();
		doc.print();

	}

}
