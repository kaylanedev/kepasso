package view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;
import java.awt.BasicStroke;

public class TelaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    // Cor de fundo mais escura 
    private final Color COR_FUNDO = new Color(13, 22, 36);
    private final Color AZUL_NEON = new Color(0, 136, 255);
    private final Color BG_BOTAO = new Color(20, 32, 52);
    private final Color BG_BOTAO_HOVER = new Color(30, 48, 75);
    private final Color BRANCO = new Color(255, 255, 255);
    private final Color CINZA_TEXTO = new Color(150, 165, 190);

    public TelaPrincipal() {
        setTitle("KeyPasso - Tela de Seleção");
        setSize(850, 520);
        setMinimumSize(new Dimension(800, 480));
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Painel de Fundo com a cor azul escura  e a linha divisória vertical
        JPanel panelBackground = new JPanel() {
            private static final long serialVersionUID = 1L;
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Tela de fundo com o azul escuro 
                g2.setColor(COR_FUNDO);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Linha divisória no meio da tela
                int xLinha = getWidth() / 2;
                g2.setColor(new Color(255, 255, 255, 30));
                g2.setStroke(new BasicStroke(1f));
                g2.drawLine(xLinha, 50, xLinha, getHeight() - 50);

                g2.dispose();
            }
        };
        panelBackground.setLayout(null);
        add(panelBackground);

        // ==========================================
        // LADO ESQUERDO: LOGOTIPO DA CHAVE E TEXTO
        // ==========================================

        JPanel panelLogo = new JPanel() {
            private static final long serialVersionUID = 1L;
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int cx = getWidth() / 2;
                int cy = getHeight() / 2 - 15;

                Color AZUL_ESCURO = new Color(12, 38, 75);

                // 1. Anel Circular Externo da Chave
                g2.setColor(AZUL_ESCURO);
                g2.setStroke(new BasicStroke(6.5f)); 
                g2.drawArc(cx - 45, cy - 45, 90, 90, 28, 360);
                
                // 2. Haste Principal da Chave
                g2.setColor(AZUL_ESCURO);
                g2.fillRoundRect(cx - 15, cy - 7, 95, 12, 10, 10);

                // 3. O Segredo em formato "U"
                int xInicioU = cx + 50;
                int yTopU = cy + 5;
                int larguraU = 17;
                int alturaU = 12;

                g2.setColor(AZUL_NEON); 
                g2.setStroke(new BasicStroke(6.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                int[] xPoints = {xInicioU, xInicioU, xInicioU + larguraU, xInicioU + larguraU};
                int[] yPoints = {yTopU, yTopU + alturaU, yTopU + alturaU, yTopU};
                g2.drawPolyline(xPoints, yPoints, 4);

                // 4. Disco Central Amarelo
                g2.setColor(new Color(255, 230, 0)); 
                g2.fillOval(cx - 20, cy - 20, 40, 40);

                // 5. Furo Central Escuro
                g2.setColor(COR_FUNDO);
                g2.fillOval(cx - 8, cy - 8, 16, 16);

                g2.dispose();
            }
        };
        panelLogo.setBounds(65, 110, 290, 140);
        panelLogo.setOpaque(false);
        panelBackground.add(panelLogo);

        // Texto "KeyPasso*" abaixo da chave
        JLabel lblTextoLogo = new JLabel("<html><span style='color: #FFFFFF;'>Key</span><span style='color: #0C264B;'><b>Passo</b></span><span style='color: #FFE600;'><b>*</b></span></html>");
        lblTextoLogo.setFont(new Font("Segoe UI", Font.PLAIN, 26));
        lblTextoLogo.setBounds(115, 255, 200, 35);
        panelBackground.add(lblTextoLogo);

        // Subtítulo do logotipo
        JLabel lblSubLogo = new JLabel("Sua segurança,");
        lblSubLogo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubLogo.setForeground(CINZA_TEXTO);
        lblSubLogo.setBounds(132, 292, 200, 16);
        panelBackground.add(lblSubLogo);

        JLabel lblSubLogo2 = new JLabel("sempre ao seu alcance.");
        lblSubLogo2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubLogo2.setForeground(CINZA_TEXTO);
        lblSubLogo2.setBounds(110, 308, 200, 16);
        panelBackground.add(lblSubLogo2);


        // ==========================================
        // LADO DIREITO: MENU DE OPÇÕES
        // ==========================================

        JPanel panelCabecalho = new JPanel() {
            private static final long serialVersionUID = 1L;
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(AZUL_NEON);
                g2.fillRoundRect(0, 4, 4, getHeight() - 8, 4, 4);

                g2.dispose();
            }
        };
        panelCabecalho.setBounds(460, 90, 320, 50);
        panelCabecalho.setBackground(new Color(0, 0, 0, 0));
        panelCabecalho.setLayout(null);

        JLabel lblMenu = new JLabel("MENU DE OPÇÕES");
        lblMenu.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblMenu.setForeground(BRANCO);
        lblMenu.setBounds(14, 0, 300, 22);

        JLabel lblSub = new JLabel("Escolha uma opção para continuar:");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(CINZA_TEXTO);
        lblSub.setBounds(14, 26, 300, 18);

        panelCabecalho.add(lblMenu);
        panelCabecalho.add(lblSub);
        panelBackground.add(panelCabecalho);

        // Botão 1: Agenda de Contatos
        JButton btnContatos = criarBotaoComIcone("Agenda de Contatos", "contatos");
        btnContatos.setBounds(460, 170, 310, 42);
        btnContatos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Abrindo a Agenda de Contatos...");
            }
        });

        // Botão 2: Agenda de Anotações
        JButton btnAnotacoes = criarBotaoComIcone("Agenda de Anotações", "anotacoes");
        btnAnotacoes.setBounds(460, 228, 310, 42);
        btnAnotacoes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Abrindo a Agenda de Anotações...");
            }
        });

     // Botão 3: Voltar
        JButton btnVoltar = criarBotaoComIcone("Voltar", "voltar");
        btnVoltar.setBounds(535, 286, 160, 38);
        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaLogin().setVisible(true);
                dispose();
            }
        });

        panelBackground.add(btnContatos);
        panelBackground.add(btnAnotacoes);
        panelBackground.add(btnVoltar);
    }

    private JButton criarBotaoComIcone(String texto, String tipoIcone) {
        JButton btn = new JButton(texto) {
            private static final long serialVersionUID = 1L;
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();
                boolean hover = getModel().isRollover();

                g2.setColor(hover ? BG_BOTAO_HOVER : BG_BOTAO);
                g2.fill(new RoundRectangle2D.Float(0, 0, w, h, 10, 10));

                g2.setColor(new Color(0, 136, 255, 90));
                g2.setStroke(new BasicStroke(1.2f));
                g2.draw(new RoundRectangle2D.Float(0, 0, w - 1, h - 1, 10, 10));

                g2.setFont(getFont());
                java.awt.FontMetrics fm = g2.getFontMetrics();
                int larguraTexto = fm.stringWidth(getText());
                int larguraIcone = 16;
                int espacamento = 10;
                int larguraTotalBloco = larguraIcone + espacamento + larguraTexto;

                int inicioX = (w - larguraTotalBloco) / 2;
                int iconeX = inicioX + (larguraIcone / 2);
                int iconeY = h / 2;

                g2.setColor(BRANCO);
                if (tipoIcone.equals("contatos")) {
                    g2.drawOval(iconeX - 4, iconeY - 7, 8, 8);
                    g2.drawArc(iconeX - 8, iconeY + 1, 16, 10, 0, 180);
                } else if (tipoIcone.equals("anotacoes")) {
                    g2.drawRect(iconeX - 6, iconeY - 6, 12, 12);
                    g2.drawLine(iconeX - 3, iconeY - 1, iconeX + 3, iconeY - 1);
                    g2.drawLine(iconeX - 3, iconeY + 2, iconeX + 1, iconeY + 2);
                } else if (tipoIcone.equals("voltar")) {
                    g2.setStroke(new BasicStroke(1.5f));
                    g2.drawLine(iconeX - 3, iconeY, iconeX + 5, iconeY);
                    g2.drawLine(iconeX - 3, iconeY, iconeX + 1, iconeY - 4);
                    g2.drawLine(iconeX - 3, iconeY, iconeX + 1, iconeY + 4);
                }

                int xText = inicioX + larguraIcone + espacamento;
                int yText = (h + fm.getAscent() - fm.getDescent()) / 2;

                g2.setColor(BRANCO);
                g2.drawString(getText(), xText, yText);

                g2.dispose();
            }
        };

        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        return btn;
    }

    
}