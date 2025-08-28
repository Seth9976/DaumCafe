package ia;

import android.content.Context;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import kotlin.jvm.internal.A;

public final class i implements C {
    public static final int $stable = 8;
    public final Context b;

    public i(Context context0) {
        A.checkNotNullParameter(context0, "applicationContext");
        super();
        this.b = context0;
    }

    public final Context getApplicationContext() {
        return this.b;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(lifecycle$Event0 == Lifecycle.Event.ON_START) {
            k.INSTANCE.checkAndShowLockScreen(this.b);
        }
    }
}

