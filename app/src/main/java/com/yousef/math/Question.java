package com.yousef.math;

import java.io.Serializable;

public class Question implements Serializable {
    private String yourAnswer;
    private String RightAnswer;
    private boolean isRight;
    private String text;

    public String getText() {
        return text;
    }

    public String getYourAnswer() {
        return yourAnswer;
    }

    public String getRightAnswer() {
        return RightAnswer;
    }

    public boolean isRight() {
        return isRight;
    }



    public Question() {
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setYourAnswer(String yourAnswer) {
        this.yourAnswer = yourAnswer;
    }

    public void setRightAnswer(String rightAnswer) {
        RightAnswer = rightAnswer;
    }

    public void setRight(boolean right) {
        isRight = right;
    }

    public Question(String text, String yourAnswer, String rightAnswer, boolean isRight) {
        this.text = text;
        this.yourAnswer = yourAnswer;
        RightAnswer = rightAnswer;
        this.isRight = isRight;
    }
}
