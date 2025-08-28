package Lb;

import androidx.room.RoomDatabase;
import androidx.room.coroutines.l;
import androidx.room.util.c;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;

public final class k implements g {
    public static final int $stable;
    public static final j Companion;
    public final RoomDatabase a;
    public final i b;

    static {
        k.Companion = new j(null);
        k.$stable = 8;
    }

    public k(RoomDatabase roomDatabase0) {
        A.checkNotNullParameter(roomDatabase0, "__db");
        super();
        this.a = roomDatabase0;
        this.b = new i();  // 初始化器: Landroidx/room/m;-><init>()V
    }

    @Override  // Lb.g
    public Object deleteByLimitCount(d d0) {
        F9.d d1 = new F9.d(6);
        Object object0 = c.performSuspending(this.a, false, true, d1, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // Lb.g
    public h getItem(long v, String s) {
        A.checkNotNullParameter(s, "postId");
        Lb.h h0 = new Lb.h(v, s);
        return l.createFlow(this.a, false, new String[]{"otableReadUnreadHistory"}, h0);
    }

    @Override  // Lb.g
    public Object insertOrReplace(Lb.l l0, d d0) {
        Bc.c c0 = new Bc.c(4, this, l0);
        return c.performSuspending(this.a, false, true, c0, d0);
    }
}

