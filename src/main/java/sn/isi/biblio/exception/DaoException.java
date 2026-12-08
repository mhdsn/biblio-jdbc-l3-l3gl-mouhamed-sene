package sn.isi.biblio.exception;
 // Une exception unchecked herite de RuntimeException
public class DaoException extends RuntimeException{
    public  DaoException(String message) {
        super(message);
    }
    public DaoException (String message, Throwable cause){
        super(message, cause);
    }
}
