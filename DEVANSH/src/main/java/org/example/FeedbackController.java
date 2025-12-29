package org.example;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;


@RequestMapping("/feedbacks")
@CrossOrigin(origins = "*")
public class FeedbackController {

    private List<Feedback> feedbackList = new ArrayList<>();

    // POST /feedbacks
    @PostMapping
    public String addFeedback(@RequestBody Feedback feedback) {
        feedbackList.add(feedback);
        return "Feedback added successfully";
    }

    // GET /feedbacks
    @GetMapping
    public List<Feedback> getAllFeedbacks() {
        return feedbackList;
    }

    // PUT /feedbacks/{id}
    @PutMapping("/{id}")
    public String updateFeedback(@PathVariable int id, @RequestBody Feedback updatedFeedback) {
        for (Feedback f : feedbackList) {
            if (f.getId() == id) {
                f.setUserName(updatedFeedback.getUserName());
                f.setMessage(updatedFeedback.getMessage());
                return "Feedback updated successfully";
            }
        }
        return "Feedback not found";
    }

    // DELETE /feedbacks/{id}
    @DeleteMapping("/{id}")
    public String deleteFeedback(@PathVariable int id) {
        boolean removed = feedbackList.removeIf(f -> f.getId() == id);
        return removed ? "Feedback deleted successfully" : "Feedback not found";
    }
}
