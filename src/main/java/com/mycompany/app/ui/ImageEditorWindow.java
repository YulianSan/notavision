package com.mycompany.app.ui;

import javax.swing.JButton;

import com.mycompany.app.app.ScreenManager;

public class ImageEditorWindow extends Screen {
    private ScreenManager screenManager;

    public ImageEditorWindow(ScreenManager screenManager) {
        this.screenManager = screenManager;

        setSize(800, 600);

        JButton btn = new JButton("Select image");

        add(btn);

        btn.addActionListener(e -> {
            System.out.println(e.toString());
        });

        setVisible(true);
    }

    public String getTitle() {
        return "Image Editor";
    }
}
