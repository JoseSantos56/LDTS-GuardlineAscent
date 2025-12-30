package com.guardlineascent.model;
import static com.guardlineascent.model.Customizable.TYPE;

public class ColorSelection {
    private String currentColor;
    private Customizable changingModel;
    private TYPE type;
    private String newColor;
    private boolean showErrorMessage;

    public ColorSelection(Customizable changingModel, TYPE type) {
        this.changingModel = changingModel;
        this.type = type;
        switch (type) {
            case BACKGROUND:
                currentColor = changingModel.getBackgroundColor();
                break;
            case STRING:
                currentColor = changingModel.getStringColor();
                break;
            case HIGHLIGHT:
                currentColor = changingModel.getHighlightColor();
                break;
        }
        newColor = "";
        showErrorMessage = false;
    }

    public String getNewColor() {
        return newColor;
    }

    public String getCurrentColor() {
        return currentColor;
    }

    public TYPE getType() {
        return type;
    }

    public Customizable getChangingModel() {
        return changingModel;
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