package Lb;

import androidx.room.RoomDatabase;
import androidx.room.coroutines.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;

public final class e implements a {
    public static final int $stable;
    public static final d Companion;
    public final RoomDatabase a;
    public final c b;

    static {
        e.Companion = new d(null);
        e.$stable = 8;
    }

    public e(RoomDatabase roomDatabase0) {
        A.checkNotNullParameter(roomDatabase0, "__db");
        super();
        this.a = roomDatabase0;
        this.b = new c();  // 初始化器: Landroidx/room/m;-><init>()V
    }

    @Override  // Lb.a
    public Object deleteByLimitCount(kotlin.coroutines.d d0) {
        F9.d d1 = new F9.d(5);
        Object object0 = androidx.room.util.c.performSuspending(this.a, false, true, d1, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // Lb.a
    public h getItem(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        b b0 = new b(s, s1, s2, 0);
        return l.createFlow(this.a, false, new String[]{"cafeReadUnreadHistory"}, b0);
    }

    @Override  // Lb.a
    public Object insertOrReplace(f f0, kotlin.coroutines.d d0) {
        Bc.c c0 = new Bc.c(3, this, f0);
        return androidx.room.util.c.performSuspending(this.a, false, true, c0, d0);
    }
}

