package login;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.eclipse.jdt.internal.compiler.apt.util.Options;


public class Result {
	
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
