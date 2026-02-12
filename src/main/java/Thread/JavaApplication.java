package Thread;

public interface JavaApplication {
	public static void execution() {
		Resource resource = new Resource();
		
		MyThread1 myThread1 = new MyThread1(resource);
		Thread thread1 = new Thread(myThread1);
		thread1.start();
		
		MyThread1 myThread2 = new MyThread1(resource);
		Thread thread2 = new Thread(myThread2);
		thread2.start();
	}
}
