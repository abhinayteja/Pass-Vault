package Main;

import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import Exception.WeakPasswordException;
import Service.SecurityService;
import UserInterface.LoginPage;
import UserInterface.RegisterPage;
import UserInterface.VaultPage;
import FilesPakage.FilesManager;
import Model.VaultEntry;




public class PasswordsVault extends JFrame implements ActionListener {

	private static final long serialVersionUID = 5436818689020665107L;
	private CardLayout cl;
    private JPanel cardPanel;
 
    private RegisterPage registerScreen;
    private LoginPage loginScreen;
    private VaultPage vaultScreen;
  
    private SecurityService security = new SecurityService();


    private String currentMasterKeyHash = null;

    
    public PasswordsVault() {
        super("PassVault");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen

        cl = new CardLayout();
        cardPanel = new JPanel(cl);

        registerScreen = new RegisterPage();
        loginScreen = new LoginPage();
        vaultScreen = new VaultPage();

        cardPanel.add(registerScreen, "REGISTER");
        cardPanel.add(loginScreen, "LOGIN");
        cardPanel.add(vaultScreen, "VAULT");
 
        add(cardPanel);

        // Add action listeners
        registerScreen.RigesterButton.addActionListener(this);
        loginScreen.LoginButton.addActionListener(this);
        loginScreen.CreateNewAccButton.addActionListener(this);
        vaultScreen.GenerateButton.addActionListener(this);
        vaultScreen.SaveButton.addActionListener(this); 
        vaultScreen.LogoutButton.addActionListener(this);
        vaultScreen.AddButton.addActionListener(this);
        vaultScreen.CancelButton.addActionListener(this);
        vaultScreen.ShowButton.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
           
                System.exit(0);
            }
        });

   
        
        
  
        // Determine start screen
        try {
            if (FilesManager.hasAnyMasterKey()) {
                cl.show(cardPanel, "LOGIN");
            } else {
                cl.show(cardPanel, "REGISTER");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading master keys: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            cl.show(cardPanel, "REGISTER");
        }

        setVisible(true);
    }

   
    public void actionPerformed(ActionEvent e) {
  

        if (e.getSource() == registerScreen.RigesterButton) {
        	
            String master = new String(registerScreen.MasterKey.getPassword());
            String confirm = new String(registerScreen.ConformMasterKey.getPassword());
            
            if (master.isEmpty() || master.length() < 8) {
                JOptionPane.showMessageDialog(this, "Master Key must be at least 8 characters.", "Weak Key", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!master.equals(confirm)) {
                JOptionPane.showMessageDialog(this, "Keys do not match.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                String encryptedKey = security.hash(master);
                if (FilesManager.isValidMasterKey(encryptedKey)) {
                    JOptionPane.showMessageDialog(this, "This Master Key is already registered.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                FilesManager.saveMasterKey(encryptedKey);
                security.setPassKey(master);
                JOptionPane.showMessageDialog(this, "Master Key registered successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
                // Clear fields and switch to login
                registerScreen.MasterKey.setText("");
                registerScreen.ConformMasterKey.setText("");
                cl.show(cardPanel, "LOGIN");
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Failed to save Master Key.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (e.getSource() == loginScreen.CreateNewAccButton) {
            loginScreen.PasswordInput.setText("");
            loginScreen.ErrorLabel.setText(" ");
            cl.show(cardPanel, "REGISTER");
        }

        if (e.getSource() == loginScreen.LoginButton) {
            String enteredKey = new String(loginScreen.PasswordInput.getPassword());
            String encryptedAttempt = security.hash(enteredKey);
            
            try {
                if (FilesManager.isValidMasterKey(encryptedAttempt)) {
                    currentMasterKeyHash = encryptedAttempt;
                    security.setPassKey(enteredKey);
                    
                    FilesManager.load(vaultScreen.listModel, currentMasterKeyHash);
                    
                    loginScreen.PasswordInput.setText("");
                    loginScreen.ErrorLabel.setText(" ");
                    cl.show(cardPanel, "VAULT");
                } else { 
                    loginScreen.ErrorLabel.setText("Invalid Master Key!");
                }
            } catch (Exception ex) {
                loginScreen.ErrorLabel.setText("Error reading keys: " + ex.getMessage());
            }
        }

        if (e.getSource() == vaultScreen.GenerateButton) {
            String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789!@#$%";
            Random r = new Random(); 
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < 12; i++)
                sb.append(chars.charAt(r.nextInt(chars.length())));

            vaultScreen.txtPass.setText(sb.toString());
        }

        if (e.getSource() == vaultScreen.SaveButton) {
            try {
                String password = new String(vaultScreen.txtPass.getPassword());
                if (security.ChecksStrength(password) < 50)
                    throw new WeakPasswordException("Weak Password!");

                String passString = new String(vaultScreen.txtPass.getPassword());
                String encryptedPass = security.Encrypt(passString);
                String data = vaultScreen.txtPlatform.getText() + "," +
                        vaultScreen.txtUser.getText() + "," +
                        encryptedPass;

                FilesManager.save(data, currentMasterKeyHash);

                vaultScreen.listModel.addElement(
                        new VaultEntry(
                                vaultScreen.txtPlatform.getText(),
                                vaultScreen.txtUser.getText(),
                                encryptedPass
                        ));
                

                vaultScreen.lblStatus.setText("Saved Successfully!");
                vaultScreen.txtPlatform.setText("");
                vaultScreen.txtUser.setText("");
                vaultScreen.txtPass.setText("");
                
                // Hide form and show list after save
                vaultScreen.formPanel.setVisible(false);
                vaultScreen.revalidate();
                vaultScreen.repaint();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                    "Failed to save: " + ex.getMessage() + "\nFor security, please use a stronger password (must contain a mix of letters, numbers, symbols, or at least 8+ characters).", 
                    "Password Too Weak", 
                    JOptionPane.ERROR_MESSAGE);
                vaultScreen.lblStatus.setText("Error: " + ex.getMessage());
            }
        }
        
        if (e.getSource() == vaultScreen.AddButton) {
            vaultScreen.formPanel.setVisible(true);
            vaultScreen.revalidate();
            vaultScreen.repaint();
        }
        
        if (e.getSource() == vaultScreen.CancelButton) {
            vaultScreen.txtPlatform.setText("");
            vaultScreen.txtUser.setText("");
            vaultScreen.txtPass.setText("");
            vaultScreen.formPanel.setVisible(false);
            vaultScreen.revalidate();
            vaultScreen.repaint();
        }
        
        if (e.getSource() == vaultScreen.ShowButton) {
            VaultEntry entry = vaultScreen.listDisplay.getSelectedValue();
            if (entry != null) {
                try {
                    String plain = security.Decrypt(entry.getEncryptedPassword());

                    JOptionPane.showMessageDialog(this, 
                        "Platform: " + entry.getPlatform() + 
                        "\nUsername: " + entry.getUsername() + 
                        "\nPassword: " + plain, 
                        "Decrypted Password", JOptionPane.INFORMATION_MESSAGE);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, 
                        "Failed to decrypt password: " + ex.getMessage(), 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
        
        if (e.getSource() == vaultScreen.LogoutButton) {
            // Clear current data from vault screen to be safe
            currentMasterKeyHash = null;
            vaultScreen.listModel.clear();
            vaultScreen.txtPlatform.setText("");
            vaultScreen.txtUser.setText("");
            vaultScreen.txtPass.setText("");
            vaultScreen.lblStatus.setText("Status: Ready");
            cl.show(cardPanel, "LOGIN");
        }
    }

    public static void main(String[] args) {
          new PasswordsVault();
    }
}
