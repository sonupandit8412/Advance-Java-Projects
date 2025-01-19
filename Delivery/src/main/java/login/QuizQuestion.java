package login;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;


public class QuizQuestion {
        int  questionNumber;
        String question;
        String questionOpctions[];
        int correctOpctionIndex;
        
        public String getQuestion() {
        	return question;
        }
        
        public int getQuestionNumber() {
        	return getQuestionNumber();
        }
        
        public void setQuestionNumber(int i) {
        	questionNumber=i;
        }
        
        public int setCorrectOpctionIndex() {
        	return correctOpctionIndex;
        }
   
        public String[] getQuestionsOpctions() {
        	return questionOpctions;
        }
        
        public void setQuestion(String s) {
        	question=s;
        }
        
        public void setQuestionOpctionIndex(int i) {
        	correctOpctionIndex=i;
        }
        
        public void setQuestionOpctions(String[]s) {
        	questionOpctions=s;
        }

		public Object getCorrectOptionIndex() {
			// TODO Auto-generated method stub
			return null;
		}
	}


