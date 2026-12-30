package com.exam.model;

import com.exam.exception.InvalidAnswerException;

public class StandardQuestion extends Question {

    // Constructor
    public StandardQuestion(int questionId,
                            String correctAnswer,
                            String studentAnswer)
            throws InvalidAnswerException {

        super(questionId, correctAnswer, studentAnswer);
    }

    // Evaluate standard question
    @Override
    public int evaluateAnswer() {
        return isCorrect() ? 1 : 0;
    }

    // Maximum marks for standard question
    @Override
    public int getMaximumMarks() {
        return 1;
    }
}