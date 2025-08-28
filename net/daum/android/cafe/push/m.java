package net.daum.android.cafe.push;

import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.push.PushGroup;

public final class m {
    public static final int $stable = 8;
    public final h a;

    public m(h h0) {
        A.checkNotNullParameter(h0, "dataDao");
        super();
        this.a = h0;
    }

    public final int getAllCount() {
        return ((l)this.a).getAllCount();
    }

    public final List getAllNotificationId(int v) {
        l l0 = (l)this.a;
        return v == 0 ? l0.getAll() : l0.getAll(v);
    }

    public static List getAllNotificationId$default(m m0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        return m0.getAllNotificationId(v);
    }

    public final int getCount(int v) {
        return ((l)this.a).getCount(v);
    }

    public final f getLastItem() {
        return ((l)this.a).getLast();
    }

    public final List getNotificationIdsGroupIs(PushGroup pushGroup0) {
        A.checkNotNullParameter(pushGroup0, "pushGroup");
        return ((l)this.a).getGroup(pushGroup0);
    }

    public final Object insert(f f0, d d0) {
        Object object0 = ((l)this.a).insert(f0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object remove(int v, d d0) {
        Object object0 = ((l)this.a).delete(v, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object remove(PushGroup pushGroup0, d d0) {
        Object object0 = ((l)this.a).delete(pushGroup0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object removeAll(d d0) {
        Object object0 = ((l)this.a).deleteAll(d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final int removeOlderThan(int v) {
        return ((l)this.a).removePrev(v);
    }
}

