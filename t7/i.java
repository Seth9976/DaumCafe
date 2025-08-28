package t7;

import android.database.Cursor;
import androidx.room.m0;
import androidx.room.util.b;
import androidx.room.util.c;
import java.util.concurrent.Callable;

public final class i implements Callable {
    public final m0 a;
    public final l b;

    public i(l l0, m0 m00) {
        this.b = l0;
        this.a = m00;
        super();
    }

    @Override
    public final Object call() {
        Object object0 = null;
        Cursor cursor0 = c.query(this.b.a, this.a, false, null);
        try {
            int v = b.getColumnIndexOrThrow(cursor0, "id");
            int v1 = b.getColumnIndexOrThrow(cursor0, "uri");
            int v2 = b.getColumnIndexOrThrow(cursor0, "step");
            int v3 = b.getColumnIndexOrThrow(cursor0, "lastUpdatedTime");
            int v4 = b.getColumnIndexOrThrow(cursor0, "json");
            if(cursor0.moveToFirst()) {
                object0 = new m(cursor0.getLong(v), cursor0.getString(v1), cursor0.getInt(v2), cursor0.getLong(v3), cursor0.getString(v4));
            }
        }
        catch(Throwable throwable0) {
            cursor0.close();
            this.a.release();
            throw throwable0;
        }
        cursor0.close();
        this.a.release();
        return object0;
    }
}

