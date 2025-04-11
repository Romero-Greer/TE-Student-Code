package com.techelevator;

import com.sun.source.tree.BreakTree;

public class HomeworkAssignment {
    private int earnedMarks;
    private int possibleMarks;
    private String submitterName;

    //private String letterGrade;
    public void setEarnedMarks(int earnedMarks) {
        this.earnedMarks = earnedMarks;
    }
    public int getEarnedMarks() {
        return earnedMarks;
    }
    public int getPossibleMarks() {
        return possibleMarks;
    }
    public String getSubmitterName() {
        return submitterName;
    }
    //public String getLetterGrade() {
     //   return letterGrade;
    //}
    public HomeworkAssignment (int possibleMarks, String submitterName) {
        this.possibleMarks = possibleMarks;
        this.submitterName = submitterName;
    }
    public String getLetterGrade() {
        if (((double)earnedMarks / possibleMarks) * 100 >= 90) {
            return "A";
        } else if (((double)earnedMarks / possibleMarks) * 100 >= 80 && ((double)earnedMarks / possibleMarks) * 100 <= 89) {
            return "B";
        } else if (((double)earnedMarks / possibleMarks) * 100 >= 70 && ((double)earnedMarks / possibleMarks) * 100 <= 79) {
            return "C";
        } else if (((double)earnedMarks / possibleMarks) * 100 >= 60 && ((double)earnedMarks / possibleMarks) * 100 <= 69) {
            return "D";
        } else {
            return "F";
        }
    }

}
