package in.scalive.beans;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EmailService {
   
	private DataSource ds;
    public EmailService(@Qualifier("fileDataSource") DataSource ds) {
    	this.ds=ds;
    	System.out.println("EmailService bean created with "+ds.getClass().getName() );
    	
    }
    public void sendMails() {
    	String []users=ds.getEmails();
    	for(String str:users) {
    		System.out.println("Sending mail to ..."+str);
    	}
    }
}
