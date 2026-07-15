package com.example.internedu;

public class Internship {
    int id;
    String title, category, tag, price, postedDaysAgo, duration, startDate, description;
    String[] skills, tools, benefits, learningOutcomes, whoCanApply, perks;

    public Internship(int id, String title, String category, String tag, String price,
                      String postedDaysAgo, String duration, String startDate, String description,
                      String[] skills, String[] tools, String[] benefits,
                      String[] learningOutcomes, String[] whoCanApply, String[] perks) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.tag = tag;
        this.price = price;
        this.postedDaysAgo = postedDaysAgo;
        this.duration = duration;
        this.startDate = startDate;
        this.description = description;
        this.skills = skills;
        this.tools = tools;
        this.benefits = benefits;
        this.learningOutcomes = learningOutcomes;
        this.whoCanApply = whoCanApply;
        this.perks = perks;
    }
}