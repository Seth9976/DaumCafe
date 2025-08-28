package be;

import B.e;
import androidx.compose.animation.j0;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.A;

public abstract class b {
    public static final void access$log(a a0, f f0, String s) {
        Logger logger0 = k.Companion.getLogger();
        String s1 = String.format("%-22s", Arrays.copyOf(new Object[]{s}, 1));
        A.checkNotNullExpressionValue(s1, "format(format, *args)");
        logger0.fine(f0.getName$okhttp() + ' ' + s1 + ": " + a0.getName());
    }

    public static final String formatDuration(long v) {
        if(Long.compare(v, -999500000L) <= 0) {
            return j0.n(1, "%6s", "format(format, *args)", new Object[]{e.n((v - 500000000L) / 1000000000L, " s ", new StringBuilder())});
        }
        if(Long.compare(v, 0xFFFFFFFFFFF0BFB4L) <= 0) {
            return j0.n(1, "%6s", "format(format, *args)", new Object[]{e.n((v - 500000L) / 1000000L, " ms", new StringBuilder())});
        }
        if(Long.compare(v, 0L) <= 0) {
            return j0.n(1, "%6s", "format(format, *args)", new Object[]{e.n((v - 500L) / 1000L, " µs", new StringBuilder())});
        }
        if(v < 0xF404CL) {
            return j0.n(1, "%6s", "format(format, *args)", new Object[]{e.n((v + 500L) / 1000L, " µs", new StringBuilder())});
        }
        return v >= 999500000L ? j0.n(1, "%6s", "format(format, *args)", new Object[]{e.n((v + 500000000L) / 1000000000L, " s ", new StringBuilder())}) : j0.n(1, "%6s", "format(format, *args)", new Object[]{e.n((v + 500000L) / 1000000L, " ms", new StringBuilder())});
    }

    public static final Object logElapsed(a a0, f f0, U7.a a1) {
        Object object0;
        long v;
        A.checkNotNullParameter(a0, "task");
        A.checkNotNullParameter(f0, "queue");
        A.checkNotNullParameter(a1, "block");
        boolean z = k.Companion.getLogger().isLoggable(Level.FINE);
        if(z) {
            v = ((i)f0.getTaskRunner$okhttp().getBackend()).nanoTime();
            b.access$log(a0, f0, "starting");
        }
        else {
            v = -1L;
        }
        try {
            object0 = a1.invoke();
        }
        catch(Throwable throwable0) {
            if(z) {
                b.access$log(a0, f0, "failed a run in " + b.formatDuration(((i)f0.getTaskRunner$okhttp().getBackend()).nanoTime() - v));
            }
            throw throwable0;
        }
        if(z) {
            b.access$log(a0, f0, "finished run in " + b.formatDuration(((i)f0.getTaskRunner$okhttp().getBackend()).nanoTime() - v));
        }
        return object0;
    }

    public static final void taskLog(a a0, f f0, U7.a a1) {
        A.checkNotNullParameter(a0, "task");
        A.checkNotNullParameter(f0, "queue");
        A.checkNotNullParameter(a1, "messageBlock");
        if(k.Companion.getLogger().isLoggable(Level.FINE)) {
            b.access$log(a0, f0, ((String)a1.invoke()));
        }
    }
}

