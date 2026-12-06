
import com.formdev.flatlaf.FlatLightLaf;
import view.PDV;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        // Tema visual FlatLaf
        FlatLightLaf.setup();

        // Arredondamento dos componentes
        UIManager.put("Component.arc", 12);
        UIManager.put("TextComponent.arc", 12);

        // Instanciar a janela principal
        PDV janelaPrincipal = new PDV();

        // Exibir a janela principal
        janelaPrincipal.setVisible(true);
    }
}