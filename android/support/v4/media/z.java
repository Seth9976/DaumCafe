package android.support.v4.media;

import android.os.Binder;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.List;

public abstract class z {
    public final y a;
    public final Binder b;
    public WeakReference c;

    public z() {
        super();
        this.b = new Binder();
        this.a = new y(this);
    }

    public void onChildrenLoaded(String s, List list0) {
    }

    public void onChildrenLoaded(String s, List list0, Bundle bundle0) {
    }

    public void onError(String s) {
    }

    public void onError(String s, Bundle bundle0) {
    }
}

