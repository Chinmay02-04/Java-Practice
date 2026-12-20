package threads;

public class MultiThread extends Thread {
public void run() {
	for(int i=0;i<3;i++) {
		System.out.println(Thread.currentThread().getName());
		try {
			Thread.sleep(2000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		Thread.yield();
	}
}
	
	public static void main(String[] args) throws InterruptedException {
		MultiThread t1=new MultiThread();
		t1.setName("Java");
		MultiThread t2=new MultiThread();
		t2.setName("Python");
		MultiThread t3=new MultiThread();
		t3.setName("Sql");
		t1.start();
		t2.start();
		t1.join();
		t3.start();

	}

}
