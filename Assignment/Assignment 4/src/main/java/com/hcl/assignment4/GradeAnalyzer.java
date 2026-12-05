package com.hcl.assignment4;

import org.apache.commons.lang3.StringUtils;

public class GradeAnalyzer {
    private static final int PASS_MARK = 50;

    public String normalizeName(String name) {
        return StringUtils.trimToNull(name);
    }

    public boolean isPass(int marks) {
        // A student scoring exactly 50 must also pass.
        return marks >= PASS_MARK;
    }

    public String getResult(String name, int marks) {
        String studentName = normalizeName(name);

        if (studentName == null) {
            throw new IllegalArgumentException("Student name cannot be blank");
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }

        return studentName + ": " + (isPass(marks) ? "Pass" : "Fail");
    }

    public static void main(String[] args) {
        GradeAnalyzer analyzer = new GradeAnalyzer();

        System.out.println(analyzer.getResult("Anu", 75));
        System.out.println(analyzer.getResult("Ravi", 50));
        System.out.println(analyzer.getResult("Meena", 42));
    }
}
