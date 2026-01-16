package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class MainWindow extends JFrame {

    public MainWindow() {
        initComponents();
    }

    // ===== BOTÓN PERSONALIZADO =====
    class RoundedButton extends JButton {

        private Color backgroundColor;
        private Color hoverColor;
        private boolean hover;  // ✔ CORRECTO (antes estaba como Color)

        public RoundedButton(String text, Color bg, Color hoverColor) {
            super(text);
            this.backgroundColor = bg;
            this.hoverColor = hoverColor;
            this.hover = false;

            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, 17));
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Listener para animación hover
            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(hover ? hoverColor : backgroundColor);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 22, 22));

            super.paintComponent(g);
            g2.dispose();
        }
    }

    private void initComponents() {

        setTitle("Sistema de Transporte Público - ESPOCH");
        setSize(650, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245));

        // ===== HEADER =====
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(
                        0, 0, new Color(220, 38, 38),    // rojo claro
                        getWidth(), 0, new Color(160, 20, 20)));  // rojo oscuro
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        header.setPreferredSize(new Dimension(0, 120));
        header.setLayout(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel titulo = new JLabel("🚍 Sistema de Transporte Público");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titulo.setForeground(Color.WHITE);

        header.add(titulo, BorderLayout.WEST);

        // ===== PANEL DE BOTONES =====
        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 18, 18));
        panelBotones.setOpaque(false);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(40, 90, 40, 90));

        RoundedButton btnBuses = new RoundedButton(
                "  Gestión de Buses",
                new Color(37, 99, 235),
                new Color(59, 130, 246)
        );

        RoundedButton btnConductores = new RoundedButton(
                "️  Gestión de Conductores",
                new Color(16, 185, 129),
                new Color(17, 204, 140)
        );

        RoundedButton btnRutas = new RoundedButton(
                "️  Gestión de Rutas",
                new Color(139, 92, 246),
                new Color(167, 139, 250)
        );

        RoundedButton btnAsignaciones = new RoundedButton(
                "  Asignaciones",
                new Color(244, 114, 182),
                new Color(236, 72, 153)
        );

        // Abrir ventanas
        btnBuses.addActionListener(e -> new BusWindow().setVisible(true));
        btnConductores.addActionListener(e -> new ConductorWindow().setVisible(true));
        btnRutas.addActionListener(e -> new RutaWindow().setVisible(true));
        btnAsignaciones.addActionListener(e -> new AsignacionWindow().setVisible(true));

        // Añadir botones al panel
        panelBotones.add(btnBuses);
        panelBotones.add(btnConductores);
        panelBotones.add(btnRutas);
        panelBotones.add(btnAsignaciones);

        // Agregar componentes principales
        add(header, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.CENTER);
    }

    // MAIN PARA PROBAR
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}

