package in.YashPratapStrikes.CrudSpringBootDemo11.exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String message){
        super(message);
    }
}
