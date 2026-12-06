package in.YashPratapStrikes.CrudSpringBootDemo11.exception;

public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message){
        super(message);
    }
}
