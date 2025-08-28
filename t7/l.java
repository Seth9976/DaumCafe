package t7;

import androidx.room.RoomDatabase;
import androidx.room.Z;
import androidx.room.i;
import com.kakao.kandinsky.history.HistoryDatabase;
import e.r;
import e.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import net.daum.android.cafe.activity.setting.keyword.j;

public final class l implements b {
    public final RoomDatabase a;
    public final c b;
    public final d c;
    public final e d;

    public l(HistoryDatabase historyDatabase0) {
        super();
        this.a = historyDatabase0;
        this.b = new c(historyDatabase0);
        this.c = new d(historyDatabase0);
        this.d = new e(historyDatabase0);
    }

    public final Object a(ArrayList arrayList0, r r0) {
        k k0 = new k(this, arrayList0, 0);
        return Z.withTransaction(this.a, k0, r0);
    }

    public final Object a(ArrayList arrayList0, kotlin.coroutines.d d0) {
        k k0 = new k(this, arrayList0, 1);
        return Z.withTransaction(this.a, k0, d0);
    }

    public final Object a(List list0, t t0) {
        j j0 = new j(14, this, list0);
        return Z.withTransaction(this.a, j0, t0);
    }

    public final Object a(List list0, kotlin.coroutines.d d0) {
        return a.a(this, list0, d0);
    }

    public final Object a(m m0, kotlin.coroutines.d d0) {
        j j0 = new j(13, this, m0);
        return Z.withTransaction(this.a, j0, d0);
    }

    public final Object b(ArrayList arrayList0, kotlin.coroutines.d d0) {
        k k0 = new k(this, arrayList0, 3);
        return Z.withTransaction(this.a, k0, d0);
    }

    public final Object b(List list0, kotlin.coroutines.d d0) {
        return a.b(this, list0, d0);
    }

    public final Object b(m m0, kotlin.coroutines.d d0) {
        f f0 = new f(this, m0);
        Object object0 = i.execute(this.a, true, f0, d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public final Object c(ArrayList arrayList0, kotlin.coroutines.d d0) {
        k k0 = new k(this, arrayList0, 2);
        return Z.withTransaction(this.a, k0, d0);
    }

    public final Object c(List list0, kotlin.coroutines.d d0) {
        return a.c(this, list0, d0);
    }

    public final Object d(List list0, kotlin.coroutines.d d0) {
        return a.d(this, list0, d0);
    }

    public final Object e(List list0, kotlin.coroutines.d d0) {
        return a.e(this, list0, d0);
    }
}

