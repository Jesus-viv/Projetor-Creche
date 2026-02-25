package br.com.creche.view;

import br.com.creche.dao.ProfessorDAO;
import br.com.creche.model.Professor;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class TelaProfessorCadastro extends JFrame {

    private JTextField txtNome;
    private JComboBox<String> cbCargo;
    private JTextField txtDataContratacao;
    private JCheckBox chkAtivo;
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    private ProfessorDAO professorDAO;

    public TelaProfessorCadastro() {
        professorDAO = new ProfessorDAO();

        setTitle("Cadastro de Professores");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        java.awt.Panel painelForm = new java.awt.Panel(new GridLayout(4, 2, 5, 5));

        painelForm.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painelForm.add(txtNome);

        painelForm.add(new JLabel("Cargo:"));
        cbCargo = new JComboBox<>(new String[]{"Professor", "Coordenador", "Auxiliar"});
        painelForm.add(cbCargo);

        painelForm.add(new JLabel("Data Contratação (AAAA-MM-DD):"));
        txtDataContratacao = new JTextField();
        painelForm.add(txtDataContratacao);

        painelForm.add(new JLabel("Ativo:"));
        chkAtivo = new JCheckBox();
        chkAtivo.setSelected(true);
        painelForm.add(chkAtivo);

        add(painelForm, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(new Object[]{"ID", "Nome", "Cargo", "Data", "Ativo"}, 0);
        tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);
        add(scroll, BorderLayout.CENTER);

        java.awt.Panel painelBotoes = new java.awt.Panel();
        JButton btnSalvar = new JButton("Salvar");
        JButton btnRecarregar = new JButton("Recarregar");
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnRecarregar);

        add(painelBotoes, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> salvarProfessor());
        btnRecarregar.addActionListener(e -> carregarProfessores());

        carregarProfessores();
    }

    private void salvarProfessor() {
        String nome = txtNome.getText().trim();
        String cargo = (String) cbCargo.getSelectedItem();
        String dataStr = txtDataContratacao.getText().trim();
        boolean ativo = chkAtivo.isSelected();

        if (nome.isEmpty() || dataStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Preencha nome e data de contratação.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        LocalDate data;
        try {
            data = LocalDate.parse(dataStr);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this,
                    "Data inválida. Use o formato AAAA-MM-DD.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Professor p = new Professor();
        p.setNome(nome);
        p.setCargo(cargo);
        p.setDataContratacao(data);
        p.setAtivo(ativo);

        try {
            professorDAO.inserir(p);
            JOptionPane.showMessageDialog(this,
                    "Professor salvo com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
            carregarProfessores();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Erro ao salvar professor: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarProfessores() {
        modeloTabela.setRowCount(0);
        try {
            List<Professor> lista = professorDAO.listarTodos();
            for (Professor p : lista) {
                modeloTabela.addRow(new Object[]{
                        p.getIdProfessor(),
                        p.getNome(),
                        p.getCargo(),
                        p.getDataContratacao(),
                        p.isAtivo() ? "Sim" : "Não"
                });
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Erro ao carregar professores: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        cbCargo.setSelectedIndex(0);
        txtDataContratacao.setText("");
        chkAtivo.setSelected(true);
    }
}