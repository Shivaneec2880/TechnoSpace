package com.example.technospacce;

public class Member {
    private final String mentorName;
    private final String menteeName;
    private final String creationDate;
    private final String endDate;
    private final String notes;

    public Member(String mentorName, String menteeName, String creationDate, String endDate, String notes) {
        this.mentorName = mentorName;
        this.menteeName = menteeName;
        this.creationDate = creationDate;
        this.endDate = endDate;
        this.notes = notes;
    }

    public String getMentorName() { return mentorName; }
    public String getMenteeName() { return menteeName; }
    public String getCreationDate() { return creationDate; }
    public String getEndDate() { return endDate; }
    public String getNotes() { return notes; }
}