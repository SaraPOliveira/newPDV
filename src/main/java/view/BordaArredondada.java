package view;

import javax.swing.border.AbstractBorder;
import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.RoundRectangle2D;

public class BordaArredondada extends AbstractBorder {

    private final int raio;

    public BordaArredondada(int raio) {
        this.raio = raio;
    }

    @Override
    public void paintBorder(
            Component c,
            Graphics g,
            int x,
            int y,
            int width,
            int height) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Criar o formato arredondado
        RoundRectangle2D formato = new RoundRectangle2D.Double(
                x, y, width - 1, height - 1, raio, raio
        );

        // Identificar os cantos que ficam fora da borda
        Area cantos = new Area(
                new Rectangle(x, y, width, height)
        );

        cantos.subtract(new Area(formato));

        // Preencher os cantos com a cor do painel pai
        if (c.getParent() != null) {
            g2.setColor(c.getParent().getBackground());
            g2.fill(cantos);
        }

        // Desenhar o contorno arredondado
        g2.setColor(new Color(225, 232, 240));
        g2.draw(formato);

        g2.dispose();
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(10, 10, 10, 10);
    }
}