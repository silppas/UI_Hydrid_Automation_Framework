package FTH.Utils;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggerUtil {

    // Private constructor prevents object creation.
    private LoggerUtil() {
    }

    // Returns a logger associated with the calling class.
    public static Logger getLogger(Class<?> clazz) {
        return LoggerFactory.getLogger(clazz);
    }
}

