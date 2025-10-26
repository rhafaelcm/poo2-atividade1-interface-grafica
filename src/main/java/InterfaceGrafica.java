import javax.swing.*;
import java.awt.*;

public class InterfaceGrafica extends JFrame {
    
    public InterfaceGrafica() {
        // Configurar a janela principal
        setTitle("Aplicação Swing - Atividade 1");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Configurar o layout como FlowLayout
        setLayout(new FlowLayout());
        
        // Criar JComboBox com 3 opções
        String[] opcoes = {"Opção 1", "Opção 2", "Opção 3"};
        JComboBox<String> comboBox = new JComboBox<>(opcoes);
        
        // Criar JCheckBox (desmarcado por padrão)
        JCheckBox checkBox = new JCheckBox("Marque esta opção");
        
        // Criar JTextField com tamanho adequado
        JTextField textField = new JTextField(20);
        
        // Criar botão Salvar (sem ActionListener)
        JButton btnSalvar = new JButton("Salvar");
        
        // Criar botão Sair (sem ActionListener)
        JButton btnSair = new JButton("Sair");
        
        // Adicionar componentes à janela na ordem especificada
        add(comboBox);
        add(checkBox);
        add(textField);
        add(btnSalvar);
        add(btnSair);
        
        // Centralizar a janela na tela
        setLocationRelativeTo(null);
    }
    
    public static void main(String[] args) {
        // Criar e exibir a interface gráfica
        SwingUtilities.invokeLater(() -> {
            new InterfaceGrafica().setVisible(true);
        });
    }
}
