package model.bean.account;
public class Acc_bean
{
	private int id;
	private String username;
	private String password;
	private String fname;
	private String email;
	private String phone;
	private String addr;
	private String role;
	private int status;
	public Acc_bean()
	{
	}
	public Acc_bean(int id,String username,String password,String fname,String email,String phone,String addr,String role,int status)
	{
		this.id=id;
		this.username=username;
		this.password=password;
		this.fname=fname;
		this.email=email;
		this.phone=phone;
		this.addr=addr;
		this.role=role;
		this.status=status;
	}
	public int getId()
	{
		return id;
	}
	public void setId(int id)
	{
		this.id=id;
	}
	public String getUsername()
	{
		return username;
	}
	public void setUsername(String username)
	{
		this.username=username;
	}
	public String getPassword()
	{
		return password;
	}
	public void setPassword(String password)
	{
		this.password=password;
	}
	public String getFname()
	{
		return fname;
	}
	public void setFname(String fname)
	{
		this.fname=fname;
	}
	public String getEmail()
	{
		return email;
	}
	public void setEmail(String email)
	{
		this.email=email;
	}
	public String getPhone()
	{
		return phone;
	}
	public void setPhone(String phone)
	{
		this.phone=phone;
	}
	public String getAddr()
	{
		return addr;
	}
	public void setAddr(String addr)
	{
		this.addr=addr;
	}
	public String getRole()
	{
		return role;
	}
	public void setRole(String role)
	{
		this.role=role;
	}
	public int getStatus()
	{
		return status;
	}
	public void setStatus(int status)
	{
		this.status=status;
	}
}