package kotlin.io;

import java.io.Closeable;
import kotlin.g;

public abstract class c {
    public static final void closeFinally(Closeable closeable0, Throwable throwable0) {
        if(closeable0 != null) {
            if(throwable0 == null) {
                closeable0.close();
                return;
            }
            try {
                closeable0.close();
            }
            catch(Throwable throwable1) {
                g.addSuppressed(throwable0, throwable1);
            }
        }
    }
}

