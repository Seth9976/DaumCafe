package p1;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.A0;
import androidx.lifecycle.F;
import androidx.lifecycle.N0;
import androidx.lifecycle.O0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import q1.c;

public final class g extends b {
    public final F a;
    public final f b;
    public static boolean c = false;

    public g(F f0, O0 o00) {
        super();
        this.a = f0;
        this.b = (f)new N0(o00, f.g).get(f.class);
    }

    public final c a(int v, Bundle bundle0, c c0) {
        f f0;
        try {
            f0 = this.b;
            f0.f = true;
            throw null;
        }
        catch(Throwable throwable0) {
            f0.f = false;
            throw throwable0;
        }
    }

    @Override  // p1.b
    public void destroyLoader(int v) {
        f f0 = this.b;
        if(f0.f) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if(Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
        if(g.c) {
            Log.v("LoaderManager", "destroyLoader in " + this + " of " + v);
        }
        p1.c c0 = (p1.c)f0.e.get(v);
    }

    @Override  // p1.b
    @Deprecated
    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        this.b.dump(s, fileDescriptor0, printWriter0, arr_s);
    }

    @Override  // p1.b
    public c getLoader(int v) {
        f f0 = this.b;
        if(f0.f) {
            throw new IllegalStateException("Called while creating a loader");
        }
        p1.c c0 = (p1.c)f0.e.get(v);
        return null;
    }

    @Override  // p1.b
    public boolean hasRunningLoaders() {
        A0 a00 = this.b.e;
        int v = a00.size();
        for(int v1 = 0; v1 < v; ++v1) {
            p1.c c0 = (p1.c)a00.valueAt(v1);
            if(c0.hasActiveObservers() && c0.a != null) {
                return true;
            }
        }
        return false;
    }

    @Override  // p1.b
    public c initLoader(int v, Bundle bundle0, a a0) {
        f f0 = this.b;
        if(f0.f) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if(Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        p1.c c0 = (p1.c)f0.e.get(v);
        if(g.c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle0);
        }
        this.a(v, bundle0, null);
        throw null;
    }

    @Override  // p1.b
    public void markForRedelivery() {
        A0 a00 = this.b.e;
        int v = a00.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((p1.c)a00.valueAt(v1)).d();
        }
    }

    @Override  // p1.b
    public c restartLoader(int v, Bundle bundle0, a a0) {
        f f0 = this.b;
        if(f0.f) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if(Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
        if(g.c) {
            Log.v("LoaderManager", "restartLoader in " + this + ": args=" + bundle0);
        }
        p1.c c0 = (p1.c)f0.e.get(v);
        this.a(v, bundle0, null);
        throw null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(0x80);
        stringBuilder0.append("LoaderManager{");
        stringBuilder0.append(Integer.toHexString(System.identityHashCode(this)));
        stringBuilder0.append(" in ");
        androidx.core.util.b.buildShortClassTag(this.a, stringBuilder0);
        stringBuilder0.append("}}");
        return stringBuilder0.toString();
    }
}

