package o7;

import j7.a;
import j7.c;
import java.util.HashSet;
import java.util.Iterator;
import m7.b;

public final class k implements a, c {
    public final HashSet a;
    public boolean b;

    public k() {
        super();
        this.a = new HashSet();
        this.b = false;
    }

    @Override  // j7.a, j7.c
    public void addOnClearedListener(dagger.hilt.android.lifecycle.a a0) {
        b.ensureMainThread();
        if(this.b) {
            throw new IllegalStateException("There was a race between the call to add/remove an OnClearedListener and onCleared(). This can happen when posting to the Main thread from a background thread, which is not supported.");
        }
        this.a.add(a0);
    }

    public void dispatchOnCleared() {
        b.ensureMainThread();
        this.b = true;
        Iterator iterator0 = this.a.iterator();
        if(!iterator0.hasNext()) {
            return;
        }
        Object object0 = iterator0.next();
        object0.getClass();
        throw new ClassCastException();
    }

    @Override  // j7.a, j7.c
    public void removeOnClearedListener(dagger.hilt.android.lifecycle.a a0) {
        b.ensureMainThread();
        if(this.b) {
            throw new IllegalStateException("There was a race between the call to add/remove an OnClearedListener and onCleared(). This can happen when posting to the Main thread from a background thread, which is not supported.");
        }
        this.a.remove(a0);
    }
}

