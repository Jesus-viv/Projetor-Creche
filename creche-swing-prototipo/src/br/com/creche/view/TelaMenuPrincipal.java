package br.com.creche.view;

import br.com.creche.dao.AcessoDAO;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class TelaMenuPrincipal extends JFrame {

    private AcessoDAO.ResultadoLogin usuarioLogado;

    public TelaMenuPrincipal(AcessoDAO.ResultadoLogin usuarioLogado) {
        this.usuarioLogado = usuarioLogado;

        setTitle("Sistema Creche - Menu Principal");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel lblTopo = new JLabel(
                "Usuário: " + usuarioLogado.getNomeUsuario()
                + " | Perfil: " + usuarioLogado.getTipoUsuario()
                + " | Nível: " + usuarioLogado.getNivelAcesso(),
                SwingConstants.CENTER
        );
        add(lblTopo, BorderLayout.NORTH);

        java.awt.Panel painelBotoes = new java.awt.Panel();
        painelBotoes.setLayout(new GridLayout(2, 2, 10, 10));

        JButton btnProfessores = new JButton("Cadastro de Professores");
        JButton btnAlunos = new JButton("Cadastro de Alunos (protótipo)");
        JButton btnPresenca = new JButton("Registro de Presença (protótipo)");
        JButton btnRelatorios = new JButton("Relatórios (protótipo)");

        painelBotoes.add(btnProfessores);
        painelBotoes.add(btnAlunos);
        painelBotoes.add(btnPresenca);
        painelBotoes.add(btnRelatorios);

        add(painelBotoes, BorderLayout.CENTER);

        btnProfessores.addActionListener(e -> {
            TelaProfessorCadastro tela = new TelaProfessorCadastro();
            tela.setVisible(true);
        });

        btnAlunos.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Tela de cadastro de alunos em prototipação hipotética.",
                "Protótipo",
                JOptionPane.INFORMATION_MESSAGE
        ));

        btnPresenca.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Tela de registro de presença em prototipação hipotética.",
                "Protótipo",
                JOptionPane.INFORMATION_MESSAGE
        ));

        btnRelatorios.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Relatórios em prototipação hipotética (foco na arquitetura).",
                "Protótipo",
                JOptionPane.INFORMATION_MESSAGE
        ));
    }
}