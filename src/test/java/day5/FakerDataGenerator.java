package day5;

import com.github.javafaker.Faker;

public class FakerDataGenerator {

	/*To Generate Fake data
	 * 1. Step1: Add the faker java dependency in pom.xml like
	 * <dependency>
    <groupId>com.github.javafaker</groupId>
    <artifactId>javafaker</artifactId>
    <version>1.0.2</version>
     </dependency>  
	 *  Step 2: Crate the object of Faker class and use it's methods.
	 *  All Faker data is store in to string format.
	 */
	
	
	
	
	
	
	public void testGenenrateFakeData()
	{
		Faker faker=new Faker();
		
		String firstname=faker.name().firstName();
		String fullName= faker.name().fullName();
		String Lastnem=faker.name().lastName();
		
		String password=faker.internet().password();
		String mobilenumber=faker.phoneNumber().cellPhone();
		String email=faker.internet().safeEmailAddress();		
	}
	
	
	
	
	
}
