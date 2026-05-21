package prop;
import org.testng.Assert;
import org.testng.annotations.Test;

public class restest {
	@Test
   public void testinvalid() 
   {
	   Assert.assertEquals(res.show(-15),"Invalid");
   }
	@Test
   public void testpass() 
   {
	   Assert.assertEquals(res.show(75),"Pass");
   }
	@Test
   public void testfail() 
   {
	   Assert.assertEquals(res.show(25),"Fail");
   }
}
