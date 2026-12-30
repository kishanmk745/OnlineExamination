package com.exam.main;

import com.exam.model.Question;
import com.exam.model.StandardQuestion;
import com.exam.model.AdvancedQuestion;
import com.exam.exception.InvalidAnswerException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Question> questions = new ArrayList<>();
        HashSet<Integer> questionIds = new HashSet<>();

        try {

            // Read number of questions
            int n = sc.nextInt();

            // Validate number of questions
            if (n < 1 || n > 50) {
                throw new IllegalArgumentException(
                        "Number of questions must be between 1 and 50"
                );
            }

            // Read question details
            for (int i = 0; i < n; i++) {

                int id = sc.nextInt();
                String type = sc.next();
                String correctAnswer = sc.next();
                String studentAnswer = sc.next();

                // Validate positive question ID
                if (id <= 0) {
                    throw new IllegalArgumentException(
                            "Question ID must be positive"
                    );
                }

                // Validate unique question ID
                if (!questionIds.add(id)) {
                    throw new IllegalArgumentException(
                            "Question IDs must be unique"
                    );
                }

                Question question;

                // Create question object based on type
                switch (type) {

                    case "STANDARD":
                        question = new StandardQuestion(
                                id, correctAnswer, studentAnswer
                        );
                        break;

                    case "ADVANCED":
                        question = new AdvancedQuestion(
                                id, correctAnswer, studentAnswer
                        );
                        break;

                    default:
                        throw new IllegalArgumentException(
                                "Question type must be STANDARD or ADVANCED"
                        );
                }

                // Store question in ArrayList
                questions.add(question);
            }

            // Initialize result variables
            int correctCount = 0;
            int incorrectCount = 0;
            int obtainedMarks = 0;
            int maximumMarks = 0;

            // Create iterator
            Iterator<Question> iterator = questions.iterator();

            // Evaluate all questions
            while (iterator.hasNext()) {

                Question question = iterator.next();

                int marks = question.evaluateAnswer();

                obtainedMarks += marks;
                maximumMarks += question.getMaximumMarks();

                if (question.isCorrect()) {
                    correctCount++;
                } else {
                    incorrectCount++;
                }
            }

            // Display final results
            System.out.println("Correct Answers: " + correctCount);
            System.out.println("Incorrect Answers: " + incorrectCount);
            System.out.println("Obtained Marks: " + obtainedMarks);
            System.out.println("Maximum Marks: " + maximumMarks);

        } catch (InvalidAnswerException e) {

            System.out.println(
                    "InvalidAnswerException: " + e.getMessage()
            );

        } catch (InputMismatchException e) {

            System.out.println(
                    "InputMismatchException: Invalid input format"
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "IllegalArgumentException: " + e.getMessage()
            );

        } catch (NoSuchElementException e) {

            System.out.println(
                    "NoSuchElementException: Incomplete input"
            );

        } finally {

            sc.close();
        }
    }
}