package Z;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.collection.Q;

public final class i {
    public static final int $stable = 8;
    public final Q a;

    public i() {
        super();
        this.a = new Q(0, 1, null);
    }

    public final void clear() {
        __monitor_enter(this);
        try {
            this.a.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final TypedValue resolveResourcePath(Resources resources0, int v) {
        TypedValue typedValue0;
        __monitor_enter(this);
        try {
            typedValue0 = (TypedValue)this.a.get(v);
            if(typedValue0 == null) {
                typedValue0 = new TypedValue();
                resources0.getValue(v, typedValue0, true);
                this.a.put(v, typedValue0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return typedValue0;
    }
}

