package prop;

public class res {
  public static String show(int m)
  {
	  if(m<0||m>100)
	  {
		  return "Invalid";
	  }
	  else if(m<=100&&m>35)
	  {
		  return "Pass";
	  }
	  else
	  {
		  return "Fail";
	  }
  }
  public static void main(String[] args)
  {
	  System.out.println(show(60));
  }
}
