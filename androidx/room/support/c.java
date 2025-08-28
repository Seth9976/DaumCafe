package androidx.room.support;

import B.e;
import B1.b;
import C1.d;
import U7.l;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.ui.layout.r0;
import androidx.room.util.i;
import java.util.ArrayList;
import jeb.synthetic.TWR;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.push.NotificationController;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.g;

public final class c implements l {
    public final int b;
    public final int c;

    public c(int v, int v1) {
        this.b = v1;
        this.c = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        int v1;
        Object object1;
        int v;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((d)object0), "db");
                ((d)object0).setMaxSqlCacheSize(this.c);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((d)object0), "db");
                ((d)object0).setVersion(this.c);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((d)object0), "db");
                return Boolean.valueOf(((d)object0).needUpgrade(this.c));
            }
            case 3: {
                ((Integer)object0).intValue();
                throw new IndexOutOfBoundsException(e.r(new StringBuilder("Collection doesn\'t contain element at index "), this.c, '.'));
            }
            case 4: {
                ((Integer)object0).intValue();
                throw new IndexOutOfBoundsException(e.r(new StringBuilder("Sequence doesn\'t contain element at index "), this.c, '.'));
            }
            case 5: {
                String s = ((Board)object0).getReadPerm();
                A.checkNotNullExpressionValue(s, "getReadPerm(...)");
                return Integer.parseInt(s) <= this.c ? false : true;
            }
            case 6: {
                Throwable throwable0 = (Throwable)object0;
                NotificationController notificationController0 = NotificationController.INSTANCE;
                notificationController0.getClass();
                if(NotificationController.o().getAllCount() == 0 && this.c != 0x457) {
                    notificationController0.cancel(0x457);
                    return L.INSTANCE;
                }
                if(NotificationController.o().getAllCount() > 0) {
                    NotificationController.s(0x457, NotificationController.q());
                }
                return L.INSTANCE;
            }
            case 7: {
                b b0 = (b)object0;
                A.checkNotNullParameter(b0, "_connection");
                B1.d d0 = b0.prepare("DELETE FROM notificationData WHERE mId in(SELECT mID FROM notificationdata order by mId DESC limit -1 offset ?)");
                try {
                    d0.bindLong(1, ((long)this.c));
                    d0.step();
                    v = i.getTotalChangedRows(b0);
                }
                catch(Throwable throwable1) {
                    TWR.safeClose$NT(d0, throwable1);
                    throw throwable1;
                }
                d0.close();
                return v;
            }
            case 8: {
                A.checkNotNullParameter(((b)object0), "_connection");
                B1.d d1 = ((b)object0).prepare("SELECT DISTINCT notificationId  FROM notificationData order by mId DESC limit ?");
                try {
                    d1.bindLong(1, ((long)this.c));
                    object1 = new ArrayList();
                    while(d1.step()) {
                        ((ArrayList)object1).add(((int)d1.getLong(0)));
                    }
                }
                catch(Throwable throwable2) {
                    TWR.safeClose$NT(d1, throwable2);
                    throw throwable2;
                }
                d1.close();
                return object1;
            }
            case 9: {
                A.checkNotNullParameter(((b)object0), "_connection");
                B1.d d2 = ((b)object0).prepare("SELECT count(mId) FROM notificationData WHERE notificationId is ? ");
                try {
                    d2.bindLong(1, ((long)this.c));
                    v1 = 0;
                    if(d2.step()) {
                        v1 = (int)d2.getLong(0);
                    }
                }
                catch(Throwable throwable3) {
                    TWR.safeClose$NT(d2, throwable3);
                    throw throwable3;
                }
                d2.close();
                return v1;
            }
            case 10: {
                A.checkNotNullParameter(((b)object0), "_connection");
                B1.d d3 = ((b)object0).prepare("DELETE FROM notificationData WHERE notificationId is ?");
                try {
                    d3.bindLong(1, ((long)this.c));
                    d3.step();
                }
                catch(Throwable throwable4) {
                    TWR.safeClose$NT(d3, throwable4);
                    throw throwable4;
                }
                d3.close();
                return L.INSTANCE;
            }
            case 11: {
                A.checkNotNullParameter(((LazyGridScope)object0), "$this$HomeQuickIconVerticalGrid");
                LazyGridScope.items$default(((LazyGridScope)object0), this.c, null, null, null, g.d, 14, null);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((r0)object0), "it");
                return this.c;
            }
        }
    }
}

