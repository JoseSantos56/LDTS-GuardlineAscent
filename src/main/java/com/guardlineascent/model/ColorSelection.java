package com.guardlineascent.model;

public class ColorSelection {
    private String currentColor;
    private String newColor;
    private boolean showErrorMessage;

    public ColorSelection(String currentColor) {
        this.currentColor = currentColor;
        newColor = "";
        showErrorMessage = false;
    }

    public String getNewColor() {
        return newColor;
    }

    public String getCurrentColor() {
        return currentColor;
    }

    public void setNewColor(String newColor) {
        this.newColor = newColor;
    }

    public boolean isShowErrorMessage() {
        return showErrorMessage;
    }

    public void setShowErrorMessage(boolean bool) {
        showErrorMessage = bool;
    }
}
