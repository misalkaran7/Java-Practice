
public class Login {
	private String username; //Instance Variables
	private String Password; //Instance Variables
	
	void setLogin(String username, String Password)
	{
		this.username = username;
		this.Password = Password;
	}
	public void getLogin()
	{
		System.out.println("Username = "+username);
		System.out.println("Password = "+Password);

	}

}
