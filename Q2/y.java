package Q2;

import W2.t;
import android.util.Log;
import com.bumptech.glide.request.e;
import com.google.common.base.z;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

public final class y {
    public final Set a;
    public final HashSet b;
    public boolean c;

    public y() {
        super();
        this.a = Collections.newSetFromMap(new WeakHashMap());
        this.b = new HashSet();
    }

    public boolean clearAndRemove(e e0) {
        if(e0 == null) {
            return true;
        }
        boolean z = this.a.remove(e0);
        if(!this.b.remove(e0) && !z) {
            return false;
        }
        e0.clear();
        return true;
    }

    public void clearRequests() {
        for(Object object0: t.getSnapshot(this.a)) {
            this.clearAndRemove(((e)object0));
        }
        this.b.clear();
    }

    public boolean isPaused() {
        return this.c;
    }

    public void pauseAllRequests() {
        this.c = true;
        for(Object object0: t.getSnapshot(this.a)) {
            e e0 = (e)object0;
            if(e0.isRunning() || e0.isComplete()) {
                e0.clear();
                this.b.add(e0);
            }
        }
    }

    public void pauseRequests() {
        this.c = true;
        for(Object object0: t.getSnapshot(this.a)) {
            e e0 = (e)object0;
            if(e0.isRunning()) {
                e0.pause();
                this.b.add(e0);
            }
        }
    }

    public void restartRequests() {
        for(Object object0: t.getSnapshot(this.a)) {
            e e0 = (e)object0;
            if(!e0.isComplete() && !e0.isCleared()) {
                e0.clear();
                if(this.c) {
                    this.b.add(e0);
                }
                else {
                    e0.begin();
                }
            }
        }
    }

    public void resumeRequests() {
        this.c = false;
        for(Object object0: t.getSnapshot(this.a)) {
            e e0 = (e)object0;
            if(!e0.isComplete() && !e0.isRunning()) {
                e0.begin();
            }
        }
        this.b.clear();
    }

    public void runRequest(e e0) {
        this.a.add(e0);
        if(!this.c) {
            e0.begin();
            return;
        }
        e0.clear();
        if(Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.b.add(e0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append("{numRequests=");
        stringBuilder0.append(this.a.size());
        stringBuilder0.append(", isPaused=");
        return z.l(stringBuilder0, this.c, "}");
    }
}

