package UserInterface;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import Model.VaultEntry;

public class VaultPage extends JPanel {
	
    static final long serialVersionUID = 7397083236261948260L;
	public JPanel formPanel;
    public JPanel listPanel;
    
    public JTextField txtPlatform, txtUser;
    public JPasswordField txtPass;
    public JButton SaveButton, GenerateButton, LogoutButton, AddButton, CancelButton, ShowButton;
    
    public DefaultListModel<VaultEntry> listModel;
    public JList<VaultEntry> listDisplay;
    public JLabel lblStatus; 

    
    Dimension CommonDimension = new Dimension(350, 50);
    Color CommonColorGreen = new Color(85,182,133);
    Color   CommonColorBackground = new Color(16, 23, 41);
    Font CommonFont = new Font("SansSerif", Font.BOLD, 20);
    
    public VaultPage() {
        setLayout(new BorderLayout(15, 15));
        setBackground(CommonColorBackground); 
        setBorder(new EmptyBorder(15, 15, 15, 15));

        // Top Action Bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(CommonColorBackground);
        
        JLabel titleLabel = new JLabel("PassKey Vault");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(CommonFont);
        
        
        AddButton = createButton("+ Add Password", CommonColorGreen);
        AddButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        
        topBar.add(titleLabel, BorderLayout.WEST);
        topBar.add(AddButton, BorderLayout.EAST);

        // Form Panel (Hidden by default)
        formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CommonColorBackground);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(60, 70, 80)),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        addFormField(formPanel, gbc, "Platform:", txtPlatform = createTextField(), 0);
        addFormField(formPanel, gbc, "Username:", txtUser = createTextField(), 1);
        addFormField(formPanel, gbc, "Password:", txtPass = new JPasswordField(), 2);
        
        txtPass.setBackground(CommonColorBackground);
        txtPass.setForeground(CommonColorGreen);
        txtPass.setCaretColor(CommonColorGreen);
        
        txtPass.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtPass.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(60, 70, 80), 1, true),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(CommonColorBackground);
         
        GenerateButton = createButton("Auto Generate", new Color(50, 60, 70));
        CancelButton = createButton("Cancel", new Color(50, 60, 70));
        SaveButton = createButton("Save", CommonColorGreen);

        buttonPanel.add(GenerateButton);
        buttonPanel.add(CancelButton);
        buttonPanel.add(SaveButton);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        formPanel.setVisible(false); // Hide the form on first load

        // Center Area containing either TopBar + List, or the form
        JPanel centerContainer = new JPanel(new BorderLayout(0, 15));
        centerContainer.setBackground(CommonColorBackground); 
        centerContainer.add(topBar, BorderLayout.NORTH);
        centerContainer.add(formPanel, BorderLayout.CENTER); // Form added here but hidden

        // List display
        listModel = new DefaultListModel<>();
        listDisplay = new JList<>(listModel);
        listDisplay.setBackground(CommonColorBackground);
        listDisplay.setSelectionBackground(CommonColorBackground);
        
        listDisplay.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                c.setForeground(Color.WHITE);
                if (isSelected) {
                    c.setBackground(CommonColorBackground);
                } else {
                    c.setBackground(CommonColorBackground);
                }
                return c;
              
            }
        });
        
        listDisplay.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        JScrollPane scrollPane = new JScrollPane(listDisplay);
        scrollPane.setBorder(new LineBorder(new Color(60, 70, 80)));
        scrollPane.getViewport().setBackground(CommonColorBackground);

        // Bottom status and logout
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(CommonColorBackground);
         
        lblStatus = new JLabel("Status: Ready");
        lblStatus.setForeground(new Color(120, 130, 140));
        lblStatus.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        ShowButton = createButton("Show Password", CommonColorGreen);
        LogoutButton = createButton("Log out", new Color(233, 106, 101)); 
        
        JPanel bottomButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        bottomButtons.setBackground(new Color(20, 28, 35));
        bottomButtons.add(ShowButton);
        bottomButtons.add(LogoutButton);
        
        bottomPanel.add(lblStatus, BorderLayout.WEST);
        bottomPanel.add(bottomButtons, BorderLayout.EAST);

        add(centerContainer, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private JTextField createTextField() {
        JTextField tf = new JTextField();
        tf.setBackground(CommonColorBackground);
        tf.setCaretColor(CommonColorGreen);
        tf.setForeground(CommonColorGreen);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(60, 70, 80), 1, true),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        return tf;
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void addFormField(JPanel panel, GridBagConstraints gbc, String label, JComponent field, int y) {
        gbc.gridy = y;
        gbc.gridx = 0; 
        gbc.weightx = 0.3;
        gbc.gridwidth = 1;
        JLabel lbl = new JLabel(label);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panel.add(lbl, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(field, gbc);
    }
    
}

