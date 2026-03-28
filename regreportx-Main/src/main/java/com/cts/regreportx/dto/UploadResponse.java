package com.cts.regreportx.dto;

public class UploadResponse {
    private String message;
    private String fileName;
    private String datasetType;
    private int recordsInserted;

    public UploadResponse(String message, String fileName, String datasetType, int recordsInserted) {
        this.message = message;
        this.fileName = fileName;
        this.datasetType = datasetType;
        this.recordsInserted = recordsInserted;
    }

    public String getMessage() {
        return this.message;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getDatasetType() {
        return this.datasetType;
    }

    public int getRecordsInserted() {
        return this.recordsInserted;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public void setFileName(final String fileName) {
        this.fileName = fileName;
    }

    public void setDatasetType(final String datasetType) {
        this.datasetType = datasetType;
    }

    public void setRecordsInserted(final int recordsInserted) {
        this.recordsInserted = recordsInserted;
    }

    public UploadResponse() {
    }
}
