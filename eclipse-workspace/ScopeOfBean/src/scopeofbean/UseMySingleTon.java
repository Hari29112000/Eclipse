package scopeofbean;



public class UseMySingleTon{
	public static void main(String[] args) {
		
		MySingleTon ms=MySingleTon.getInstance();
		System.out.println(ms.hashCode());
		MySingleTon ms1=MySingleTon.getInstance();
		System.out.println(ms1.hashCode());	
		
	}
}

 class MySingleTon {

	private MySingleTon() {
	}
	
	private static MySingleTon single;
	
	public static MySingleTon getInstance() {
		if(single==null) {
			single=new MySingleTon();
		}
		return single;
	}
	
}


