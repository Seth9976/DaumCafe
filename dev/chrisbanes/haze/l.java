package dev.chrisbanes.haze;

import U7.a;
import androidx.compose.ui.graphics.B;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.r;
import androidx.core.util.i;
import kotlin.jvm.internal.A;

public abstract class l {
    public static final U0 acquireOrCreate(i i0) {
        A.checkNotNullParameter(i0, "<this>");
        Object object0 = i0.acquire();
        if(object0 == null) {
            object0 = B.Path();
        }
        return (U0)object0;
    }

    public static final Object acquireOrCreate(i i0, a a0) {
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(a0, "block");
        Object object0 = i0.acquire();
        return object0 == null ? a0.invoke() : object0;
    }

    public static final void releasePath(i i0, U0 u00) {
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(u00, "path");
        ((r)u00).rewind();
        i0.release(((r)u00));
    }

    public static final void usePath(i i0, U7.l l0) {
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(l0, "block");
        U0 u00 = l.acquireOrCreate(i0);
        try {
            l0.invoke(u00);
        }
        catch(Throwable throwable0) {
            l.releasePath(i0, u00);
            throw throwable0;
        }
        l.releasePath(i0, u00);
    }
}

