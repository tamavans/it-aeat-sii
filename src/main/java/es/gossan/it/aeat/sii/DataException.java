package es.gossan.it.aeat.sii;

public class DataException extends Exception {

    /**
     * 
     */
    private static final long serialVersionUID = 2511913590235088320L;

    public DataException(String message, Exception ex) {
        super(message, ex);
    }
}
