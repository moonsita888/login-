package view;

import controller.UsuarioController;
import model.Usuario;
import javax.swing.*;

public class LoginFrame extends JFrame {
    private JTextField txtId;
    private JPasswordField txtPass;
    private JButton btnLogin, btnRegistrar;

    public LoginFrame() {
        setTitle("Login");
        setSize(350, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblId = new JLabel("Identificación:");
        lblId.setBounds(30, 30, 100, 25);
        txtId = new JTextField();
        txtId.setBounds(140, 30, 160, 25);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setBounds(30, 70, 100, 25);
        txtPass = new JPasswordField();
        txtPass.setBounds(140, 70, 160, 25);

        btnLogin = new JButton("Ingresar");
        btnLogin.setBounds(140, 110, 100, 30);

        btnRegistrar = new JButton("Registrarse");
        btnRegistrar.setBounds(140, 150, 100, 30);

        add(lblId); add(txtId);
        add(lblPass); add(txtPass);
        add(btnLogin); add(btnRegistrar);

        UsuarioController controller = new UsuarioController();

        btnLogin.addActionListener(e -> {
            String id = txtId.getText().trim();
            String pass = new String(txtPass.getPassword());

            if (id.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete los campos");
                return;
            }

            Usuario u = controller.login(id, pass);
            if (u != null) {
                JOptionPane.showMessageDialog(this, "¡Bienvenido " + u.getNombres() + "!");
                // Aquí podrías abrir la vista principal
            } else {
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas o usuario no existe");
                txtPass.setText("");
            }
        });

        btnRegistrar.addActionListener(e -> {
            new RegistroFrame().setVisible(true);
            dispose();
        });
    }
}
