package ninjas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class ScreenCreate extends JDialog {

    private static final Color COR_FUNDO = new Color(245, 242, 236);
    private static final Color COR_CARD = Color.WHITE;
    private static final Color COR_BORDA = new Color(221, 216, 208);
    private static final Color COR_TEXTO = new Color(34, 34, 34);
    private static final Color COR_TEXTO_SUAVE = new Color(103, 103, 103);
    private static final Color COR_PRIMARIA = new Color(242, 125, 32);
    private static final Color COR_PRIMARIA_HOVER = new Color(251, 145, 58);
    private static final Color COR_SECUNDARIA = new Color(43, 43, 43);
    private static final Color COR_SECUNDARIA_HOVER = new Color(62, 62, 62);
    private static final Color COR_ERRO = new Color(191, 52, 43);
    private static final String[] TIPOS_JUTSU = {"Ninjutsu", "Taijutsu", "Genjutsu"};
    private static final String[] NIVEIS = {"Genin", "Chuunin", "Jounin", "Sannin"};

    private final ScreenHome screenHome;

    private JTextField campoNome;
    private JComboBox<String> comboJutsu;
    private JComboBox<String> comboNivel;
    private JTextField campoIdade;
    private JTextField campoVila;

    public ScreenCreate(ScreenHome parent) {
        super(parent, "Novo ninja", true);
        this.screenHome = parent;
        inicializarTela();
        construirInterface();
        setVisible(true);
    }

    private void inicializarTela() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setSize(520, 670);
        setResizable(false);
        setLocationRelativeTo(screenHome);
        getContentPane().setBackground(COR_FUNDO);
        setLayout(new BorderLayout());
    }

    private void construirInterface() {
        add(criarCabecalho(), BorderLayout.NORTH);
        add(criarFormulario(), BorderLayout.CENTER);
        add(criarRodape(), BorderLayout.SOUTH);
    }

    private JPanel criarCabecalho() {
        JPanel painel = new JPanel();
        painel.setBackground(COR_CARD);
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, COR_PRIMARIA),
            new EmptyBorder(22, 24, 22, 24)
        ));
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        JLabel lblTitulo = new JLabel("Cadastrar ninja");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitulo.setForeground(COR_TEXTO);

        JLabel lblSubtitulo = new JLabel("Adicione um ninja com jutsu, nivel, idade e vila.");
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblSubtitulo.setForeground(COR_TEXTO_SUAVE);
        lblSubtitulo.setBorder(new EmptyBorder(6, 0, 0, 0));

        painel.add(lblTitulo);
        painel.add(lblSubtitulo);
        return painel;
    }

    private JPanel criarFormulario() {
        JPanel painel = new JPanel();
        painel.setBackground(COR_CARD);
        painel.setBorder(new EmptyBorder(24, 24, 24, 24));
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        campoNome = criarCampoTexto();
        comboJutsu = criarCombo(TIPOS_JUTSU);
        comboNivel = criarCombo(NIVEIS);
        campoIdade = criarCampoTexto();
        campoVila = criarCampoTexto();

        painel.add(criarBlocoCampo("Nome", campoNome));
        painel.add(criarEspaco());
        painel.add(criarBlocoCampo("Jutsu", comboJutsu));
        painel.add(criarEspaco());
        painel.add(criarBlocoCampo("Nivel", comboNivel));
        painel.add(criarEspaco());
        painel.add(criarBlocoCampo("Idade", campoIdade));
        painel.add(criarEspaco());
        painel.add(criarBlocoCampo("Vila", campoVila));

        return painel;
    }

    private JPanel criarBlocoCampo(String titulo, java.awt.Component campo) {
        JPanel painel = new JPanel();
        painel.setOpaque(false);
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        JLabel label = new JLabel(titulo);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(COR_TEXTO_SUAVE);
        label.setBorder(new EmptyBorder(0, 0, 6, 0));

        painel.add(label);
        painel.add(campo);
        return painel;
    }

    private java.awt.Component criarEspaco() {
        JPanel espaco = new JPanel();
        espaco.setOpaque(false);
        espaco.setPreferredSize(new Dimension(0, 12));
        espaco.setMaximumSize(new Dimension(Integer.MAX_VALUE, 12));
        return espaco;
    }

    private JPanel criarRodape() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        painel.setBackground(COR_CARD);
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, COR_BORDA),
            new EmptyBorder(14, 24, 14, 24)
        ));

        JButton btnCancelar = criarBotao("Cancelar", COR_SECUNDARIA, COR_SECUNDARIA_HOVER, Color.WHITE);
        JButton btnSalvar = criarBotao("Salvar ninja", COR_PRIMARIA, COR_PRIMARIA_HOVER, Color.WHITE);

        btnCancelar.addActionListener(e -> dispose());
        btnSalvar.addActionListener(e -> salvar());
        getRootPane().setDefaultButton(btnSalvar);

        painel.add(btnCancelar);
        painel.add(btnSalvar);
        return painel;
    }

    private JTextField criarCampoTexto() {
        JTextField campo = new JTextField();
        campo.setPreferredSize(new Dimension(0, 40));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        campo.setBackground(COR_CARD);
        campo.setForeground(COR_TEXTO);
        campo.setCaretColor(COR_TEXTO);
        campo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_BORDA, 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        return campo;
    }

    private JComboBox<String> criarCombo(String[] opcoes) {
        JComboBox<String> combo = new JComboBox<>(opcoes);
        combo.setPreferredSize(new Dimension(0, 40));
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        combo.setBackground(COR_CARD);
        combo.setForeground(COR_TEXTO);
        combo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return combo;
    }

    private JButton criarBotao(String texto, Color corFundo, Color corHover, Color corTexto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? corHover : corFundo);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setForeground(corTexto);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 16, 10, 16));
        return btn;
    }

    private void salvar() {
        resetarCampos();

        String nome = campoNome.getText().trim();
        String jutsu = (String) comboJutsu.getSelectedItem();
        String nivel = (String) comboNivel.getSelectedItem();
        String idadeTexto = campoIdade.getText().trim();
        String vila = campoVila.getText().trim();

        boolean valido = true;
        if (nome.isEmpty()) {
            marcarErro(campoNome);
            valido = false;
        }
        if (idadeTexto.isEmpty()) {
            marcarErro(campoIdade);
            valido = false;
        }
        if (vila.isEmpty()) {
            marcarErro(campoVila);
            valido = false;
        }

        if (!valido) {
            JOptionPane.showMessageDialog(
                this,
                "Preencha os campos obrigatorios antes de salvar.",
                "Cadastro incompleto",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int idade;
        try {
            idade = Integer.parseInt(idadeTexto);
        } catch (NumberFormatException e) {
            marcarErro(campoIdade);
            JOptionPane.showMessageDialog(
                this,
                "Informe uma idade valida para o ninja.",
                "Idade invalida",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        boolean sucesso = new Ninja().criar(nome, jutsu, nivel, idade, vila);
        if (!sucesso) {
            JOptionPane.showMessageDialog(
                this,
                "Nao foi possivel salvar o ninja. Verifique a conexao com o banco.",
                "Erro ao salvar",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        JOptionPane.showMessageDialog(
            this,
            "Ninja \"" + nome + "\" cadastrado com sucesso.",
            "Cadastro concluido",
            JOptionPane.INFORMATION_MESSAGE
        );

        screenHome.carregarNinjas();
        dispose();
    }

    private void marcarErro(JTextField campo) {
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_ERRO, 2),
            new EmptyBorder(9, 11, 9, 11)
        ));
    }

    private void resetarCampos() {
        JTextField[] campos = {campoNome, campoIdade, campoVila};
        for (JTextField campo : campos) {
            campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA, 1),
                new EmptyBorder(10, 12, 10, 12)
            ));
        }
    }
}
