package jsp.springfoodorder.exception;

public class NoDataFoundException extends RuntimeException {

    private String message;

    public NoDataFoundException(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}