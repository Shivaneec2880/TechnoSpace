package com.example.technospacce;

public class Member {
    private String name;
    private String username;
    private String slackUsername;
    private boolean availableToMentor;
    private boolean needMentoring;
    private String interests;
    private String bio;
    private String location;
    private String occupation;
    private String organization;
    private String skills;
    private String profileImageUrl;
    private String email;  // New field for email
    private String role;   // New field for role

    // Getters and setters for all fields

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getSlackUsername() { return slackUsername; }
    public void setSlackUsername(String slackUsername) { this.slackUsername = slackUsername; }

    public boolean getAvailableToMentor() { return availableToMentor; }
    public void setAvailableToMentor(boolean availableToMentor) { this.availableToMentor = availableToMentor; }

    public boolean getNeedMentoring() { return needMentoring; }
    public void setNeedMentoring(boolean needMentoring) { this.needMentoring = needMentoring; }

    public String getInterests() { return interests; }
    public void setInterests(String interests) { this.interests = interests; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }

    public String getOrganization() { return organization; }
    public void setOrganization(String organization) { this.organization = organization; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getProfileImageUrl() { return profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }

    // New getter and setter methods for email and role
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}