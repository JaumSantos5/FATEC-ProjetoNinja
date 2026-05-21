package ninjas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;

public class ScreenHome extends JFrame {

    private static final Color COR_FUNDO = new Color(245, 242, 236);
    private static final Color COR_PAINEL = Color.WHITE;
    private static final Color COR_BORDA = new Color(221, 216, 208);
    private static final Color COR_TEXTO = new Color(34, 34, 34);
    private static final Color COR_TEXTO_SUAVE = new Color(103, 103, 103);
    private static final Color COR_DESTAQUE = new Color(242, 125, 32);
    private static final Color COR_PRIMARIA = new Color(242, 125, 32);
    private static final Color COR_PRIMARIA_HOVER = new Color(251, 145, 58);
    private static final Color COR_ALERTA = new Color(191, 52, 43);
    private static final Color COR_ALERTA_HOVER = new Color(208, 73, 63);
    private static final Color COR_SECUNDARIA = new Color(43, 43, 43);
    private static final Color COR_SECUNDARIA_HOVER = new Color(62, 62, 62);
    private static final Color COR_LINHA_PAR = Color.WHITE;
    private static final Color COR_LINHA_IMPAR = new Color(250, 247, 241);
    private static final Color COR_SELECAO = new Color(255, 230, 204);
    private static final String[] COLUNAS = {"ID", "Nome", "Jutsu", "Nivel", "Idade", "Vila"};

    private final ArrayList<Ninja> ninjas = new ArrayList<>();

    private JTable tabelaNinjas;
    private DefaultTableModel modeloTabela;
    private TableRowSorter<DefaultTableModel> sorter;
    private JTextField campoBusca;
    private JLabel lblResumo;
    private JLabel lblRodape;

    public ScreenHome() {
        inicializarTela();
        construirInterface();
        carregarNinjas();
        setVisible(true);
    }

    private void inicializarTela() {
        setTitle("Cadastro de Ninjas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1020, 620);
        setMinimumSize(new Dimension(860, 540));
        setLocationRelativeTo(null);
        getContentPane().setBackground(COR_FUNDO);
        setLayout(new BorderLayout());
    }

    private void construirInterface() {
        add(criarCabecalho(), BorderLayout.NORTH);
        add(criarPainelTabela(), BorderLayout.CENTER);
        add(criarRodape(), BorderLayout.SOUTH);
    }

    private JPanel criarCabecalho() {
        JPanel painel = new JPanel();
        painel.setBackground(COR_PAINEL);
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, COR_DESTAQUE),
            new EmptyBorder(24, 24, 20, 24)
        ));
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        JLabel lblTitulo = new JLabel("Cadastro de ninjas");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitulo.setForeground(COR_TEXTO);

        JLabel lblSubtitulo = new JLabel("Visualize, cadastre e exclua ninjas em uma tela simples inspirada em Naruto.");
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblSubtitulo.setForeground(COR_TEXTO_SUAVE);
        lblSubtitulo.setBorder(new EmptyBorder(6, 0, 16, 0));

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        acoes.setOpaque(false);

        JButton btnNovo = criarBotao("Novo ninja", COR_PRIMARIA, COR_PRIMARIA_HOVER, Color.WHITE);
        JButton btnAtualizar = criarBotao("Atualizar", COR_SECUNDARIA, COR_SECUNDARIA_HOVER, Color.WHITE);
        btnNovo.addActionListener(e -> abrirCadastro());
        btnAtualizar.addActionListener(e -> carregarNinjas());

        acoes.add(btnAtualizar);
        acoes.add(btnNovo);

        JPanel linhaSuperior = new JPanel(new BorderLayout());
        linhaSuperior.setOpaque(false);
        linhaSuperior.add(acoes, BorderLayout.EAST);

        JLabel lblBusca = new JLabel("Buscar");
        lblBusca.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblBusca.setForeground(COR_DESTAQUE);
        lblBusca.setBorder(new EmptyBorder(0, 0, 6, 0));

        campoBusca = new JTextField();
        campoBusca.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campoBusca.setForeground(COR_TEXTO);
        campoBusca.setCaretColor(COR_TEXTO);
        campoBusca.setBackground(COR_PAINEL);
        campoBusca.setToolTipText("Buscar por nome, jutsu, nivel ou vila");
        campoBusca.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_BORDA, 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        campoBusca.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrarTabela();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarTabela();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrarTabela();
            }
        });

        JPanel painelBusca = new JPanel();
        painelBusca.setOpaque(false);
        painelBusca.setLayout(new BoxLayout(painelBusca, BoxLayout.Y_AXIS));
        painelBusca.setBorder(new EmptyBorder(16, 0, 0, 0));
        painelBusca.add(lblBusca);
        painelBusca.add(campoBusca);

        lblResumo = new JLabel("Carregando ninjas...");
        lblResumo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblResumo.setForeground(COR_TEXTO_SUAVE);
        lblResumo.setBorder(new EmptyBorder(14, 0, 0, 0));

        painel.add(lblTitulo);
        painel.add(lblSubtitulo);
        painel.add(linhaSuperior);
        painel.add(painelBusca);
        painel.add(lblResumo);
        return painel;
    }

    private JPanel criarPainelTabela() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(20, 24, 20, 24));

        modeloTabela = new DefaultTableModel(COLUNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0 || columnIndex == 4) {
                    return Integer.class;
                }
                return String.class;
            }
        };

        tabelaNinjas = new JTable(modeloTabela);
        sorter = new TableRowSorter<>(modeloTabela);
        tabelaNinjas.setRowSorter(sorter);
        estilizarTabela();

        JScrollPane scroll = new JScrollPane(tabelaNinjas);
        scroll.setBorder(BorderFactory.createLineBorder(COR_BORDA, 1));
        scroll.getViewport().setBackground(COR_PAINEL);

        painel.add(scroll, BorderLayout.CENTER);
        return painel;
    }

    private void estilizarTabela() {
        JTableHeader header = tabelaNinjas.getTableHeader();
        header.setReorderingAllowed(false);
        header.setBackground(new Color(245, 132, 41));
        header.setForeground(new Color(25, 25, 25));
        header.setFont(new Font("SansSerif", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(header.getWidth(), 36));

        tabelaNinjas.setRowHeight(34);
        tabelaNinjas.setShowVerticalLines(false);
        tabelaNinjas.setGridColor(COR_BORDA);
        tabelaNinjas.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabelaNinjas.setForeground(COR_TEXTO);
        tabelaNinjas.setBackground(COR_PAINEL);
        tabelaNinjas.setSelectionBackground(COR_SELECAO);
        tabelaNinjas.setSelectionForeground(COR_TEXTO);
        tabelaNinjas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaNinjas.setFillsViewportHeight(true);

        tabelaNinjas.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column
            ) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                setHorizontalAlignment(column == 0 || column == 4 ? SwingConstants.CENTER : SwingConstants.LEFT);

                if (isSelected) {
                    setBackground(COR_SELECAO);
                    setForeground(COR_TEXTO);
                } else {
                    setBackground(row % 2 == 0 ? COR_LINHA_PAR : COR_LINHA_IMPAR);
                    setForeground(COR_TEXTO);
                }
                return this;
            }
        });

        int[] larguras = {60, 200, 150, 130, 80, 220};
        for (int i = 0; i < larguras.length; i++) {
            tabelaNinjas.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        }
    }

    private JPanel criarRodape() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(COR_PAINEL);
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, COR_BORDA),
            new EmptyBorder(12, 24, 12, 24)
        ));

        lblRodape = new JLabel("Selecione um ninja para excluir.");
        lblRodape.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblRodape.setForeground(COR_TEXTO_SUAVE);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        acoes.setOpaque(false);

        JButton btnExcluir = criarBotao("Excluir selecionado", COR_ALERTA, COR_ALERTA_HOVER, Color.WHITE);
        btnExcluir.addActionListener(e -> excluirSelecionado());
        acoes.add(btnExcluir);

        painel.add(lblRodape, BorderLayout.WEST);
        painel.add(acoes, BorderLayout.EAST);
        return painel;
    }

    private JButton criarBotao(String texto, Color corFundo, Color corHover, Color corTexto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? corHover : corFundo);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setForeground(corTexto);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 16, 10, 16));
        return btn;
    }

    public void carregarNinjas() {
        ninjas.clear();
        ninjas.addAll(new Ninja().listarNinjas());

        modeloTabela.setRowCount(0);
        for (Ninja ninja : ninjas) {
            modeloTabela.addRow(new Object[] {
                ninja.getId(),
                ninja.getNome(),
                ninja.getJutsu(),
                ninja.getNivel(),
                ninja.getIdade(),
                ninja.getVila()
            });
        }

        filtrarTabela();
    }

    private void filtrarTabela() {
        String termo = campoBusca.getText().trim();

        if (termo.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(termo)));
        }

        int total = ninjas.size();
        int exibidos = tabelaNinjas.getRowCount();

        lblResumo.setText(total + " ninjas cadastrados | " + exibidos + " em exibicao");
        lblRodape.setText("Selecione um ninja para excluir.");
        setTitle("Cadastro de Ninjas | " + exibidos + " resultados");
    }

    private void abrirCadastro() {
        new ScreenCreate(this);
    }

    private void excluirSelecionado() {
        int linhaSelecionada = tabelaNinjas.getSelectedRow();
        if (linhaSelecionada < 0) {
            JOptionPane.showMessageDialog(
                this,
                "Selecione um ninja antes de excluir.",
                "Nenhum item selecionado",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int linhaModelo = tabelaNinjas.convertRowIndexToModel(linhaSelecionada);
        int id = (int) modeloTabela.getValueAt(linhaModelo, 0);
        String nome = (String) modeloTabela.getValueAt(linhaModelo, 1);

        int confirmacao = JOptionPane.showConfirmDialog(
            this,
            "Deseja excluir o ninja \"" + nome + "\"?",
            "Confirmar exclusao",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        boolean sucesso = new Ninja().excluir(id);
        if (!sucesso) {
            JOptionPane.showMessageDialog(
                this,
                "Nao foi possivel excluir o ninja.",
                "Erro ao excluir",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        JOptionPane.showMessageDialog(
            this,
            "Ninja excluido com sucesso.",
            "Exclusao concluida",
            JOptionPane.INFORMATION_MESSAGE
        );
        carregarNinjas();
    }
}
