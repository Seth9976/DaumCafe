package s0;

import android.app.Activity;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.Display;
import u0.o;

public abstract class e {
    public static Display a(ContextWrapper contextWrapper0) {
        return contextWrapper0.getDisplay();
    }

    public static void b(Activity activity0, o o0, Bundle bundle0) {
        activity0.setLocusContext((o0 == null ? null : o0.toLocusId()), bundle0);
    }
}

