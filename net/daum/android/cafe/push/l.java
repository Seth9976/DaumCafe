package net.daum.android.cafe.push;

import androidx.room.RoomDatabase;
import androidx.room.support.c;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.o;
import net.daum.android.cafe.model.push.PushGroup;

public final class l implements h {
    public static final int $stable;
    public static final k Companion;
    public final RoomDatabase a;
    public final j b;
    public final g c;

    static {
        l.Companion = new k(null);
        l.$stable = 8;
    }

    public l(RoomDatabase roomDatabase0) {
        A.checkNotNullParameter(roomDatabase0, "__db");
        super();
        this.c = new g();
        this.a = roomDatabase0;
        this.b = new j(this);
    }

    public static final g access$get__notificationDataConverters$p(l l0) {
        return l0.c;
    }

    @Override  // net.daum.android.cafe.push.h
    public Object delete(int v, d d0) {
        c c0 = new c(v, 10);
        Object object0 = androidx.room.util.c.performSuspending(this.a, false, true, c0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.push.h
    public Object delete(PushGroup pushGroup0, d d0) {
        i i0 = new i(this, pushGroup0, 0);
        Object object0 = androidx.room.util.c.performSuspending(this.a, false, true, i0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.push.h
    public Object deleteAll(d d0) {
        o o0 = new o(16);
        Object object0 = androidx.room.util.c.performSuspending(this.a, false, true, o0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.push.h
    public List getAll() {
        o o0 = new o(18);
        return (List)androidx.room.util.c.performBlocking(this.a, true, false, o0);
    }

    @Override  // net.daum.android.cafe.push.h
    public List getAll(int v) {
        c c0 = new c(v, 8);
        return (List)androidx.room.util.c.performBlocking(this.a, true, false, c0);
    }

    @Override  // net.daum.android.cafe.push.h
    public int getAllCount() {
        o o0 = new o(17);
        return ((Number)androidx.room.util.c.performBlocking(this.a, true, false, o0)).intValue();
    }

    @Override  // net.daum.android.cafe.push.h
    public int getCount(int v) {
        c c0 = new c(v, 9);
        return ((Number)androidx.room.util.c.performBlocking(this.a, true, false, c0)).intValue();
    }

    @Override  // net.daum.android.cafe.push.h
    public List getGroup(PushGroup pushGroup0) {
        A.checkNotNullParameter(pushGroup0, "pushGroup");
        i i0 = new i(this, pushGroup0, 1);
        return (List)androidx.room.util.c.performBlocking(this.a, true, false, i0);
    }

    @Override  // net.daum.android.cafe.push.h
    public f getLast() {
        net.daum.android.cafe.activity.cafe.home.tabs.recent.o o0 = new net.daum.android.cafe.activity.cafe.home.tabs.recent.o(this, 25);
        return (f)androidx.room.util.c.performBlocking(this.a, true, false, o0);
    }

    @Override  // net.daum.android.cafe.push.h
    public Object insert(f f0, d d0) {
        net.daum.android.cafe.activity.setting.keyword.j j0 = new net.daum.android.cafe.activity.setting.keyword.j(4, this, f0);
        Object object0 = androidx.room.util.c.performSuspending(this.a, false, true, j0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.push.h
    public int removePrev(int v) {
        c c0 = new c(v, 7);
        return ((Number)androidx.room.util.c.performBlocking(this.a, false, true, c0)).intValue();
    }
}

