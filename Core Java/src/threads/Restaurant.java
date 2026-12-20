package threads;

class Restaurant {
	boolean foodready=false;
	
	synchronized void waiter() throws InterruptedException {
		System.out.println(Thread.currentThread().getName()+" : Received Customer Order.");
		while(!foodready) {
			System.out.println(Thread.currentThread().getName()+" : Food is Not Ready. Waiting.....");
			wait();
		}
		System.out.println(Thread.currentThread().getName()+" : Received Notification.");
		System.out.println(Thread.currentThread().getName()+" : Serving Food to Customer.");
		System.out.println("Customer : Enjoying the Food.");
		
	}
	
	synchronized void chef() throws InterruptedException{
		
		System.out.println(Thread.currentThread().getName()+" : Started Preparing food.");
		Thread.sleep(2000);
		foodready=true;
		System.out.println(Thread.currentThread().getName()+" : Food Preperation Completed.");
		System.out.println(Thread.currentThread().getName()+" : Notify Waiter.");
		notify();
	}

	
	public static void main(String[] args) {
		Restaurant r=new Restaurant();
		Thread t1=new Thread(()->{
			try {
				r.waiter();
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		});
		Thread t2=new Thread(()->{
			try {
				r.chef();
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		});
		t1.setName("Waiter");
		t2.setName("Chef");
		t1.start();
		t2.start();
	}

}
