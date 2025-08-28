package androidx.room;

import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.jvm.internal.A;

public final class y0 extends x {
    public final InvalidationTracker b;
    public final WeakReference c;

    public y0(InvalidationTracker invalidationTracker0, x x0) {
        A.checkNotNullParameter(invalidationTracker0, "tracker");
        A.checkNotNullParameter(x0, "delegate");
        super(x0.getTables$room_runtime_release());
        this.b = invalidationTracker0;
        this.c = new WeakReference(x0);
    }

    @Override  // androidx.room.x
    public void onInvalidated(Set set0) {
        A.checkNotNullParameter(set0, "tables");
        x x0 = (x)this.c.get();
        if(x0 == null) {
            this.b.removeObserver(this);
            return;
        }
        x0.onInvalidated(set0);
    }
}

