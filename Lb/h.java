package Lb;

import B1.b;
import B1.d;
import U7.l;
import androidx.room.util.i;
import androidx.room.util.j;
import java.time.OffsetDateTime;
import jeb.synthetic.TWR;
import kotlin.jvm.internal.A;

public final class h implements l {
    public final int b;
    public final String c;
    public final long d;

    public h(long v, String s) {
        this.b = 0;
        super();
        this.d = v;
        this.c = s;
    }

    public h(String s, long v) {
        this.b = 1;
        super();
        this.c = s;
        this.d = v;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1;
        int v;
        if(this.b != 0) {
            b b0 = (b)object0;
            A.checkNotNullParameter(b0, "_connection");
            d d0 = b0.prepare("DELETE FROM visitLog where userId = ? AND autoId <= ?");
            try {
                d0.bindText(1, this.c);
                d0.bindLong(2, this.d);
                d0.step();
                v = i.getTotalChangedRows(b0);
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(d0, throwable0);
                throw throwable0;
            }
            d0.close();
            return v;
        }
        A.checkNotNullParameter(((b)object0), "_connection");
        d d1 = ((b)object0).prepare("SELECT * FROM otableReadUnreadHistory WHERE tableId = ? AND postId = ?");
        try {
            d1.bindLong(1, this.d);
            d1.bindText(2, this.c);
            int v1 = j.getColumnIndexOrThrow(d1, "autoId");
            int v2 = j.getColumnIndexOrThrow(d1, "tableId");
            int v3 = j.getColumnIndexOrThrow(d1, "postId");
            int v4 = j.getColumnIndexOrThrow(d1, "updateDate");
            int v5 = j.getColumnIndexOrThrow(d1, "postReadDate");
            int v6 = j.getColumnIndexOrThrow(d1, "latestReadCommentId");
            object1 = null;
            if(d1.step()) {
                Long long0 = d1.isNull(v1) ? null : d1.getLong(v1);
                long v7 = d1.getLong(v2);
                String s = d1.getText(v3);
                String s1 = d1.isNull(v4) ? null : d1.getText(v4);
                Jb.b b1 = Jb.b.INSTANCE;
                OffsetDateTime offsetDateTime0 = b1.toDateTime(s1);
                if(offsetDateTime0 == null) {
                    throw new IllegalStateException("Expected NON-NULL \'java.time.OffsetDateTime\', but it was NULL.");
                }
                if(!d1.isNull(v5)) {
                    object1 = d1.getText(v5);
                }
                object1 = new Lb.l(long0, v7, s, offsetDateTime0, b1.toDateTime(((String)object1)), d1.getText(v6));
            }
        }
        catch(Throwable throwable1) {
            TWR.safeClose$NT(d1, throwable1);
            throw throwable1;
        }
        d1.close();
        return object1;
    }
}

