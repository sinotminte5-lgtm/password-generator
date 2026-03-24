**Java Password Generator**

**Overview**

This is a simple Java program that generates a secure random password based on a length provided by the user. The generated password includes a mix of:
Uppercase letters (A–Z)
Lowercase letters (a–z)
Numbers (0–9)
Special characters (e.g., @, #, $, %)

**How It Works**

The user is prompted to enter the desired password length.
The program ensures the password contains at least:

One uppercase letter

One lowercase letter

One number

One special character
The remaining characters are randomly selected from all character sets.
The final password is shuffled to improve randomness.
The generated password is displayed to the user.

**Requirements**

Java Development Kit (JDK 8 or higher)

Any Java IDE or terminal

**Security Notes**

Uses SecureRandom for better randomness compared to Random.
Avoid using very short passwords (recommended: 12+ characters).
Each generated password includes a mix of character types for better strength.

**Limitations**

Does not store passwords (generation only).
No graphical user interface (console-based).
Minimum length should be at least 4 to include all character types.

**Possible Improvements**

Add GUI using JavaFX or Swing
Allow user to customize character sets
Save generated passwords securely
Add password strength checker
