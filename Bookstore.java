// ACT10_ARIOLA_ASINAS_BALAJADIA_BERNABE

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Bookstore extends Frame implements ActionListener, ItemListener {
    Label lblStore = new Label("MJN Book Store", Label.CENTER);
    Label lblTitle = new Label("Book Title");
    Label lblLevel = new Label("Level");
    Label lblPrice = new Label("Unit Price");
    Label lblQty = new Label("Quantity");
    Label lblSub = new Label("Sub-Total");

    Checkbox cbEnglish = new Checkbox("Everyday English");
    Checkbox cbMath = new Checkbox("Integrated Mathematics");
    Checkbox cbScience = new Checkbox("Wonders of Science");

    Choice txtLevel1 = new Choice(), txtLevel2 = new Choice(), txtLevel3 = new Choice();
    TextField txtPrice1 = new TextField(10), txtPrice2 = new TextField(10), txtPrice3 = new TextField(10);
    TextField txtQty1 = new TextField(10), txtQty2 = new TextField(10), txtQty3 = new TextField(10);
    TextField txtSub1 = new TextField(10), txtSub2 = new TextField(10), txtSub3 = new TextField(10);

    Label lblTotal = new Label("Total Amount:");
    TextField txtTotal = new TextField(10);
    Button btnCompute = new Button("btn-COMPUTE");
    Button btnClear = new Button("btn-CLEAR");

    Panel pnlTitle = new Panel();
    Panel pnlForm = new Panel();
    Panel pnlButtons = new Panel();

    Color pink = new Color(255, 182, 203);
    Color darkPink = new Color(214, 51, 108);
    Color white = Color.WHITE;

    String[] prices = {"", "150.00", "200.00", "250.00"};

    Bookstore() {
        setTitle("MJN Book Store");
        setLayout(new BorderLayout());

        pnlTitle.setBackground(pink);
        lblStore.setForeground(darkPink);
        lblStore.setFont(new Font("Arial", Font.BOLD, 24));
        pnlTitle.add(lblStore);
        add(pnlTitle, BorderLayout.NORTH);

        txtLevel1.add(" "); txtLevel1.add("NURSERY"); txtLevel1.add("KINDER"); txtLevel1.add("PREP");
        txtLevel2.add(" "); txtLevel2.add("NURSERY"); txtLevel2.add("KINDER"); txtLevel2.add("PREP");
        txtLevel3.add(" "); txtLevel3.add("NURSERY"); txtLevel3.add("KINDER"); txtLevel3.add("PREP");

        pnlForm.setLayout(null);
        pnlForm.setBackground(white);
        pnlForm.setForeground(darkPink);
        pnlForm.setFont(new Font("Arial", Font.BOLD, 13));

        lblTitle.setBounds(20, 20, 200, 25);      pnlForm.add(lblTitle);
        lblLevel.setBounds(240, 20, 120, 25);     pnlForm.add(lblLevel);
        lblPrice.setBounds(380, 20, 120, 25);     pnlForm.add(lblPrice);
        lblQty.setBounds(520, 20, 100, 25);       pnlForm.add(lblQty);
        lblSub.setBounds(640, 20, 120, 25);       pnlForm.add(lblSub);

        cbEnglish.setBounds(20, 55, 200, 25);     pnlForm.add(cbEnglish);
        txtLevel1.setBounds(240, 55, 120, 25);    pnlForm.add(txtLevel1);
        txtPrice1.setBounds(380, 55, 120, 25);    pnlForm.add(txtPrice1);
        txtQty1.setBounds(520, 55, 100, 25);      pnlForm.add(txtQty1);
        txtSub1.setBounds(640, 55, 120, 25);      pnlForm.add(txtSub1);

        cbMath.setBounds(20, 95, 200, 25);        pnlForm.add(cbMath);
        txtLevel2.setBounds(240, 95, 120, 25);    pnlForm.add(txtLevel2);
        txtPrice2.setBounds(380, 95, 120, 25);    pnlForm.add(txtPrice2);
        txtQty2.setBounds(520, 95, 100, 25);      pnlForm.add(txtQty2);
        txtSub2.setBounds(640, 95, 120, 25);      pnlForm.add(txtSub2);

        cbScience.setBounds(20, 135, 200, 25);    pnlForm.add(cbScience);
        txtLevel3.setBounds(240, 135, 120, 25);   pnlForm.add(txtLevel3);
        txtPrice3.setBounds(380, 135, 120, 25);   pnlForm.add(txtPrice3);
        txtQty3.setBounds(520, 135, 100, 25);     pnlForm.add(txtQty3);
        txtSub3.setBounds(640, 135, 120, 25);     pnlForm.add(txtSub3);

        lblTotal.setBounds(520, 185, 110, 25);    pnlForm.add(lblTotal);
        txtTotal.setBounds(640, 185, 120, 25);    pnlForm.add(txtTotal);

        add(pnlForm, BorderLayout.CENTER);

        pnlButtons.setBackground(pink); pnlButtons.setFont(new Font("Arial", Font.BOLD, 14));
        btnCompute.setBackground(darkPink);
        btnCompute.setForeground(white);
        btnClear.setBackground(white);
        btnClear.setForeground(darkPink);
        pnlButtons.add(btnCompute); btnCompute.addActionListener(this);
        pnlButtons.add(btnClear); btnClear.addActionListener(this);
        add(pnlButtons, BorderLayout.SOUTH);

        cbEnglish.addItemListener(this); txtLevel1.addItemListener(this);
        cbMath.addItemListener(this);    txtLevel2.addItemListener(this);
        cbScience.addItemListener(this); txtLevel3.addItemListener(this);

        txtLevel1.setEnabled(false); txtPrice1.setEnabled(false); txtQty1.setEnabled(false); txtSub1.setEnabled(false);
        txtLevel2.setEnabled(false); txtPrice2.setEnabled(false); txtQty2.setEnabled(false); txtSub2.setEnabled(false);
        txtLevel3.setEnabled(false); txtPrice3.setEnabled(false); txtQty3.setEnabled(false); txtSub3.setEnabled(false);
        txtTotal.setEnabled(false);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                int close = JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "Exit", JOptionPane.YES_NO_OPTION);
                if(close == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }

    public void itemStateChanged(ItemEvent e) {
        if(e.getSource() == cbEnglish) {
            boolean on = cbEnglish.getState();
            txtLevel1.setEnabled(on); txtQty1.setEnabled(on);
            if(!on) { txtLevel1.select(0); txtPrice1.setText(""); txtQty1.setText(""); txtSub1.setText(""); }
        }
        if(e.getSource() == cbMath) {
            boolean on = cbMath.getState();
            txtLevel2.setEnabled(on); txtQty2.setEnabled(on);
            if(!on) { txtLevel2.select(0); txtPrice2.setText(""); txtQty2.setText(""); txtSub2.setText(""); }
        }
        if(e.getSource() == cbScience) {
            boolean on = cbScience.getState();
            txtLevel3.setEnabled(on); txtQty3.setEnabled(on);
            if(!on) { txtLevel3.select(0); txtPrice3.setText(""); txtQty3.setText(""); txtSub3.setText(""); }
        }

        if(e.getSource() == txtLevel1) txtPrice1.setText(prices[txtLevel1.getSelectedIndex()]);
        if(e.getSource() == txtLevel2) txtPrice2.setText(prices[txtLevel2.getSelectedIndex()]);
        if(e.getSource() == txtLevel3) txtPrice3.setText(prices[txtLevel3.getSelectedIndex()]);
    }

    public void actionPerformed(ActionEvent e) {
        double sub1 = 0.0, sub2 = 0.0, sub3 = 0.0;

        if(e.getSource() == btnCompute) {
            if(!cbEnglish.getState() && !cbMath.getState() && !cbScience.getState()) {
                JOptionPane.showMessageDialog(this, "Please check at least one Book Title.", "No Book Selected", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if((cbEnglish.getState() && txtLevel1.getSelectedIndex() == 0) ||
               (cbMath.getState() && txtLevel2.getSelectedIndex() == 0) ||
               (cbScience.getState() && txtLevel3.getSelectedIndex() == 0)) {
                JOptionPane.showMessageDialog(this, "Please choose a Level for each checked book.", "Invalid Level", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                if(cbEnglish.getState()) {
                    int qty = Integer.parseInt(txtQty1.getText().trim());
                    if(qty <= 0) throw new NumberFormatException();
                    sub1 = Double.parseDouble(txtPrice1.getText()) * qty;
                    txtSub1.setText(String.format("%.2f", sub1));
                }
                if(cbMath.getState()) {
                    int qty = Integer.parseInt(txtQty2.getText().trim());
                    if(qty <= 0) throw new NumberFormatException();
                    sub2 = Double.parseDouble(txtPrice2.getText()) * qty;
                    txtSub2.setText(String.format("%.2f", sub2));
                }
                if(cbScience.getState()) {
                    int qty = Integer.parseInt(txtQty3.getText().trim());
                    if(qty <= 0) throw new NumberFormatException();
                    sub3 = Double.parseDouble(txtPrice3.getText()) * qty;
                    txtSub3.setText(String.format("%.2f", sub3));
                }
                txtTotal.setText(String.format("%.2f", sub1 + sub2 + sub3));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please input a correct positive integer value for Quantity.", "Invalid Quantity", JOptionPane.ERROR_MESSAGE);
                txtTotal.setText("");
            }
        }

        if(e.getSource() == btnClear) {
            int answer = JOptionPane.showConfirmDialog(null, "Are you sure you want to clear?", "Clear All", JOptionPane.YES_NO_OPTION);
            if(answer == JOptionPane.YES_OPTION) {
                cbEnglish.setState(false); cbMath.setState(false); cbScience.setState(false);
                txtLevel1.select(0); txtPrice1.setText(""); txtQty1.setText(""); txtSub1.setText("");
                txtLevel2.select(0); txtPrice2.setText(""); txtQty2.setText(""); txtSub2.setText("");
                txtLevel3.select(0); txtPrice3.setText(""); txtQty3.setText(""); txtSub3.setText("");
                txtTotal.setText("");
                txtLevel1.setEnabled(false); txtQty1.setEnabled(false);
                txtLevel2.setEnabled(false); txtQty2.setEnabled(false);
                txtLevel3.setEnabled(false); txtQty3.setEnabled(false);
            }
        }
    }

    public static void main(String args[]) {
        Bookstore bs = new Bookstore();
        bs.setSize(800, 340);
        bs.setResizable(false);
        bs.setLocationRelativeTo(null);
        bs.setVisible(true);
    }
}
