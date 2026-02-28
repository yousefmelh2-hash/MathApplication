package com.yousef.math;

import java.io.Serializable;

public class UserInput implements Serializable {
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDiffuclty() {
        return diffuclty;
    }

    public void setDiffuclty(String diffuclty) {
        this.diffuclty = diffuclty;
    }

    private String name,subject,diffuclty;

    public UserInput(String name, String subject, String diffuclty) {
        this.name = name;
        this.subject = subject;
        this.diffuclty = diffuclty;
    }
}
