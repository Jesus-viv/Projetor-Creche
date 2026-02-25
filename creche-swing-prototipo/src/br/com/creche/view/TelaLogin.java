package br.com.creche.view;

import br.com.creche.dao.AcessoDAO;
import br.com.creche.dao.AcessoDAO.ResultadoLogin;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;

public class TelaLogin extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtSenha;

    public TelaLogin() {
        setTitle("Login - Sistema Creche");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Acesso ao Sistema", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setBounds(50, 10, 300, 30);
        add(lblTitulo);

        JLabel lblUsuario = new JLabel("Usuário:");
        lblUsuario.setBounds(50, 70, 80, 25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(130, 70, 200, 25);
        add(txtUsuario);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(50, 110, 80, 25);
        add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(130, 110, 200, 25);
        add(txtSenha);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(130, 150, 100, 30);
        add(btnEntrar);

        JButton btnSair = new JButton("Sair");
        btnSair.setBounds(240, 150, 90, 30);
        add(btnSair);

        btnEntrar.addActionListener(e -> autenticar());
        btnSair.addActionListener(e -> System.exit(0));
    }

    private void autenticar() {
        String usuario = txtUsuario.getText().trim();
        String senha = new String(txtSenha.getPassword());

        if (usuario.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Preencha usuário e senha.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        AcessoDAO dao = new AcessoDAO();
        ResultadoLogin resultado = dao.autenticar(usuario, senha);

        if (resultado != null) {
            JOptionPane.showMessageDialog(this,
                    "Bem-vindo(a), " + resultado.getNomeUsuario()
                            + " (" + resultado.getTipoUsuario() + ")",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);

            TelaMenuPrincipal menu = new TelaMenuPrincipal(resultado);
            menu.setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Usuário ou senha inválidos.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}