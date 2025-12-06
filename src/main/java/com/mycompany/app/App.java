package com.mycompany.app;

import com.mycompany.app.app.ApplicationWindow;
import com.mycompany.app.app.ScreenManager;

public class App {
    public static void main(String[] args) throws Exception {
        ScreenManager screenManager = new ScreenManager(new ApplicationWindow());
        screenManager.showImageEditorWindow();
    }
}
