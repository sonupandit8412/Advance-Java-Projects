package login;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.xml.sax.SAXException;


public class Exam  {
	Document dom;
	public int currentQuestion=0;
	
	public Map selections= new LinkedHashMap();
	public ArrayList qiestionList=new ArrayList(10);
    
	public Exam(String test) 
		throws SAXException,ParserConfigurationException,IOException,URISyntaxException{
			//dom=CreateDOM.getDOM(test);
		}
	

public int calculateResult(Exam exam){
	int totalCorrect=0;
	Map<Integer,Integer> userSelectionsMap=exam.selections;		
	List userSelectionsList=new ArrayList(10);
	for (Map.Entry<Integer, Integer> entry :userSelectionsMap.entrySet()) {
		userSelectionsList.add(entry.getValue());
	}
	List questionList=exam.qiestionList;
	List correctAnswersList=new ArrayList(10);
	

	

	System.out.println("You Got "+totalCorrect+" Correct");	
	return totalCorrect;
}
}
