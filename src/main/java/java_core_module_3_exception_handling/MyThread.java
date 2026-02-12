package java_core_module_3_exception_handling;

public class MyThread implements Runnable{
	@Override
	public void run() {

		for(int i=1;i<=5;i++) {
			try {
				Thread.sleep(500);
				System.out.println("My Thread: "+i);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}