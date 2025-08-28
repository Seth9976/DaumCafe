package S7;

import kotlin.g;

public abstract class a {
    public static void AutoCloseable$annotations() {
    }

    public static final void closeFinally(AutoCloseable autoCloseable0, Throwable throwable0) {
        if(autoCloseable0 != null) {
            if(throwable0 == null) {
                autoCloseable0.close();
                return;
            }
            try {
                autoCloseable0.close();
            }
            catch(Throwable throwable1) {
                g.addSuppressed(throwable0, throwable1);
            }
        }
    }
}

