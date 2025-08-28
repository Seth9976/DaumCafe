package n3;

import android.database.Cursor;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped.Reason;

public final class o implements p {
    public final int b;
    public final r c;

    public o(r r0, int v) {
        this.b = v;
        this.c = r0;
        super();
    }

    @Override  // n3.p
    public final Object apply(Object object0) {
        if(this.b != 0) {
            r r0 = this.c;
            r0.getClass();
            while(((Cursor)object0).moveToNext()) {
                int v = ((Cursor)object0).getInt(0);
                String s = ((Cursor)object0).getString(1);
                r0.recordLogEventDropped(((long)v), LogEventDropped.Reason.MESSAGE_TOO_OLD, s);
            }
            return null;
        }
        r r1 = this.c;
        r1.getClass();
        while(((Cursor)object0).moveToNext()) {
            int v1 = ((Cursor)object0).getInt(0);
            String s1 = ((Cursor)object0).getString(1);
            r1.recordLogEventDropped(((long)v1), LogEventDropped.Reason.MAX_RETRIES_REACHED, s1);
        }
        return null;
    }
}

