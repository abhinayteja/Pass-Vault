package UserInterface;

import java.awt.*;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.event.*;

@SuppressWarnings("serial")
public class RegisterPage extends JPanel {
    
    public JLabel Title;
    public JPasswordField MasterKey, ConformMasterKey;
    private JLabel MasterKeyLabel, ConformMasterKeyLabel;
    public JButton RigesterButton;
    
    public RegisterPage() {  
        
    	// Defined The common Adjustment
        Dimension CommonDimension = new Dimension(350, 50);
        Color CommonColorGreen = new Color(85,182,133);
        Color   CommonColorBackground = new Color(16, 23, 41);
        Font CommonFont = new Font("SansSerif", Font.BOLD, 20);
        setLayout(new GridBagLayout());
        
        
        setBackground(CommonColorBackground); 
        
        
        
        // Middle Panel
        JPanel   CenterPanel = new JPanel();
         CenterPanel.setLayout(new BoxLayout(CenterPanel, BoxLayout.Y_AXIS));
         CenterPanel.setBackground(CommonColorBackground);
        
        // Title 
        Title = new JLabel("Register You Master Key");
        Title.setForeground(Color.WHITE);
        Title.setFont(CommonFont);
        Title.setAlignmentX(Component.CENTER_ALIGNMENT);
       
        
        // Master Key Input Field
        MasterKey = new JPasswordField();
        MasterKey.setBackground(CommonColorBackground);
        MasterKey.setForeground(CommonColorGreen);
        MasterKey.setCaretColor(CommonColorGreen);
        
        MasterKey.setMaximumSize(CommonDimension);
        MasterKey.setLayout(new BorderLayout()); 
        
        MasterKey.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(60, 70, 80), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        // Master Key 
        MasterKeyLabel = new JLabel("Master Key");
        MasterKeyLabel.setForeground(new Color(120, 130, 140));
        MasterKey.add(MasterKeyLabel, BorderLayout.WEST);  
        
        MasterKey.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { 
            	check();
            }
            public void removeUpdate(DocumentEvent e) { 
            	check();
            }
            public void changedUpdate(DocumentEvent e) { 
            	check(); 
            }
            private void check() {
                MasterKeyLabel.setVisible(MasterKey.getPassword().length == 0);
            }
        });
        
        // Conform Mastey  input field
        ConformMasterKey = new JPasswordField();
        ConformMasterKey.setBackground(CommonColorBackground);
        ConformMasterKey.setForeground(CommonColorGreen);
        
        ConformMasterKey.setCaretColor(CommonColorGreen);
        ConformMasterKey.setMaximumSize(CommonDimension);
        
        ConformMasterKey.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(60, 70, 80), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        
        ConformMasterKey.setLayout(new BorderLayout());
        
        ConformMasterKeyLabel = new JLabel("Confirm Master Key");
        ConformMasterKeyLabel.setForeground(new Color(120, 130, 140));
        ConformMasterKey.add(ConformMasterKeyLabel, BorderLayout.WEST); 
        
        ConformMasterKey.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
            	check(); 
            }
            public void removeUpdate(DocumentEvent e) { 
            	check();
            }
            public void changedUpdate(DocumentEvent e) { 
            	check(); 
            }
            private void check() {
                ConformMasterKeyLabel.setVisible(ConformMasterKey.getPassword().length == 0);
            }
        });
 
        // register button
        RigesterButton = new JButton("Register");
        RigesterButton.setBackground(CommonColorGreen); 
        RigesterButton.setForeground(Color.WHITE);
        RigesterButton.setOpaque(true);
        RigesterButton.setBorderPainted(false);
        RigesterButton.setFont(CommonFont);
        RigesterButton.setFocusPainted(false);
        RigesterButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        RigesterButton.setMaximumSize(CommonDimension);
        RigesterButton.setPreferredSize(CommonDimension);
        RigesterButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // integrating the componets made to the main center panel
        CenterPanel.add(Box.createVerticalStrut(30));
        
        CenterPanel.add(Title);
        
        CenterPanel.add(Box.createVerticalStrut(40));
        
        MasterKey.setAlignmentX(Component.CENTER_ALIGNMENT);
        CenterPanel.add(MasterKey);
        
        CenterPanel.add(Box.createVerticalStrut(15));
        
        ConformMasterKey.setAlignmentX(Component.CENTER_ALIGNMENT);
        CenterPanel.add(ConformMasterKey);
        
        CenterPanel.add(Box.createVerticalStrut(30));
        CenterPanel.add(RigesterButton);
        
        // Final add to the Main Panel
        add(CenterPanel);
    }
}

    
