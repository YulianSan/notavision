package com.mycompany.app.app;

import javax.swing.JFrame;

import com.mycompany.app.ui.ImageEditorWindow;

public class ScreenManager {
    private ApplicationWindow frame;

    public ScreenManager(ApplicationWindow frame) {
        this.frame = frame;
        frame.setVisible(true);
    }

    public void show() {
        showImageEditorWindow();
    }

    public void showImageEditorWindow() {
        frame.setScreen(new ImageEditorWindow(this));
    }
}
