package com.example.Utils;

import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.KeySpec;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class Utils {
	
	private static final byte[] salt = {(byte) 0xA9,(byte) 0x9B,(byte) 0xC8,(byte) 0x32, (byte) 0x56, (byte) 0x35,
			(byte) 0xE3, (byte) 0x03 };
	
	private static int iterationCount = 19;

	public static String encode(String secretKey, String plainText)throws Exception {
		
		KeySpec keySpec = new PBEKeySpec(secretKey.toCharArray(), salt, iterationCount);
		SecretKey key = SecretKeyFactory.getInstance("PBEWithMD5AndDES").generateSecret(keySpec);

		AlgorithmParameterSpec paramSpec = new PBEParameterSpec(salt, iterationCount);

		Cipher ecipher = Cipher.getInstance(key.getAlgorithm());
		ecipher.init(Cipher.ENCRYPT_MODE, key, paramSpec);
		String charSet = "UTF-8";
		byte[] in = plainText.getBytes(charSet);
		byte[] out = ecipher.doFinal(in);
		return new String(Base64.getEncoder().encode(out));
	}

	public static String decode(String secretKey,String encryptedText) throws Exception{

		KeySpec keySpec = new PBEKeySpec(secretKey.toCharArray(),salt,iterationCount);
		SecretKey key = SecretKeyFactory.getInstance("PBEWithMD5AndDES").generateSecret(keySpec);
		
		AlgorithmParameterSpec algorithmParameterSpec=new PBEParameterSpec(salt, iterationCount);
				
		Cipher dcipher=Cipher.getInstance(key.getAlgorithm());
		dcipher.init(Cipher.DECRYPT_MODE, key,algorithmParameterSpec);
		
		byte[] enc=Base64.getDecoder().decode(encryptedText);
		byte[] utf8=dcipher.doFinal(enc);
		String charSet = "UTF-8";
		return new String(utf8,charSet);
	}

}
