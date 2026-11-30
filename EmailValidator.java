public class EmailValidator {

    public boolean isValidEmail(String email) {

        if (email == null || email.isEmpty() || email.contains(" ")) {
            return false;
        }

        int at = email.indexOf("@");
        int dot = email.lastIndexOf(".");

        if (at <= 0 || dot <= at + 1 || dot == email.length() - 1) {
            return false;
        }

        return true;
    }
}