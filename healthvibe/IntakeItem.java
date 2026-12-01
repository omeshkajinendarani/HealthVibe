package com.example.healthvibe;

public class IntakeItem {
    private String title;
    private String category;
    private int amountValue;
    private String unitLabel;
    private String timeStamp;

    public IntakeItem(String title, String category, int amountValue, String unitLabel, String timeStamp) {
        this.title = title;
        this.category = category;
        this.amountValue = amountValue;
        this.unitLabel = unitLabel;
        this.timeStamp = timeStamp;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public int getAmountValue() {
        return amountValue;
    }

    public String getUnitLabel() {
        return unitLabel;
    }

    public String getTimeStamp() {
        return timeStamp;
    }
}
