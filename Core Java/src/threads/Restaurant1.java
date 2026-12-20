package threads;

public class Restaurant1 {
	
	boolean isready=false;
	synchronized void waiter1()throws InterruptedException {
		System.out.println(Thread.currentThread().getName()+" : Waiting for Food.");
		while(!isready) {
			wait();
			}
		System.out.println(Thread.currentThread().getName()+" : Woke up.Collecting Food.");
		System.out.println(Thread.currentThread().getName()+" : Serving Food to Customer-1.");
	}
	synchronized void waiter2()throws InterruptedException {
		System.out.println(Thread.currentThread().getName()+" : Waiting for Food.");
		while(!isready) {
			wait();
			}
		System.out.println(Thread.currentThread().getName()+" : Woke up.Collecting Food.");
		System.out.println(Thread.currentThread().getName()+" : Serving Food to Customer-2.");
	}
	synchronized void waiter3()throws InterruptedException {
		System.out.println(Thread.currentThread().getName()+" : Waiting for Food.");
		while(!isready) {
			wait();
			}
		System.out.println(Thread.currentThread().getName()+" : Woke up.Collecting Food.");
		System.out.println(Thread.currentThread().getName()+" : Serving Food to Customer-3.");
	}
	synchronized void chef()throws InterruptedException {
		System.out.println(Thread.currentThread().getName()+" : Preparing Food.");
		Thread.sleep(3000);
		isready=true;
		System.out.println(Thread.currentThread().getName()+" : Food is Ready.");
		System.out.println(Thread.currentThread().getName()+" : Notify all Waiters.");
		notifyAll();
	}
	
	public static void main(String[] args) {
		
		Restaurant1 r=new Restaurant1();
		Thread t1=new Thread(()->{
			try {
				r.waiter1();
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		});
		Thread t2=new Thread(()->{
			try {
				r.waiter2();
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		});
		Thread t3=new Thread(()->{
			try {
				r.waiter3();
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		});
		Thread t4=new Thread(()->{
			try {
				r.chef();
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		});
		t1.setName("Waiter-1");
		t2.setName("Waiter-2");
		t3.setName("Waiter-3");
		t4.setName("Chef");
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		
	}

}
