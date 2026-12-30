package com.exam.model;

import com.exam.exception.InvalidAnswerException;

public class AdvancedQuestion extends Question {

    // Constructor
    public AdvancedQuestion(int questionId,
                            String correctAnswer,
                            String studentAnswer)
            throws InvalidAnswerException {

        super(questionId, correctAnswer, studentAnswer);
    }

    // Evaluate advanced question
    @Override
    public int evaluateAnswer() {
        return isCorrect() ? 2 : 0;
    }

    // Maximum marks for advanced question
    @Override
    public int getMaximumMarks() {
        return 2;
    }
}