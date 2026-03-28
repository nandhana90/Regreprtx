package com.cts.regreportx.dto;

public class DataQualityResolveRequest {
    private String correctedValue;
    private String justification;

    public String getCorrectedValue() {
        return this.correctedValue;
    }

    public String getJustification() {
        return this.justification;
    }

    public void setCorrectedValue(final String correctedValue) {
        this.correctedValue = correctedValue;
    }

    public void setJustification(final String justification) {
        this.justification = justification;
    }

    public DataQualityResolveRequest() {
    }
}
