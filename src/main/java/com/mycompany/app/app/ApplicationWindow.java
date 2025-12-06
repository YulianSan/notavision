package com.mycompany.app.app;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import com.mycompany.app.ui.Screen;

public class ApplicationWindow extends JFrame {
    private JPanel mainContainer;

    public ApplicationWindow() {
        setSize(800, 600);
        setVisible(true);
        mainContainer = new JPanel(new BorderLayout());
        mainContainer.setSize(800, 600);
        setContentPane(mainContainer);
    }

    public void setScreen(Screen panel) {
        mainContainer.removeAll();
        mainContainer.add(panel, BorderLayout.CENTER);
        mainContainer.revalidate();
        mainContainer.repaint();

        setTitle(panel.getTitle());
    }
}
