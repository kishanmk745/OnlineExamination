package com.exam.model;

import com.exam.exception.InvalidAnswerException;

public abstract class Question {

    private final int questionId;
    private final String correctAnswer;
    private final String studentAnswer;

    // Constructor
    public Question(int questionId,
                    String correctAnswer,
                    String studentAnswer)
            throws InvalidAnswerException {

        validateAnswer(correctAnswer);
        validateAnswer(studentAnswer);

        this.questionId = questionId;
        this.correctAnswer = correctAnswer;
        this.studentAnswer = studentAnswer;
    }

    // Validate answer options
    private void validateAnswer(String answer)
            throws InvalidAnswerException {

        if (!"A".equals(answer) &&
                !"B".equals(answer) &&
                !"C".equals(answer) &&
                !"D".equals(answer)) {

            throw new InvalidAnswerException(
                    "Answer must be A, B, C or D"
            );
        }
    }

    // Getter methods
    public int getQuestionId() {
        return questionId;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getStudentAnswer() {
        return studentAnswer;
    }

    // Check whether the answer is correct
    public boolean isCorrect() {
        return correctAnswer.equals(studentAnswer);
    }

    // Abstract methods
    public abstract int evaluateAnswer();

    public abstract int getMaximumMarks();
}