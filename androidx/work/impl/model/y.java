package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.m0;
import androidx.room.util.c;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public final class Y implements Callable {
    public final m0 b;
    public final p0 c;

    public Y(p0 p00, m0 m00) {
        super();
        this.c = p00;
        this.b = m00;
    }

    @Override
    public Object call() {
        return this.call();
    }

    public List call() {
        List list0;
        Cursor cursor0;
        p0 p00 = this.c;
        p00.a.beginTransaction();
        try {
            cursor0 = c.query(p00.a, this.b, false, null);
        }
        catch(Throwable throwable0) {
            p00.a.endTransaction();
            throw throwable0;
        }
        try {
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                ((ArrayList)list0).add((cursor0.isNull(0) ? null : cursor0.getString(0)));
            }
            p00.a.setTransactionSuccessful();
            goto label_12;
        }
        catch(Throwable throwable1) {
        }
        try {
            cursor0.close();
            throw throwable1;
        label_12:
            cursor0.close();
        }
        catch(Throwable throwable0) {
            p00.a.endTransaction();
            throw throwable0;
        }
        p00.a.endTransaction();
        return list0;
    }

    @Override
    public final void finalize() {
        this.b.release();
    }
}

