
package com.school.gui;

import com.school.model.User;
import com.school.service.AuthService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;

public class LoginFrame extends JFrame {

    private final AuthService authService;

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel statusLabel;
    private JCheckBox showPasswordBox;

    private User authenticatedUser;

    // Optional handler for dashboard navigation later
    private final Consumer<User> successHandler;

    private final Color NAVY = new Color(18, 35, 66);
    private final Color TEAL = new Color(16, 160, 153);
    private final Color TEXT = new Color(45, 55, 72);
    private final Color MUTED = new Color(120, 130, 145);

    public LoginFrame() {
        this(null);
    }

    public LoginFrame(Consumer<User> successHandler) {

        this.authService = new AuthService();
        this.successHandler = successHandler;

        setTitle("School Management System - Login");
        setSize(1000, 650);
        setMinimumSize(new Dimension(850, 580));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        buildInterface();
    }

    private void buildInterface() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // LEFT BRANDING PANEL
        GradientPanel leftPanel = new GradientPanel();
        leftPanel.setPreferredSize(new Dimension(430, 650));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(new EmptyBorder(65, 45, 55, 45));

        JLabel logo = new JLabel("SMS");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 27));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel logoSubtitle = new JLabel("SCHOOL MANAGEMENT SYSTEM");
        logoSubtitle.setFont(new Font("Segoe UI", Font.BOLD, 11));
        logoSubtitle.setForeground(new Color(190, 220, 230));
        logoSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel welcome = new JLabel(
                "<html>Manage your<br>school with<br>confidence.</html>"
        );

        welcome.setFont(new Font("Segoe UI", Font.BOLD, 36));
        welcome.setForeground(Color.WHITE);
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "<html>One organized platform for student<br>"
                + "records, attendance, results and fees.</html>"
        );

        description.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        description.setForeground(new Color(215, 228, 240));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel footer = new JLabel(
                "ACADEMIC MANAGEMENT MADE SIMPLE"
        );

        footer.setFont(new Font("Segoe UI", Font.BOLD, 10));
        footer.setForeground(new Color(180, 210, 220));
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftPanel.add(logo);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(logoSubtitle);
        leftPanel.add(Box.createVerticalStrut(75));
        leftPanel.add(welcome);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(description);
        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(footer);

        // RIGHT LOGIN AREA
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(new Color(246, 248, 252));
        rightPanel.setBorder(new EmptyBorder(35, 45, 35, 45));

        RoundedPanel loginCard = new RoundedPanel(
                Color.WHITE, 25
        );

        loginCard.setLayout(
                new BoxLayout(loginCard, BoxLayout.Y_AXIS)
        );

        loginCard.setBorder(
                new EmptyBorder(38, 38, 38, 38)
        );

        loginCard.setPreferredSize(new Dimension(405, 465));

        JLabel loginTitle = new JLabel("Welcome Back");
        loginTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 28)
        );
        loginTitle.setForeground(NAVY);
        loginTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel loginSubtitle = new JLabel(
                "Sign in to access your account"
        );

        loginSubtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );
        loginSubtitle.setForeground(MUTED);
        loginSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel usernameLabel = createLabel("Username / Student ID");

        usernameField = new JTextField();
        styleTextField(usernameField);
        usernameField.setToolTipText(
                "Enter your username or Student ID"
        );

        JLabel passwordLabel = createLabel("Password");

        passwordField = new JPasswordField();
        styleTextField(passwordField);
        passwordField.setEchoChar('*');

        showPasswordBox = new JCheckBox("Show password");
        showPasswordBox.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );
        showPasswordBox.setForeground(MUTED);
        showPasswordBox.setBackground(Color.WHITE);
        showPasswordBox.setFocusPainted(false);
        showPasswordBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        showPasswordBox.addActionListener(e -> {
            if (showPasswordBox.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('*');
            }
        });

        loginButton = new JButton("SIGN IN");

        loginButton.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(TEAL);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(
                new EmptyBorder(14, 15, 14, 15)
        );
        loginButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 48)
        );

        loginButton.addActionListener(e -> handleLogin());

        statusLabel = new JLabel(" ");
        statusLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );
        statusLabel.setForeground(MUTED);
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel studentHint = new JLabel(
                "<html>Students can sign in using their unique Student ID.</html>"
        );

        studentHint.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );
        studentHint.setForeground(MUTED);
        studentHint.setAlignmentX(Component.LEFT_ALIGNMENT);

        loginCard.add(loginTitle);
        loginCard.add(Box.createVerticalStrut(8));
        loginCard.add(loginSubtitle);
        loginCard.add(Box.createVerticalStrut(32));

        loginCard.add(usernameLabel);
        loginCard.add(Box.createVerticalStrut(8));
        loginCard.add(usernameField);
        loginCard.add(Box.createVerticalStrut(20));

        loginCard.add(passwordLabel);
        loginCard.add(Box.createVerticalStrut(8));
        loginCard.add(passwordField);
        loginCard.add(Box.createVerticalStrut(8));

        loginCard.add(showPasswordBox);
        loginCard.add(Box.createVerticalStrut(25));

        loginCard.add(loginButton);
        loginCard.add(Box.createVerticalStrut(12));
        loginCard.add(statusLabel);
        loginCard.add(Box.createVerticalStrut(12));
        loginCard.add(studentHint);

        rightPanel.add(loginCard);

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);

        // Pressing Enter in either field triggers login
        usernameField.addActionListener(e -> handleLogin());
        passwordField.addActionListener(e -> handleLogin());
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    private void styleTextField(JTextField field) {

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        field.setForeground(TEXT);
        field.setBackground(new Color(250, 251, 253));

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 226, 235)
                        ),
                        new EmptyBorder(12, 12, 12, 12)
                )
        );

        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 47)
        );

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void handleLogin() {

        String username = usernameField.getText().trim();

        char[] passwordChars = passwordField.getPassword();

        if (username.isEmpty()) {
            statusLabel.setForeground(Color.RED);
            statusLabel.setText("Please enter your username.");
            Arrays.fill(passwordChars, '\0');
            usernameField.requestFocusInWindow();
            return;
        }

        if (passwordChars.length == 0) {
            statusLabel.setForeground(Color.RED);
            statusLabel.setText("Please enter your password.");
            Arrays.fill(passwordChars, '\0');
            passwordField.requestFocusInWindow();
            return;
        }

        String password = new String(passwordChars);

        // Clear the temporary character array
        Arrays.fill(passwordChars, '\0');

        loginButton.setEnabled(false);
        loginButton.setText("SIGNING IN...");

        statusLabel.setForeground(MUTED);
        statusLabel.setText("Authenticating your account...");

        // Run database authentication outside the Swing UI thread
        SwingWorker<User, Void> worker =
                new SwingWorker<User, Void>() {

            @Override
            protected User doInBackground() {

                return authService.login(username, password);
            }

            @Override
            protected void done() {

                try {

                    User user = get();

                    if (user == null) {

                        statusLabel.setForeground(Color.RED);
                        statusLabel.setText(
                                "Login failed. Check your credentials or database."
                        );

                        passwordField.setText("");
                        passwordField.requestFocusInWindow();

                        loginButton.setEnabled(true);
                        loginButton.setText("SIGN IN");

                        return;
                    }

                    String role = user.getRole();

                    if (role == null ||
                        !(role.equalsIgnoreCase("ADMIN")
                        || role.equalsIgnoreCase("TEACHER")
                        || role.equalsIgnoreCase("STUDENT"))) {

                        statusLabel.setForeground(Color.RED);
                        statusLabel.setText(
                                "Your account has an unsupported role."
                        );

                        passwordField.setText("");
                        loginButton.setEnabled(true);
                        loginButton.setText("SIGN IN");

                        return;
                    }

                    authenticatedUser = user;
                    passwordField.setText("");

                    if (successHandler != null) {

                        dispose();
                        successHandler.accept(user);

                    } else {

                        statusLabel.setForeground(
                                new Color(20, 145, 90)
                        );

                        statusLabel.setText(
                                "Authentication successful! Role: " + role
                        );

                        loginButton.setText("SIGNED IN");
                        loginButton.setEnabled(false);

                        JOptionPane.showMessageDialog(
                                LoginFrame.this,
                                "Login successful!\n"
                                + "Welcome, " + user.getUsername()
                                + "\nRole: " + role,
                                "Login Successful",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    showLoginError(
                            "Login process was interrupted."
                    );

                } catch (ExecutionException e) {

                    showLoginError(
                            "Unable to complete login. Check your database connection."
                    );

                }
            }
        };

        worker.execute();
    }

    private void showLoginError(String message) {

        statusLabel.setForeground(Color.RED);
        statusLabel.setText(message);

        loginButton.setEnabled(true);
        loginButton.setText("SIGN IN");

        passwordField.setText("");
    }

    public User getAuthenticatedUser() {
        return authenticatedUser;
    }

    // Custom gradient background
    private class GradientPanel extends JPanel {

        GradientPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_RENDERING,
                    RenderingHints.VALUE_RENDER_QUALITY
            );

            GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(17, 36, 70),
                    getWidth(), getHeight(),
                    new Color(22, 91, 115)
            );

            g2.setPaint(gradient);

            g2.fillRect(
                    0, 0, getWidth(), getHeight()
            );

            g2.dispose();
        }
    }

    // Custom rounded white card
    private class RoundedPanel extends JPanel {

        private final Color backgroundColor;
        private final int radius;

        RoundedPanel(Color backgroundColor, int radius) {

            this.backgroundColor = backgroundColor;
            this.radius = radius;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(backgroundColor);

            g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(),
                    radius, radius
            );

            g2.dispose();
        }
    }

    // Launch login window
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            LoginFrame frame = new LoginFrame();

            frame.setVisible(true);

        });
    }
}

