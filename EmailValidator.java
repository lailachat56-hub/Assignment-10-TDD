public class EmailValidator {

    public boolean isValidEmail(String email) {

        if (email == null || email.isEmpty()) {
            return false;
        }

        if (email.contains(" ")) {
            return false;
        }

        int at = email.indexOf("@");
        int dot = email.lastIndexOf(".");

        if (at <= 0) {
            return false;
        }

        if (dot <= at + 1) {
            return false;
        }

        if (dot == email.length() - 1) {
            return false;
        }

        return true;
    }
}