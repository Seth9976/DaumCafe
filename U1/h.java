package U1;

import Bd.e;
import X1.b;
import X1.d;
import android.content.Context;
import androidx.work.impl.constraints.a;
import androidx.work.impl.constraints.controllers.c;
import androidx.work.z;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class h {
    public final b a;
    public final Context b;
    public final Object c;
    public final LinkedHashSet d;
    public Object e;

    public h(Context context0, b b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "taskExecutor");
        super();
        this.a = b0;
        Context context1 = context0.getApplicationContext();
        A.checkNotNullExpressionValue(context1, "context.applicationContext");
        this.b = context1;
        this.c = new Object();
        this.d = new LinkedHashSet();
    }

    public final void addListener(a a0) {
        A.checkNotNullParameter(a0, "listener");
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            if(this.d.add(a0)) {
                if(this.d.size() == 1) {
                    this.e = this.readSystemState();
                    z.get().debug(i.access$getTAG$p(), this.getClass().getSimpleName() + ": initial state = " + this.e);
                    this.startTracking();
                }
                ((c)a0).onConstraintChanged(this.e);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final Object getState() {
        return this.e == null ? this.readSystemState() : this.e;
    }

    public abstract Object readSystemState();

    public final void removeListener(a a0) {
        A.checkNotNullParameter(a0, "listener");
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            if(this.d.remove(a0) && this.d.isEmpty()) {
                this.stopTracking();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void setState(Object object0) {
        Object object1 = this.c;
        __monitor_enter(object1);
        try {
            if(this.e == null || !A.areEqual(this.e, object0)) {
                this.e = object0;
                List list0 = s0.toList(this.d);
                ((d)this.a).getMainThreadExecutor().execute(new e(8, list0, this));
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
    label_10:
        __monitor_exit(object1);
        return;
    label_12:
        __monitor_exit(object1);
    }

    public abstract void startTracking();

    public abstract void stopTracking();
}

