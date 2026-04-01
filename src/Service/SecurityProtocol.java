package Service;

//it is a interface of How the security protocol should be 
public interface SecurityProtocol {
	
	String Encrypt(String Data);   // For the Encrypting the Password 

	String Decrypt(String Data);   // For the Decrypting the Password
	
	int ChecksStrength(String Data); // For checking the Strength (Strong Ithe == 100)

	void setPassKey(String key);   // FOr changing the PassKey Dynamicaly

	 String hash(String data); // Used specifically for one-way master key verification
}

