package p1;

import android.os.Bundle;
import androidx.lifecycle.F;
import androidx.lifecycle.P0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import q1.c;

public abstract class b {
    public b() {
        super();
    }

    public abstract void destroyLoader(int arg1);

    @Deprecated
    public abstract void dump(String arg1, FileDescriptor arg2, PrintWriter arg3, String[] arg4);

    public static void enableDebugLogging(boolean z) {
        g.c = z;
    }

    public static b getInstance(F f0) {
        return new g(f0, ((P0)f0).getViewModelStore());
    }

    public abstract c getLoader(int arg1);

    public boolean hasRunningLoaders() {
        return false;
    }

    public abstract c initLoader(int arg1, Bundle arg2, a arg3);

    public abstract void markForRedelivery();

    public abstract c restartLoader(int arg1, Bundle arg2, a arg3);
}

