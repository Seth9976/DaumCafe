package kotlinx.coroutines.internal;

import kotlin.r;

public abstract class p {
    static {
        try {
            Class.forName("android.os.Build");
        }
        catch(Throwable throwable0) {
            r.createFailure(throwable0);
        }
    }

    public static final boolean getANDROID_DETECTED() [...] // Inlined contents
}

