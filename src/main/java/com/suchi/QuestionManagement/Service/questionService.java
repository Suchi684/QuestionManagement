package com.suchi.QuestionManagement.Service;

import com.suchi.QuestionManagement.Question;
import com.suchi.QuestionManagement.Repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class questionService {

    @Autowired
    private QuestionRepository questionrepo;

    public String addQuestion(Question question) {
        questionrepo.save(question);
         return "The Question was successfully saved <3";
    }

    public String deleteQuestion(int id){
        questionrepo.deleteById(id);
        return "The Question was successfully deleted...";
    }

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionrepo.findAll(), HttpStatus.OK);
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public List<Question> getQuestionsByCategort(String category) {
        return questionrepo.findByCategory(category);
    }
}
