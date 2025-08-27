package advancedquizgame;

import java.util.ArrayList;

public class Quiz {
    private ArrayList<Question> questions;
    private int score;

    public Quiz() {
        questions = new ArrayList<>();
        score = 0;
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public Question getQuestion(int index) {
        return questions.get(index);
    }

    public int getNumberOfQuestions() {
        return questions.size();
    }

    public void increaseScore() {
        score++;
    }

    public int getScore() {
        return score;
    }
}



