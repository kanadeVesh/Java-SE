class  NotificationSystem
{
	public static void main(String[] args) 
	{
		MessageNotification messageNotification=new MessageNotification("Alex_92","You have A message","Sarah23");
		FriendRequestNotification friendRequestNotification=new FriendRequestNotification("mike","You have msg","robin");
		
		System.out.println("MSG Notification");
		messageNotification.displayMessageNotification();
		System.out.println("Friend req Notification");
		friendRequestNotification.displayFriendReqNotification();
	}
}

class Notification
{
	String recipientUserName;
	String message;
	
	Notification(String recipientUserName,String message){
		this.recipientUserName=recipientUserName;
		this.message=message;
	}
	
	public void displayNotification(){
		System.out.println("Recipient:"+recipientUserName+"\nMessage:"+message);
	}
}

class MessageNotification extends Notification
{
	String senderUserName;
	
	MessageNotification(String recipientUserName,String message,String senderUserName){
		super(recipientUserName,message);
		this.senderUserName=senderUserName;
	}
	public void displayMessageNotification(){
		displayNotification();
		System.out.println("Senders Name:"+senderUserName);
	}
}

class FriendRequestNotification extends Notification
{
	String requesterUserName;
	FriendRequestNotification(String recipientUserName,String message,String requesterUserName){
		super(recipientUserName,message);
		this.requesterUserName=requesterUserName;
	}
	public void displayFriendReqNotification(){
		displayNotification();
		System.out.println("requesterUserName:"+requesterUserName);
	}
}
