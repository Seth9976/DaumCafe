package he;

import java.util.logging.Level;
import java.util.logging.LogRecord;

public abstract class g {
    public static final int access$getAndroidLevel(LogRecord logRecord0) {
        int v = logRecord0.getLevel().intValue();
        Level level0 = Level.INFO;
        if(v > level0.intValue()) {
            return 5;
        }
        return logRecord0.getLevel().intValue() == level0.intValue() ? 4 : 3;
    }
}

