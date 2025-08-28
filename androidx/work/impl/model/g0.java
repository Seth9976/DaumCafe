package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.m0;
import androidx.room.util.c;
import java.util.concurrent.Callable;
import jeb.synthetic.TWR;

public final class g0 implements Callable {
    public final m0 b;
    public final p0 c;

    public g0(p0 p00, m0 m00) {
        super();
        this.c = p00;
        this.b = m00;
    }

    public Long call() {
        long v;
        Cursor cursor0 = c.query(this.c.a, this.b, false, null);
        try {
            v = cursor0.moveToFirst() ? cursor0.getLong(0) : 0L;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return v;
    }

    @Override
    public Object call() {
        return this.call();
    }

    @Override
    public final void finalize() {
        this.b.release();
    }
}

