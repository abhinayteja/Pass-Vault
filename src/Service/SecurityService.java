package Service;

import java.util.Base64; 

public class SecurityService implements SecurityProtocol{
	
	@SuppressWarnings("unused")
	private String PassKey = "DEFAULT_KEY";    // Default PAssKey for the Login
	
	public void setPassKey(String key) {
		this.PassKey = key;
	} 
	
	public String hash(String data) {
        StringBuilder sb = new StringBuilder();
        for (char c : data.toCharArray())
            sb.append((char) (c + 3));

        return Base64.getEncoder()
                .encodeToString(sb.toString().getBytes());
    }
	
	//  Ee Method checks the Strength of the Password 
	public int ChecksStrength(String p) {
	    int score = 0;
	    boolean hasUpper = false, hasDigit = false, hasSpecial = false;

	    if (p.length() >= 8) score += 25;

	    for (char c : p.toCharArray()) {
	        if (Character.isUpperCase(c)) 
	        	hasUpper = true;
	        else if (Character.isDigit(c)) 
	        	hasDigit = true;
	        else if ("!@#$%^&*".indexOf(c) != -1)
	        	hasSpecial = true;
	    } 

	    if (hasUpper) 
	    	score += 25; 
	    if (hasDigit) 
	    	score += 25;
	    if (hasSpecial)
	    	score += 25;

	    return score;
	}

	// Flow ilaga untundhi  : String ----> Bytes ----> Base64
	public String Encrypt(String Data) {
		
		StringBuilder Password = new StringBuilder();
		
		for(char Characters : Data.toCharArray()) {
			Password.append((char)(Characters + 3));
		}
		
		return Base64.getEncoder().encodeToString(Password.toString().getBytes());
	}

	// Flow ilaga untundhi : Base64 ----> Bytes ----> String
	public String Decrypt(String Data) {
		
		// We stored the Base64 in these byte array
		byte [] PasswordExtracted = Base64.getDecoder().decode(Data);
		
		// This converts the bite array to the String 
		String Pass = new String(PasswordExtracted);
		
		StringBuilder PasswordDecrypted = new StringBuilder();
		
		for(char Characters : Pass.toCharArray() ) {
			PasswordDecrypted.append((char)(Characters - 3));
		}
		
		return PasswordDecrypted.toString(); 
	}
}  
