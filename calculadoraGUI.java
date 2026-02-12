import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.DecimalFormat;

public class calculadoraGUI extends JFrame {
    private JTextField displayCalculadora;
    private StringBuilder entradaActual;
    private JTextField resLong, resShort, resLongE, resShortE;
    //formatos 
    private final DecimalFormat formatoLong = new DecimalFormat("0.##############");
    private final DecimalFormat formatoShort = new DecimalFormat("0.####");
    private final DecimalFormat formatoLongE = new DecimalFormat("0.##############E0");
    private final DecimalFormat formatoShortE = new DecimalFormat("0.####E0");

    //Paneles
    private JPanel panelIzquierdo;
    private JPanel panelDerecho;

    public calculadoraGUI() {
        inicializarVentana();
        crearPanelIzquierdo();
        crearPanelDerecho();

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelIzquierdo, panelDerecho);
        splitPane.setDividerLocation(350);
        splitPane.setEnabled(false);
        add(splitPane);

        agregarEventosCalculadora();
    }

    private void inicializarVentana() {
        setTitle("Calculadora de Precisión | Ejercicio");
        setSize(750, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        entradaActual = new StringBuilder();
    }

    private void crearPanelIzquierdo() {
        panelIzquierdo = new JPanel(new BorderLayout(10, 10));
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelIzquierdo.setBackground(new Color(245, 245, 245));

        displayCalculadora = new JTextField("0");
        displayCalculadora.setHorizontalAlignment(JTextField.RIGHT);
        displayCalculadora.setFont(new Font("Consolas", Font.BOLD, 22));
        displayCalculadora.setEditable(false);
        panelIzquierdo.add(displayCalculadora, BorderLayout.NORTH);

      
        JPanel botonesPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        botonesPanel.setBackground(new Color(245, 245, 245));

        String[] botones = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };

        for (String texto : botones) {
            JButton btn = new JButton(texto);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
            btn.setBackground(new Color(220, 220, 220));
            botonesPanel.add(btn);
        }

        // Botón C
        JButton btnClear = new JButton("C");
        btnClear.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnClear.setBackground(new Color(255, 180, 180));

        JPanel clearPanel = new JPanel(new BorderLayout());
        clearPanel.setBackground(new Color(245, 245, 245));
        clearPanel.add(btnClear, BorderLayout.CENTER);

        panelIzquierdo.add(botonesPanel, BorderLayout.CENTER);
        panelIzquierdo.add(clearPanel, BorderLayout.SOUTH);
    }

    private void crearPanelDerecho() {
        panelDerecho = new JPanel(new GridBagLayout());
        panelDerecho.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelDerecho.setBackground(new Color(230, 240, 255));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel titulo = new JLabel("Resultados Formateados");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titulo.setForeground(new Color(20, 60, 120));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panelDerecho.add(titulo, gbc);

        // Campo 1
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panelDerecho.add(new JLabel("format long (15 dígitos):"), gbc);
        resLong = new JTextField(18);
        resLong.setEditable(false);
        resLong.setFont(new Font("Consolas", Font.PLAIN, 14));
        gbc.gridx = 1;
        panelDerecho.add(resLong, gbc);

        // Campo 2
        gbc.gridy = 2;
        gbc.gridx = 0;
        panelDerecho.add(new JLabel("format short (5 dígitos):"), gbc);
        resShort = new JTextField(18);
        resShort.setEditable(false);
        resShort.setFont(new Font("Consolas", Font.PLAIN, 14));
        gbc.gridx = 1;
        panelDerecho.add(resShort, gbc);

        // Campo 3
        gbc.gridy = 3;
        gbc.gridx = 0;
        panelDerecho.add(new JLabel("format long e (15 exp):"), gbc);
        resLongE = new JTextField(18);
        resLongE.setEditable(false);
        resLongE.setFont(new Font("Consolas", Font.PLAIN, 14));
        gbc.gridx = 1;
        panelDerecho.add(resLongE, gbc);

        // Campo 4
        gbc.gridy = 4;
        gbc.gridx = 0;
        panelDerecho.add(new JLabel("format short e (5 exp):"), gbc);
        resShortE = new JTextField(18);
        resShortE.setEditable(false);
        resShortE.setFont(new Font("Consolas", Font.PLAIN, 14));
        gbc.gridx = 1;
        panelDerecho.add(resShortE, gbc);
    }

    private void agregarEventosCalculadora() {
        JPanel botonesPanel = (JPanel) panelIzquierdo.getComponent(1);
        JPanel clearPanel = (JPanel) panelIzquierdo.getComponent(2);

        // Botones normales
        for (Component c : botonesPanel.getComponents()) {
            JButton btn = (JButton) c;
            btn.addActionListener(this::procesarEntrada);
        }

        // Botón C
        JButton btnC = (JButton) clearPanel.getComponent(0);
        btnC.addActionListener(e -> {
            entradaActual.setLength(0);
            displayCalculadora.setText("0");
            limpiarResultados();
        });
    }

    private void procesarEntrada(ActionEvent e) {
        JButton btn = (JButton) e.getSource();
        String texto = btn.getText();

        if (texto.equals("=")) {
            calcularYMostrar();
            return;
        }

        entradaActual.append(texto);
        displayCalculadora.setText(entradaActual.toString());
    }

    private void calcularYMostrar() {
        try {
            double resultado = evaluarExpresion(entradaActual.toString());

            resLong.setText(formatoLong.format(resultado));
            resShort.setText(formatoShort.format(resultado));
            resLongE.setText(formatoLongE.format(resultado));
            resShortE.setText(formatoShortE.format(resultado));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Expresión inválida!", "Error", JOptionPane.ERROR_MESSAGE);
            entradaActual.setLength(0);
            displayCalculadora.setText("0");
        }
    }

    private void limpiarResultados() {
        resLong.setText("");
        resShort.setText("");
        resLongE.setText("");
        resShortE.setText("");
    }


    private double evaluarExpresion(String expr) {
        java.util.Stack<Double> valores = new java.util.Stack<>();
        java.util.Stack<Character> ops = new java.util.Stack<>();

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                StringBuilder sb = new StringBuilder();
                while (i < expr.length()
                        && (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.')) {
                    sb.append(expr.charAt(i));
                    i++;
                }
                i--;
                valores.push(Double.valueOf(sb.toString()));
            } else if (c == '(') {
                ops.push(c);
            } else if (c == ')') {
                while (ops.peek() != '(') {
                    valores.push(aplicarOp(ops.pop(), valores.pop(), valores.pop()));
                }
                ops.pop();
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                while (!ops.isEmpty() && prioridad(ops.peek()) >= prioridad(c)) {
                    valores.push(aplicarOp(ops.pop(), valores.pop(), valores.pop()));
                }
                ops.push(c);
            }
        }

        while (!ops.isEmpty()) {
            valores.push(aplicarOp(ops.pop(), valores.pop(), valores.pop()));
        }

        return valores.pop();
    }

    private int prioridad(char op) {
        return (op == '+' || op == '-') ? 1 : (op == '*' || op == '/') ? 2 : 0;
    }

    private double aplicarOp(char op, double b, double a) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> a / b;
            default -> 0;
        };
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new calculadoraGUI().setVisible(true));
    }
}
