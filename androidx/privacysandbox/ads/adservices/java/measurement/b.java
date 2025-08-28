package androidx.privacysandbox.ads.adservices.java.measurement;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import com.google.common.util.concurrent.l1;
import x1.h;
import x1.j;

public abstract class b {
    public static final a Companion;

    static {
        b.Companion = new a(null);
    }

    public b() {
        super();
    }

    public abstract l1 deleteRegistrationsAsync(x1.b arg1);

    public static final b from(Context context0) {
        return b.Companion.from(context0);
    }

    public abstract l1 getMeasurementApiStatusAsync();

    public abstract l1 registerSourceAsync(Uri arg1, InputEvent arg2);

    public abstract l1 registerTriggerAsync(Uri arg1);

    public abstract l1 registerWebSourceAsync(h arg1);

    public abstract l1 registerWebTriggerAsync(j arg1);
}

