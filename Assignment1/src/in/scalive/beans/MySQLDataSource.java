package in.scalive.beans;

import org.springframework.stereotype.Component;

@Component
public class MySQLDataSource implements DataSource{

	public MySQLDataSource() {
		System.out.println("MySQLDataSource bean created...");
	}
	@Override
	public String[] getEmails() {
		String[]users= {"amit@gmail.com","akhil@gmail.com"};
		return users;
	}

}
