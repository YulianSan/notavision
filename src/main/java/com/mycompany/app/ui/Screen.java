package com.mycompany.app.ui;

import java.awt.GridBagLayout;

import javax.swing.JPanel;

public abstract class Screen extends JPanel implements BaseScreen {
    public Screen() {
        setLayout(new GridBagLayout());
    }
}

interface BaseScreen {
    String getTitle();
}
