package exception;

public class GecersizSecimException extends IllegalArgumentException {

    public GecersizSecimException() {
        super("Geçersiz stil seçimi yaptınız!");
    }
}
