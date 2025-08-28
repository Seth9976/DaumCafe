package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.m0;
import androidx.room.util.c;
import java.util.concurrent.Callable;
import jeb.synthetic.TWR;

public final class h implements Callable {
    public final m0 b;
    public final i c;

    public h(i i0, m0 m00) {
        super();
        this.c = i0;
        this.b = m00;
    }

    public Long call() {
        Long long0 = null;
        Cursor cursor0 = c.query(this.c.a, this.b, false, null);
        try {
            if(cursor0.moveToFirst() && !cursor0.isNull(0)) {
                long0 = cursor0.getLong(0);
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return long0;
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

