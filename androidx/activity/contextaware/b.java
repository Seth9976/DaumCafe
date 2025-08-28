package androidx.activity.contextaware;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.A;

public final class b {
    public final CopyOnWriteArraySet a;
    public volatile Context b;

    public b() {
        super();
        this.a = new CopyOnWriteArraySet();
    }

    public final void addOnContextAvailableListener(d d0) {
        A.checkNotNullParameter(d0, "listener");
        Context context0 = this.b;
        if(context0 != null) {
            d0.onContextAvailable(context0);
        }
        this.a.add(d0);
    }

    public final void clearAvailableContext() {
        this.b = null;
    }

    public final void dispatchOnContextAvailable(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this.b = context0;
        for(Object object0: this.a) {
            ((d)object0).onContextAvailable(context0);
        }
    }

    public final Context peekAvailableContext() {
        return this.b;
    }

    public final void removeOnContextAvailableListener(d d0) {
        A.checkNotNullParameter(d0, "listener");
        this.a.remove(d0);
    }
}

