package steps;

import org.junit.Assert;

import io.cucumber.java.*;


public class Hooks {

	
	@Before
	public void before() 
	{
		System.out.println("Clean the DB tables");
	}
	
	@After
	public void after() 
	{
		System.out.println("After method is called");
	}
	
	//@BeforeStep
	//@AfterStep
	
	@BeforeAll
	public static void beforeAll() 
	{
		System.out.println("BEfore all called");
	}
	
	@AfterAll
	public static void afterAll() 
	{
		System.out.println("After all called");
	}
	
	
}
