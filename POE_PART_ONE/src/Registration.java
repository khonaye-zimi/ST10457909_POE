import java.util.Scanner;
public class Registration {
    public String Username;
    public String Password;
    public String PhoneNumber;

    public void Register() {
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("enter Username (Exactly 5 characters and include an underscore)");
            Username = scanner.next();
            if (!checkUsername(Username)) {
                System.out.println("Username is not correctly formatted; please ensure that your username contains 5 characters and include an underscore")
            }
        } while (checkUsername(Username));

        do {
            System.out.println("enter Password (min of 8 characters, 1 capital letter, 1 special character, no underscore");
            Password = scanner.next();
            if (checkPasswordComplexity(Password)) {
            } else {
                System.out.println("Invalid password follow conditions");
            }
        } while (false);

        do {
            IO.println("enter PhoneNumber(start with +27)");

            String PhoneNumber = scanner.next();
            if (checkPhoneNumber(PhoneNumber)) {
                PhoneNumber = PhoneNumber;
            } else {
                System.out.println("Try again, start with +27 followed by 9 digits");
            }
        } while (false);
        System.out.println("Login Tab");
    }
    public void login() {
        Scanner scanner=new Scanner(System.in);
        boolean loggedIn=false;

        do {
            System.out.println("enter username");

            String username = scanner.next();
            System.out.println("enter password");
            String password = scanner.next();
            if (Useraname.equals(this.Username) && password.equals(this.Password)) {
                System.out.println("Login successful");
                loggedIn = true;
            } else {
                System.out.println("Invalid username or password");
            }
        }while (loggedIn);
        System.out.println("Welcome" + Username);
    }

    //methods
public boolean checkUsername (String Username) { return.Username.matches("\\" + {5}") && Username.contains("_")
        public boolean checkPasswordComplexity (String Password){
    return Password.length() >= 8
            && Password.matches(".*{A-Z}.*")
            && Password.matches(".*\\d.")
            && Password.matches(".*{^zA-Z0-9}.*")
            && Password.contains("_");
}
            public boolean checkPhoneNumber (String PhoneNumber){
    String regex = "\\+27\\d{9}";
    boolean isValid = PhoneNumber.matches(regex);
    if (isValid) {
        System.out.println("Successfully added");
    }else {
        System.out.println("Incorrectly formatted or does not contain +27 code.");
    }
    return isValid;
    }
}



        






