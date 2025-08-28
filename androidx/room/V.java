package androidx.room;

import U7.a;
import androidx.room.support.AutoCloser;
import kotlin.L;

public final class v implements a {
    public final int b;
    public final InvalidationTracker c;

    public v(InvalidationTracker invalidationTracker0, int v) {
        this.b = v;
        this.c = invalidationTracker0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                AutoCloser autoCloser0 = this.c.f;
                if(autoCloser0 != null) {
                    autoCloser0.incrementCountAndEnsureDbIsOpen();
                }
                return L.INSTANCE;
            }
            case 1: {
                AutoCloser autoCloser1 = this.c.f;
                if(autoCloser1 != null) {
                    autoCloser1.decrementCountAndScheduleClose();
                }
                return L.INSTANCE;
            }
            default: {
                return !this.c.a.inCompatibilityMode$room_runtime_release() || this.c.a.isOpenInternal();
            }
        }
    }
}

