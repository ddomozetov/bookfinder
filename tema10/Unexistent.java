package tema10;

public class Unexistent extends Exception{
    @Override
    public String getMessage(){ //даваме му съобщение което да показва при извикване
        return ("There is no book like this!!");
    }
}
