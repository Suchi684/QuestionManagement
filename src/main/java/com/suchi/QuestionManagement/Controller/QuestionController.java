package com.suchi.QuestionManagement.Controller;

import com.suchi.QuestionManagement.Question;
import com.suchi.QuestionManagement.Service.questionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

  @Autowired
  questionService QuestionService;

  @GetMapping("/allquestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
      return QuestionService.getAllQuestions();
  }

  @GetMapping("/category/{category}")
  public List<Question> getQuestionByCategory(@PathVariable String category){
        return QuestionService.getQuestionsByCategort(category);
  }

  @PostMapping("/add")
  public String addQuestion(@RequestBody Question question){
        return QuestionService.addQuestion(question);
  }

  @DeleteMapping("/delete/{id}")
  public String deleteQuestion(@PathVariable int id){
    return QuestionService.deleteQuestion(id);
  }
     
}
