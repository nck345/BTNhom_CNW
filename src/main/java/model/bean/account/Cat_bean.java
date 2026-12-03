package model.bean.account;
public class Cat_bean
{
	private int id;
	private String name;
	private String type;
	private String des;
	public Cat_bean()
	{
	}
	public Cat_bean(int id,String name,String type,String des)
	{
		this.id=id;
		this.name=name;
		this.type=type;
		this.des=des;
	}
	public int getId()
	{
		return id;
	}
	public void setId(int id)
	{
		this.id=id;
	}
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public String getType()
	{
		return type;
	}
	public void setType(String type)
	{
		this.type=type;
	}
	public String getDes()
	{
		return des;
	}
	public void setDes(String des)
	{
		this.des=des;
	}
}