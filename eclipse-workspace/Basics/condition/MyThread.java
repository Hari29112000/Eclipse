package condition;

import java.util.Iterator;

public class MyThread {
//	public static void main(String[] args) {   //thread
//		MyThread1 mt = new MyThread1();
//		
//		System.out.println("Main Starts ");
//		
//		mt.start();
//		
//		System.out.println("Main ends ");
//
//	}
	
//	public static void main(String[] args) {  //sleep
//		MyThread2 mt2 = new MyThread2();
//
//		System.out.println("Main starts");
//		mt2.start();
//		System.out.println("Main ends");
//	}
	
//	public static void main(String[] args) {    //Runnable
//		
////		System.out.println("Main Starts");
////		
////		MyRunnable mr = new MyRunnable();
////		Thread t1 = new Thread(mr);
////		t1.start();
////		
////		System.out.println("Main ends");
//		
//		Thread t2 = new Thread(()->{
//			for (int i = 1; i <=5; i++) {
//				System.out.println("Thread 1 "+ i);
//				
//			}
//		});
//		
//		Thread t3 = new Thread(()->{
//			for (int i = 1; i <=5; i++) {
//				System.out.println("Thread 2 "+i);
//			}
//		});
//		
//		t2.start();
//		t3.start();
//		
//	}
	
	private static final Object lock = new Object();
	public static void main(String[] args){
		
		Thread t1 = new Thread(()-> {
			synchronized (lock) {
				System.out.println("Thread 1 starts");
				System.out.println("Thread 1 is going to wait till another Thread notify");
				try {
					lock.wait();
				} catch (InterruptedException e) {}
				
				System.out.println("Thread 1 ends");
				
			}
		});
		
		Thread t2 = new Thread(()->{
			synchronized (lock) {
				System.out.println("Thread 2 starts ");
				System.out.println("Thread 2 is going to sleep for 2 seconds");
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {}
				System.out.println("Thread 2 id going to notify Thread 1");
				lock.notify();
				System.out.println("Thread 2 ends");
				
				
			}
		});
		
		t1.start();
		t2.start();
		
	}
	
	

}

// Object class -> wait(), notify(), notifyAll(), hashcode(), equals(), finalize()
//Runnable ->run()

class MyThread1 extends Thread { //start(),sleep(), priority(), join()
	
	public void run() {
		System.out.println("Hello world");
	}
	
}

class MyThread2 extends Thread {
	
	public void run() {
		for (int i = 1; i < 10; i++) {
			System.out.println("Thread 1 "+i);	
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class MyRunnable implements Runnable {

	public void run() {
		System.out.println("Runnable Thread Called");
	}
	
}




