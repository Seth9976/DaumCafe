package androidx.room.util;

import B1.b;
import B1.d;
import S7.a;
import kotlin.jvm.internal.A;

public abstract class i {
    public static final long getLastInsertedRowId(b b0) {
        long v;
        A.checkNotNullParameter(b0, "connection");
        if(i.getTotalChangedRows(b0) == 0) {
            return -1L;
        }
        d d0 = b0.prepare("SELECT last_insert_rowid()");
        try {
            d0.step();
            v = d0.getLong(0);
        }
        catch(Throwable throwable0) {
            a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        a.closeFinally(d0, null);
        return v;
    }

    public static final int getTotalChangedRows(b b0) {
        long v;
        A.checkNotNullParameter(b0, "connection");
        d d0 = b0.prepare("SELECT changes()");
        try {
            d0.step();
            v = d0.getLong(0);
        }
        catch(Throwable throwable0) {
            a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        a.closeFinally(d0, null);
        return (int)v;
    }
}

