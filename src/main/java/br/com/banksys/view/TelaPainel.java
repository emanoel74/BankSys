/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package br.com.banksys.view;

/**
 *
 * @author User
 */
public class TelaPainel extends javax.swing.JFrame {

    /**
     * Creates new form TelaPainel
     */
    public TelaPainel() {
        initComponents();
        setLocationRelativeTo(null);
        configurarTabela();
        atualizarDados();
    }

    private void configurarTabela() {
    tblAtividades.setTableHeader(null);
    tblAtividades.setModel(new javax.swing.table.DefaultTableModel(
        new Object[][]{},
        new String[]{"Atividades", "Valor"}
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    });
}

public void atualizarDados() {
    javax.swing.table.DefaultTableModel model =
        (javax.swing.table.DefaultTableModel) tblAtividades.getModel();
    model.setRowCount(0);

    java.text.NumberFormat nf = java.text.NumberFormat.getCurrencyInstance(
        new java.util.Locale("pt", "BR")
    );

    br.com.banksys.dao.ContaDAO contaDAO = new br.com.banksys.dao.ContaDAO();
    br.com.banksys.dao.TransacaoDAO transacaoDAO = new br.com.banksys.dao.TransacaoDAO();

    try {
        br.com.banksys.model.Conta contaAtual = contaDAO.buscarPorAgenciaENumero(
            BancoSimulado.agencia,
            BancoSimulado.conta
        );

        if (contaAtual == null) {
            lblOla.setText("Olá, " + BancoSimulado.usuarioNome);
            lblAgencia.setText("Agência " + BancoSimulado.agencia);
            lblConta.setText("Conta " + BancoSimulado.conta);
            lblSaldo.setText(nf.format(BancoSimulado.saldo));
            return;
        }

        String nomeCliente = (contaAtual.getTitular() != null)
            ? contaAtual.getTitular().getNome()
            : BancoSimulado.usuarioNome;

        lblOla.setText("Olá, " + nomeCliente);
        lblAgencia.setText("Agência " + BancoSimulado.agencia);
        lblConta.setText("Conta " + BancoSimulado.conta);
        lblSaldo.setText(nf.format(contaAtual.consultarSaldo()));

        int idConta = contaDAO.buscarIdConta(BancoSimulado.agencia, BancoSimulado.conta);
        if (idConta > 0) {
            java.util.List<br.com.banksys.model.Transacao> txList =
                transacaoDAO.listarRecentesPorConta(idConta, 10, contaAtual);

            for (br.com.banksys.model.Transacao tx : txList) {
                model.addRow(new Object[]{tx.gerarComprovante(), ""});
            }
        }
    } catch (java.sql.SQLException ex) {
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Erro ao carregar dados da conta: " + ex.getMessage(),
            "Erro de base de dados",
            javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btn = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnPainel = new javax.swing.JButton();
        btnExtratoMenu = new javax.swing.JButton();
        btnPix = new javax.swing.JButton();
        btnContas = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();
        lblOla = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        lbl = new javax.swing.JLabel();
        lblSaldo = new javax.swing.JLabel();
        lblAgencia = new javax.swing.JLabel();
        lblConta = new javax.swing.JLabel();
        btnTransferir = new javax.swing.JButton();
        btnExtrato = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAtividades = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        btn.setBackground(new java.awt.Color(0, 153, 81));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("BankSys");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Seu Banco Digital");

        btnPainel.setForeground(new java.awt.Color(0, 204, 0));
        btnPainel.setText("Painel");
        btnPainel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPainelActionPerformed(evt);
            }
        });

        btnExtratoMenu.setBackground(new java.awt.Color(0, 153, 51));
        btnExtratoMenu.setForeground(new java.awt.Color(255, 255, 255));
        btnExtratoMenu.setText("Extrato");

        btnPix.setBackground(new java.awt.Color(0, 153, 51));
        btnPix.setForeground(new java.awt.Color(255, 255, 255));
        btnPix.setText("Pix");
        btnPix.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPixActionPerformed(evt);
            }
        });

        btnContas.setBackground(new java.awt.Color(0, 153, 51));
        btnContas.setForeground(new java.awt.Color(255, 255, 255));
        btnContas.setText("Contas");
        btnContas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnContasActionPerformed(evt);
            }
        });

        btnSair.setBackground(new java.awt.Color(0, 153, 51));
        btnSair.setForeground(new java.awt.Color(255, 255, 255));
        btnSair.setText("Sair");
        btnSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSairActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout btnLayout = new javax.swing.GroupLayout(btn);
        btn.setLayout(btnLayout);
        btnLayout.setHorizontalGroup(
            btnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnLayout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(btnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSair)
                    .addComponent(btnContas)
                    .addComponent(btnPix)
                    .addComponent(btnExtratoMenu)
                    .addComponent(btnPainel)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addContainerGap(59, Short.MAX_VALUE))
        );
        btnLayout.setVerticalGroup(
            btnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnLayout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(15, 15, 15)
                .addComponent(btnPainel)
                .addGap(18, 18, 18)
                .addComponent(btnExtratoMenu)
                .addGap(18, 18, 18)
                .addComponent(btnPix)
                .addGap(18, 18, 18)
                .addComponent(btnContas)
                .addGap(18, 18, 18)
                .addComponent(btnSair)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        lblOla.setText("Olá,Emanoel");

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        lbl.setText("Saldo - Conta Corrente");

        lblSaldo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSaldo.setText("R$2.450,00");

        lblAgencia.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblAgencia.setText("Agência 0001");

        lblConta.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblConta.setText("Conta 12345-6");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSaldo)
                            .addComponent(lbl)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lblAgencia)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblConta)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSaldo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAgencia)
                    .addComponent(lblConta))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        btnTransferir.setBackground(new java.awt.Color(0, 153, 255));
        btnTransferir.setForeground(new java.awt.Color(255, 255, 255));
        btnTransferir.setText("Transferir");
        btnTransferir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTransferirActionPerformed(evt);
            }
        });

        btnExtrato.setBackground(new java.awt.Color(153, 153, 153));
        btnExtrato.setText("Extrato");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setText("Atividades Recentes");

        tblAtividades.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Atividades", "Valor"
            }
        ));
        jScrollPane1.setViewportView(tblAtividades);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblOla)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnTransferir)
                                .addGap(18, 18, 18)
                                .addComponent(btnExtrato))
                            .addComponent(jLabel9)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblOla)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTransferir)
                    .addComponent(btnExtrato))
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPixActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPixActionPerformed
       TelaTransferencia tela = new TelaTransferencia();
       tela.setLocationRelativeTo(null);
       tela.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_btnPixActionPerformed

    private void btnContasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnContasActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
  TelaLogin login = new TelaLogin();
login.setLocationRelativeTo(null);
login.setVisible(true);
this.dispose();
    }//GEN-LAST:event_btnSairActionPerformed

    private void btnPainelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPainelActionPerformed
  atualizarDados();
    }//GEN-LAST:event_btnPainelActionPerformed

    private void btnTransferirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTransferirActionPerformed
   TelaTransferencia tela = new TelaTransferencia();
tela.setLocationRelativeTo(null);
tela.setVisible(true);
this.dispose();
    }//GEN-LAST:event_btnTransferirActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TelaPainel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaPainel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaPainel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaPainel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaPainel().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel btn;
    private javax.swing.JButton btnContas;
    private javax.swing.JButton btnExtrato;
    private javax.swing.JButton btnExtratoMenu;
    private javax.swing.JButton btnPainel;
    private javax.swing.JButton btnPix;
    private javax.swing.JButton btnSair;
    private javax.swing.JButton btnTransferir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl;
    private javax.swing.JLabel lblAgencia;
    private javax.swing.JLabel lblConta;
    private javax.swing.JLabel lblOla;
    private javax.swing.JLabel lblSaldo;
    private javax.swing.JTable tblAtividades;
    // End of variables declaration//GEN-END:variables
}
