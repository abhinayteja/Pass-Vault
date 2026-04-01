package Model;

public class VaultEntry {
    private String platform;
    private String username;
    private String encryptedPassword;


    public VaultEntry(String platform, String username, String encryptedPassword) {
        this.platform = platform;
        this.username = username;
        this.encryptedPassword = encryptedPassword; 
    }

    public String getPlatform() { 
    	return platform;
    	}
    public String getUsername() { 
    	return username; 
    	}
    public String getEncryptedPassword() {  
    	return encryptedPassword;
    	}

    public String toString() {
        return "Platform :" + platform + "    |     Username :" + username ;
    }
}
