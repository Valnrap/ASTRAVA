package com.mycompany.astrava;

import java.io.Serializable;

public class HealthProgram implements Serializable {
    private static final long serialVersionUID = 1L;
    private String programName;
    private int durationWeeks;

    public HealthProgram(String programName, int durationWeeks) {
        this.programName = programName;
        this.durationWeeks = durationWeeks;
    }

    public String getProgramName() {
        return programName;
    }

    public int getDurationWeeks() {
        return durationWeeks;
    }
}
