package E5;

import android.os.Bundle;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class c {
    public final Bundle a;

    public c() {
        super();
        this.a = new Bundle();
    }

    public final Bundle getBundle() {
        return this.a;
    }

    @f
    public final void param(String s, double f) {
        A.checkNotNullParameter(s, "key");
        this.a.putDouble(s, f);
    }

    @f
    public final void param(String s, long v) {
        A.checkNotNullParameter(s, "key");
        this.a.putLong(s, v);
    }

    @f
    public final void param(String s, Bundle bundle0) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(bundle0, "value");
        this.a.putBundle(s, bundle0);
    }

    @f
    public final void param(String s, String s1) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "value");
        this.a.putString(s, s1);
    }

    @f
    public final void param(String s, Bundle[] arr_bundle) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(arr_bundle, "value");
        this.a.putParcelableArray(s, arr_bundle);
    }
}

