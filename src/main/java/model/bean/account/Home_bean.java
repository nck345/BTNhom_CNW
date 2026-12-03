package model.bean.account;
public class Home_bean
{
	private int id;
	private String title;
	private String sum;
	private String addr;
	private String img;
	private String cat;
	private String kind;
	public Home_bean()
	{
	}
	public Home_bean(int id,String title,String sum,String addr,String img,String cat,String kind)
	{
		this.id=id;
		this.title=title;
		this.sum=sum;
		this.addr=addr;
		this.img=img;
		this.cat=cat;
		this.kind=kind;
	}
	public int getId()
	{
		return id;
	}
	public void setId(int id)
	{
		this.id=id;
	}
	public String getTitle()
	{
		return title;
	}
	public void setTitle(String title)
	{
		this.title=title;
	}
	public String getSum()
	{
		return sum;
	}
	public void setSum(String sum)
	{
		this.sum=sum;
	}
	public String getAddr()
	{
		return addr;
	}
	public void setAddr(String addr)
	{
		this.addr=addr;
	}
	public String getImg()
	{
		return img;
	}
	public void setImg(String img)
	{
		this.img=img;
	}
	public String getCat()
	{
		return cat;
	}
	public void setCat(String cat)
	{
		this.cat=cat;
	}
	public String getKind()
	{
		return kind;
	}
	public void setKind(String kind)
	{
		this.kind=kind;
	}
}