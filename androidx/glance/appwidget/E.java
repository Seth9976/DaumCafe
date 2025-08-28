package androidx.glance.appwidget;

import android.widget.RemoteViews;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.i;

public final class e implements i {
    public final i b;

    public e(i i0) {
        super();
        this.b = i0;
    }

    public final Object emit(RemoteViews remoteViews0, d d0) {
        Object object0 = this.b.emit(remoteViews0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((RemoteViews)object0), d0);
    }
}

