package com.medicare;

import com.medicare.view.LoginView;

import com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMaterialLighterIJTheme;

public class Main {

    public static void main(String[] args) {
        // Establecer la apariencia del Swing (opcional)
        try {
            // Establecer look and feel del sistema (opcional)
            FlatMaterialLighterIJTheme.setup();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Iniciar la vista de login
        LoginView loginView = new LoginView();
        loginView.setVisible(true);
    }
}
