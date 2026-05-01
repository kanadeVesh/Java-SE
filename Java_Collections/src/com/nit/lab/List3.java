package com.nit.lab;

public class List3 {
	public static String removeKey(String oldPassword, String unlockKey) {

        // If key is empty, nothing to remove; return password unchanged
        if (unlockKey.isEmpty()) {
            return oldPassword;
        }

        // If oldPassword does not contain key, return original
        if (!oldPassword.contains(unlockKey)) {
            return oldPassword;
        }

        // Remove all occurrences of unlockKey
        return oldPassword.replace(unlockKey, "");
    }

public static void main(String[] args) {
	System.out.println(removeKey("resetcodecode2025","code"));
}
}
