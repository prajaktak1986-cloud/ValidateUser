package com.msedcl.main.util;

public class ValidateUserUtil {
	
	public boolean validateUserName(String userName)
	{
		if(userName.equals("System"))
			return true;
		return false;
	}

}
