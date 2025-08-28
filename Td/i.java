package td;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.s;

public abstract class i {
    public static final int $stable;
    public static final c Companion;
    public final Uri a;

    static {
        i.Companion = new c(null);
        i.$stable = 8;
    }

    public i(Uri uri0, s s0) {
        super();
        this.a = uri0;
    }

    public final Uri getUri() {
        return this.a;
    }

    public abstract void launch(Context arg1);
}

