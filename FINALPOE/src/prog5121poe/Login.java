/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package prog5121poe;

/**
 * Login class for registration and login validation.
 * @author Ngobeni Karabo Pasek
 */
    
    // FIELDS,all of them are private- nothing outside can change them directly
public class Login {

    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhoneNumber;

    // Username validation
    public boolean checkUserName() 
    {

    return username != null
            && username.contains("_")
            && username.length() <= 5;
    }

    // Password validation
    public boolean checkPasswordComplexity() {

    if (password == null || password.length() < 8)
    {
        return false;
    }

    boolean hasCapital = false;
    boolean hasNumber = false;
    boolean hasSpecial = false;

    for (int i = 0; i < password.length(); i++) {

        char currentCharacter = password.charAt(i);

        if (Character.isUpperCase(currentCharacter))
        {
            hasCapital = true;
        }

        if (Character.isDigit(currentCharacter))
        {
            hasNumber = true;
        }

        if (!Character.isLetterOrDigit(currentCharacter))
        {
            hasSpecial = true;
        }
    }

    return hasCapital && hasNumber && hasSpecial;
    }

    // Cell phone validation
    public boolean checkCellPhoneNumber()
    {

        /*
         * Regex reference:
         * Oracle. n.d. Pattern (Java Platform SE 8).
         * Available at:
         * https://docs.oracle.com/javase/8/docs/api/java/util/regex/Pattern.html
         */

        return cellPhoneNumber != null
            && cellPhoneNumber.matches("^\\+27\\d{9}$");
    }

    // Registration validation
    public String registerUser() {

        if (!checkUserName())
        {

            return "Username is not correctly formatted; please ensure "
                    + "that your username contains an underscore and is "
                    + "no more than five characters in length.";
        }

        if (!checkPasswordComplexity())
        {

            return "Password is not correctly formatted; please ensure "
                    + "that the password contains at least eight "
                    + "characters, a capital letter, a number, and a "
                    + "special character.";
        }

        if (!checkCellPhoneNumber())
        {

            return "Cell phone number incorrectly formatted or does "
                    + "not contain international code.";
        }

        return "User registered successfully.";
    }

    // Login validation
    public boolean loginUser(String enteredUsername,
                             String enteredPassword)
    {

        return enteredUsername.equals(getUsername())
                && enteredPassword.equals(getPassword());
    }

    // Login status message
    public String returnLoginStatus(boolean loginStatus) {

        if (loginStatus)
        {

            return "Welcome " + getFirstName() + ", "
                    + getLastName()
                    + " it is great to see you again.";
        }

        return "Username or password incorrect, please try again.";
    }

    // SETTERS
    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }

    public void setUsername(String username)
    {
        this.username = username;
    }

    public void setPassword(String password) 
    {
        this.password = password;
    }

    public void setCellPhoneNumber(String cellPhoneNumber)
    {
        this.cellPhoneNumber = cellPhoneNumber;
    }

    // GETTERS
    public String getFirstName()
    {
        return firstName;
    }

    public String getLastName()
    {
        return lastName;
    }

    public String getUsername()
    {
        return username;
    }

    public String getPassword()
    {
        return password;
    }

    public String getCellPhoneNumber()
    {
        return cellPhoneNumber;
    }
}