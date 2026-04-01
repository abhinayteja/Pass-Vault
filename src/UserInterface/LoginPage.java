package UserInterface;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;



@SuppressWarnings("serial")
public class LoginPage extends JPanel {

    public JPasswordField PasswordInput;
    public JButton LoginButton, CreateNewAccButton;
    public JLabel ErrorLabel;
    
    Dimension CommonDimension = new Dimension(350, 50);
    Color CommonColorGreen = new Color(85,182,133);
    Color   CommonColorBackground = new Color(16, 23, 41);
    Font CommonFont = new Font("SansSerif", Font.BOLD, 20);

    public LoginPage() {
    	
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(CommonColorBackground);


        JLabel title = new JLabel("Log in to SentinelKey");
        title.setForeground(Color.WHITE);
        title.setFont(CommonFont);
        title.setAlignmentX(CENTER_ALIGNMENT);

        PasswordInput = new JPasswordField();
        PasswordInput.setMaximumSize(CommonDimension);
        PasswordInput.setForeground(CommonColorGreen);
        PasswordInput.setAlignmentX(CENTER_ALIGNMENT);
        PasswordInput.setCaretColor(CommonColorGreen);
        PasswordInput.setBorder(new CompoundBorder(
                new LineBorder(new Color(60, 70, 80)),new EmptyBorder(5, 10, 5, 10)));
        PasswordInput.setBackground(CommonColorBackground); 
        
        
        // LOGIN BUTTON
        LoginButton = new JButton("Log in");
        LoginButton.setAlignmentX(CENTER_ALIGNMENT);
        LoginButton.setPreferredSize(CommonDimension);
        LoginButton.setMaximumSize(CommonDimension); 
        LoginButton.setBackground(CommonColorGreen);
        LoginButton.setForeground(Color.WHITE);
        LoginButton.setFocusPainted(false);
        LoginButton.setBorder(BorderFactory.createEmptyBorder());
        LoginButton.setOpaque(true);

        // Create New AccButton
        CreateNewAccButton = new JButton("Create new account");
        CreateNewAccButton.setAlignmentX(CENTER_ALIGNMENT);
        CreateNewAccButton.setMaximumSize(CommonDimension); 
        CreateNewAccButton.setBackground(CommonColorGreen);
        CreateNewAccButton.setForeground(Color.WHITE);
        CreateNewAccButton.setBorder(BorderFactory.createEmptyBorder());
        CreateNewAccButton.setOpaque(true);

        // EERror Lable
        ErrorLabel = new JLabel(" ");
        ErrorLabel.setForeground(Color.RED);
        ErrorLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Layout construction
        add(Box.createVerticalStrut(60));
        add(title); 
        add(Box.createVerticalStrut(240));
        add(PasswordInput);
        add(Box.createVerticalStrut(10));
        add(ErrorLabel);
        add(Box.createVerticalStrut(10));
        add(LoginButton);
        add(Box.createVerticalStrut(15));
        add(CreateNewAccButton);
        
    }
  
}
