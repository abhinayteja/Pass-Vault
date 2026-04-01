package FilesPakage;

import Model.VaultEntry;
import java.io.*;
import java.util.Base64;

import javax.swing.DefaultListModel;

public class FilesManager {

    private static final String KEY_FILE = "master.keys";

    public static boolean hasAnyMasterKey() {
        return new File(KEY_FILE).exists() && new File(KEY_FILE).length() > 0;
    }
    
    // to save the master keys in the file
    public static void saveMasterKey(String pass) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(KEY_FILE, true)); // append mode
        bw.write(pass);
        bw.newLine();
        bw.close();
    }

    // to validate the master key wether it is exists or not 
    
    public static boolean isValidMasterKey(String hash) throws IOException {
        if (!hasAnyMasterKey()) return false;
        BufferedReader br = new BufferedReader(new FileReader(KEY_FILE));
        String line;
        while ((line = br.readLine()) != null) {
            if (line.equals(hash)) {
                br.close();
                return true;
            }
        }
        br.close();  
        return false;
    }
    
    // create a vault file name
    // whchi comes from the  haash values

    private static String getVaultFile(String hash) {
//        String safefileName = hash.replace('/', '_').replace('+', '-').replace("=", "");
        String BaseFileConvertion = Base64.getEncoder().withoutPadding().encodeToString(hash.getBytes()); 
        return "vault_" + BaseFileConvertion + ".skv";
    }
  
    
    
    public static void save(String data, String hash) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(getVaultFile(hash), true));
        bw.write(data);
        bw.newLine();
        bw.close(); 
    }
  
     
    public static void load(DefaultListModel<VaultEntry>  CredentialsList, String hash) {
         CredentialsList.clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader(getVaultFile(hash)));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                     CredentialsList.addElement(new VaultEntry(parts[0], parts[1], parts[2])); 
                }
            }
            br.close();
        } catch (Exception e) {
            // First time loading this user's specific file, it naturally may not exist
        }
    }
}

