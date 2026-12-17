import java.util.ArrayList;
import java.util.List;

interface INotification{
	String getContain();
	
}

class SimpleNotification implements INotification{

	
	private String s;
	
	public SimpleNotification(String s) {
		super();
		this.s = s;
	}

	@Override
	public String getContain() {
		// TODO Auto-generated method stub
		return s;
	}
	
}

abstract  class NotificationDecorater implements INotification{
protected	INotification notification;

public NotificationDecorater(INotification notification) {
	super();
	this.notification = notification;
}

	
}



class TimeStampDecoreter extends NotificationDecorater{

	public TimeStampDecoreter(INotification notification) {
		super(notification);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getContain() {
		// TODO Auto-generated method stub
        return "[2025-04-13 14:22:00] " + notification.getContain();

	}
	
}
  

class SignatureDecorator extends NotificationDecorater{

	



public SignatureDecorator(INotification notification, String signature) {
		super(notification);
		this.signature = signature;
	}


private	String signature;


	@Override
	public String getContain() {
		// TODO Auto-generated method stub
		return signature+notification.getContain();
	}
	
}



interface Ioberver{
	void update();
}


interface Iobservebel {
	void add(Ioberver observer);
	void remove(Ioberver observer);
     void Notify();
}


class ConcerentObserveble implements Iobservebel{

	private List<Ioberver> observers= new ArrayList<>();
	INotification currentNotification;
			
	
	
	public INotification getCurrentNotification() {
		return currentNotification;
	}

	public void setCurrentNotification(INotification currentNotification) {
		this.currentNotification = currentNotification;
	Notify();
	}

	@Override
	public void add(Ioberver observer) {
		// TODO Auto-generated method stub
		observers.add(observer);
	}

	@Override
	public void remove(Ioberver observer) {
		// TODO Auto-generated method stub
		observers.remove(observer);
	}

	@Override
	public void Notify() {
		// TODO Auto-generated method stub
		for(Ioberver o:observers) {
			o.update();
		}
	}
	
	
	public String GetNotificationContent()
{
return currentNotification.getContain();	
}

}


class Logger implements Ioberver{
	
	private ConcerentObserveble notificationObservable;
	
	

	public Logger(ConcerentObserveble notificationObservable) {
		super();
		this.notificationObservable = notificationObservable;
	}



	@Override
	public void update() {
		// TODO Auto-generated method stub
		System.out.println(notificationObservable.GetNotificationContent());
	}

}

interface InotificationStrategy{
		void SetNotification(String content);
}
	class Emailstrategy implements InotificationStrategy{

		private String emailId;
		
		public Emailstrategy(String emailId) {
			super();
			this.emailId = emailId;
		}

		@Override
		public void SetNotification(String content) {
			// TODO Auto-generated method stub
	        System.out.println("Sending Popup Notification: \n" + content);

		}
class NotificationEngin implements Ioberver{
	
	private  ConcerentObserveble notificationObservabel;
private List<InotificationStrategy> notificationstratergy=new ArrayList<>();



	public NotificationEngin(ConcerentObserveble notificationObservabel) {
	super();
	this.notificationObservabel = notificationObservabel;
}

	  public void addNotificationStrategy(InotificationStrategy ns) {
	        this.notificationstratergy.add(ns);
	    }


	@Override
	public void update() {
		// TODO Auto-generated method stub
	        String notificationContent = notificationObservabel.GetNotificationContent();
	        for (InotificationStrategy strategy : notificationstratergy) {
	            strategy.SetNotification(notificationContent);
	    }	
	}
	
}
		
	}

public class NoticationSystem {
  public static void main(String args) {
	  
	  
  }
	
	
}
