package tema10;

public class ISBN_Exception extends Exception{
    @Override
    public String getMessage(){ //даваме му съобщение което да показва при извикване
        return ("\nbook with same ISBN alredy exists and is not added !");
    }
}
