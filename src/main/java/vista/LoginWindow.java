package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class LoginWindow extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JCheckBox chkMostrarPassword;

    public LoginWindow() {
        initComponents();
    }

    // ===== BOTÓN PERSONALIZADO =====
    class RoundedButton extends JButton {
        private Color backgroundColor;
        private Color hoverColor;
        private boolean hover;

        public RoundedButton(String text, Color bg, Color hoverColor) {
            super(text);
            this.backgroundColor = bg;
            this.hoverColor = hoverColor;
            this.hover = false;

            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, 16));
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(hover ? hoverColor : backgroundColor);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 25, 25));
            super.paintComponent(g);
            g2.dispose();
        }
    }

    // ===== CAMPO DE TEXTO PERSONALIZADO =====
    class RoundedTextField extends JTextField {
        public RoundedTextField(int columns) {
            super(columns);
            setOpaque(false);
            setFont(new Font("Segoe UI", Font.PLAIN, 14));
            setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 15, 15));
            super.paintComponent(g);
            g2.dispose();
        }

        @Override
        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(200, 200, 200));
            g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 15, 15));
            g2.dispose();
        }
    }

    // ===== CAMPO DE PASSWORD PERSONALIZADO =====
    class RoundedPasswordField extends JPasswordField {
        public RoundedPasswordField(int columns) {
            super(columns);
            setOpaque(false);
            setFont(new Font("Segoe UI", Font.PLAIN, 14));
            setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 15, 15));
            super.paintComponent(g);
            g2.dispose();
        }

        @Override
        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(200, 200, 200));
            g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 15, 15));
            g2.dispose();
        }
    }

    private void initComponents() {
        setTitle("Iniciar Sesión - Sistema de Transporte");
        setSize(450, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // ===== PANEL PRINCIPAL CON DEGRADADO AZUL =====
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Degradado azul
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(37, 99, 235),
                    0, getHeight(), new Color(29, 78, 216)
                );
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // ===== PANEL DE LOGIN (BLANCO) =====
        JPanel loginPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 250));
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 30, 30));
                
                // Sombra suave
                g2.setColor(new Color(0, 0, 0, 30));
                g2.fill(new RoundRectangle2D.Double(5, 5, getWidth(), getHeight(), 30, 30));
                
                g2.dispose();
            }
        };
        loginPanel.setOpaque(false);
        loginPanel.setPreferredSize(new Dimension(360, 480));
        loginPanel.setLayout(null);

        // ===== ICONO / LOGO =====
        JLabel lblIcono = new JLabel("🚌");
        lblIcono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 70));
        lblIcono.setBounds(0, 30, 360, 80);
        lblIcono.setHorizontalAlignment(SwingConstants.CENTER);
        loginPanel.add(lblIcono);

        // ===== TÍTULO =====
        JLabel lblTitulo = new JLabel("Iniciar Sesión");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(30, 64, 175));
        lblTitulo.setBounds(0, 120, 360, 35);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        loginPanel.add(lblTitulo);

        // ===== SUBTÍTULO =====
        JLabel lblSubtitulo = new JLabel("Sistema de Transporte Público");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(new Color(107, 114, 128));
        lblSubtitulo.setBounds(0, 155, 360, 20);
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        loginPanel.add(lblSubtitulo);

        // ===== CAMPO USUARIO =====
        JLabel lblUsuario = new JLabel("Usuario");
        lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUsuario.setForeground(new Color(55, 65, 81));
        lblUsuario.setBounds(40, 200, 280, 20);
        loginPanel.add(lblUsuario);

        txtUsuario = new RoundedTextField(20);
        txtUsuario.setBounds(40, 225, 280, 45);
        loginPanel.add(txtUsuario);

        // ===== CAMPO PASSWORD =====
        JLabel lblPassword = new JLabel("Contraseña");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPassword.setForeground(new Color(55, 65, 81));
        lblPassword.setBounds(40, 285, 280, 20);
        loginPanel.add(lblPassword);

        txtPassword = new RoundedPasswordField(20);
        txtPassword.setBounds(40, 310, 280, 45);
        loginPanel.add(txtPassword);

        // ===== CHECKBOX MOSTRAR PASSWORD =====
        chkMostrarPassword = new JCheckBox("Mostrar contraseña");
        chkMostrarPassword.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        chkMostrarPassword.setForeground(new Color(107, 114, 128));
        chkMostrarPassword.setBounds(40, 365, 200, 25);
        chkMostrarPassword.setOpaque(false);
        chkMostrarPassword.setFocusPainted(false);
        chkMostrarPassword.addActionListener(e -> {
            if (chkMostrarPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar('•');
            }
        });
        loginPanel.add(chkMostrarPassword);

        // ===== BOTÓN INICIAR SESIÓN =====
        RoundedButton btnLogin = new RoundedButton("Iniciar Sesión", 
            new Color(37, 99, 235), 
            new Color(29, 78, 216));
        btnLogin.setBounds(40, 405, 280, 50);
        btnLogin.addActionListener(e -> iniciarSesion());
        loginPanel.add(btnLogin);

        // Permitir login con Enter
        KeyAdapter enterListener = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    iniciarSesion();
                }
            }
        };
        txtUsuario.addKeyListener(enterListener);
        txtPassword.addKeyListener(enterListener);

        // ===== AGREGAR PANEL DE LOGIN AL PANEL PRINCIPAL =====
        gbc.gridx = 0;
        gbc.gridy = 0;
        mainPanel.add(loginPanel, gbc);

        add(mainPanel);
    }

    private void iniciarSesion() {
        String usuario = txtUsuario.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (usuario.isEmpty() || password.isEmpty()) {
            mostrarError("Por favor, completa todos los campos");
            return;
        }

        // Validación con credenciales actualizadas
        if (usuario.equals("anthony.pulupa@espoch.edu.ec") && password.equals("admin2200719439")) {
            JOptionPane.showMessageDialog(this,
                "¡Bienvenido al sistema!",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Abrir ventana principal
            this.dispose();
            SwingUtilities.invokeLater(() -> {
                new MainWindow().setVisible(true);
            });
        } else {
            mostrarError("Usuario o contraseña incorrectos");
            txtPassword.setText("");
            txtPassword.requestFocus();
        }
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this,
            mensaje,
            "Error de autenticación",
            JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        // Establecer look and feel del sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new LoginWindow().setVisible(true);
        });
    }
}