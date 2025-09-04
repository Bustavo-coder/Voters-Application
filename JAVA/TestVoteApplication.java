import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
	
public class TestVoteApplication{
	public static ArrayList<String> list = new  ArrayList<String>();
	@Test
	public void testFunctiongetStringInputWithAde(){
		String value = "ade";
		VoteApplication vote = new VoteApplication();
		System.out.println("Enter ade");
		String result = vote.getStringInput();
		assertEquals(result,value);
			}
	@Test
	public void testFunctiongetNumbersInputWithAde(){
		int value = 123;
		VoteApplication vote = new VoteApplication();
		System.out.println("Enter 123");
		int result = vote.getNumberInput();
		assertEquals(result,value);
			}
	@Test
	public void testFunctionCheckAgeWithAgeLesserThan18(){
		String value =  "Your Are not Elligible To Vote";
		VoteApplication vote = new VoteApplication();
		System.out.println("Enter a lessser age");
		String result = vote.checkage(18);
		assertEquals(result,value);
			}
	@Test
	public void testFunctionCheckAgeWithEligbleAge(){
		String value =  "Your Are Elligible To Vote";
		VoteApplication vote = new VoteApplication();
		System.out.println("Enter a Age above 17");
		String result = vote.checkage(18);
		assertEquals(result,value);
			}
	@Test
	public void testFunctionchecknationality(){
		String value = "Added Succesfuly";
		VoteApplication vote = new VoteApplication();
		String result = vote.validateNationality(list);
		assertEquals(result,value);
			}
	@Test
	public void TestGenerateRandomNumber(){
		VoteApplication vote = new VoteApplication();
		int cardNo = vote.generatRandomNumber();
		System.out.println(cardNo);
		}
	@Test
	public void TestRegisterVoters(){
		VoteApplication vote = new VoteApplication();
		vote. registerVoters();
			}
	
	

	}
//java -jar junit-platform-console-standalone-1.9.2.jar -cp . --select-class CalculatorTest
//javac -cp "junit-platform-console-standalone-1.9.2.jar" Calculator.java CalculatorTest.java
