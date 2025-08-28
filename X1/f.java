package x1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import kotlin.coroutines.d;

public abstract class f {
    public static final e Companion = null;
    public static final int MEASUREMENT_API_STATE_DISABLED = 0;
    public static final int MEASUREMENT_API_STATE_ENABLED = 1;

    static {
        f.Companion = new e(null);
    }

    public f() {
        super();
    }

    public abstract Object deleteRegistrations(b arg1, d arg2);

    public abstract Object getMeasurementApiStatus(d arg1);

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    public static final f obtain(Context context0) {
        return f.Companion.obtain(context0);
    }

    public abstract Object registerSource(Uri arg1, InputEvent arg2, d arg3);

    public abstract Object registerTrigger(Uri arg1, d arg2);

    public abstract Object registerWebSource(h arg1, d arg2);

    public abstract Object registerWebTrigger(j arg1, d arg2);
}

