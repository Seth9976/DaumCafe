package xd;

import A7.g;
import U7.a;
import U7.l;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.k1;
import io.reactivex.subjects.f;
import java.util.concurrent.TimeUnit;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class v extends k1 {
    public static final int $stable = 8;
    public final a a;
    public final a b;
    public final l c;
    public final l d;
    public final int e;
    public final f f;
    public final f g;
    public final io.reactivex.disposables.a h;

    public v() {
        this(null, null, null, null, null, null, 0, 0x7F, null);
    }

    public v(a a0, a a1, g g0, g g1, l l0, l l1, int v) {
        A.checkNotNullParameter(a0, "conditionOnLast");
        A.checkNotNullParameter(a1, "conditionOnFirst");
        super();
        this.a = a0;
        this.b = a1;
        this.c = l0;
        this.d = l1;
        this.e = v;
        f f0 = f.create();
        A.checkNotNullExpressionValue(f0, "create(...)");
        this.f = f0;
        f f1 = f.create();
        A.checkNotNullExpressionValue(f1, "create(...)");
        this.g = f1;
        io.reactivex.disposables.a a2 = new io.reactivex.disposables.a();
        this.h = a2;
        if(g1 != null) {
            a2.add(f0.throttleFirst(500L, TimeUnit.MILLISECONDS).onErrorReturnItem(L.INSTANCE).subscribe(g1));
        }
        if(g0 != null) {
            a2.add(f1.throttleFirst(1000L, TimeUnit.MILLISECONDS).onErrorReturnItem(L.INSTANCE).subscribe(g0));
        }
    }

    public v(a a0, a a1, g g0, g g1, l l0, l l1, int v, int v1, s s0) {
        a a2 = (v1 & 1) == 0 ? a0 : new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.a(16);
        a a3 = (v1 & 2) == 0 ? a1 : new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.a(16);
        this(a2, a3, ((v1 & 4) == 0 ? g0 : null), ((v1 & 8) == 0 ? g1 : null), ((v1 & 16) == 0 ? l0 : null), ((v1 & 0x20) == 0 ? l1 : null), ((v1 & 0x40) == 0 ? v : 2));
    }

    public void clear() {
        this.h.clear();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrollStateChanged(RecyclerView recyclerView0, int v) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        l l0 = this.d;
        if(l0 != null) {
            l0.invoke(v);
        }
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        super.onScrolled(recyclerView0, v, v1);
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        f1 f10 = recyclerView0.getLayoutManager();
        A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int v2 = ((LinearLayoutManager)f10).findLastVisibleItemPosition();
        boolean z = ((Boolean)this.a.invoke()).booleanValue();
        int v3 = this.e;
        if(!z || v2 <= ((LinearLayoutManager)f10).getItemCount() - v3) {
            A.checkNotNullParameter(recyclerView0, "recyclerView");
            f1 f11 = recyclerView0.getLayoutManager();
            A.checkNotNull(f11, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int v4 = ((LinearLayoutManager)f11).findFirstVisibleItemPosition();
            if(((Boolean)this.b.invoke()).booleanValue() && v4 - v3 <= 0 && v1 < -10) {
                this.f.onNext(L.INSTANCE);
            }
        }
        else if(v1 > 30) {
            this.g.onNext(L.INSTANCE);
        }
        l l0 = this.c;
        if(l0 != null) {
            l0.invoke(v1);
        }
    }
}

