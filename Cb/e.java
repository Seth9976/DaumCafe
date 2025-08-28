package cb;

import Xa.C;
import Xa.x;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import v7.N;

public final class e implements a {
    public static final int $stable = 8;
    public final Hb.e a;
    public C b;
    public final RetrofitManager c;
    public ErrorLayoutType d;

    public e() {
        super();
        this.a = v.getCafeApi();
        this.c = new RetrofitManager();
        this.d = ErrorLayoutType.EMPTY_MY_CAFE;
    }

    @Override  // cb.a
    public void bind(C c0) {
        A.checkNotNullParameter(c0, "view");
        this.b = c0;
    }

    @Override  // cb.a
    public void load() {
        C c0 = this.b;
        if(c0 != null) {
            ((x)c0).setLoadingProgress(true);
        }
        N n0 = this.a.getCafeLists();
        A.checkNotNullExpressionValue(n0, "getCafeLists(...)");
        d d0 = new d(this, 0);
        A.checkNotNull(d0, "null cannot be cast to non-null type io.reactivex.functions.Consumer<net.daum.android.cafe.model.Cafes>");
        d d1 = new d(this, 1);
        this.c.subscribe(n0, d0, d1);
    }

    public final void setEmptyErrorLayout(ErrorLayoutType errorLayoutType0) {
        A.checkNotNullParameter(errorLayoutType0, "emptyMyCafe");
        this.d = errorLayoutType0;
    }

    @Override  // cb.a
    public void unsubscribe() {
        this.c.unsubscribeAll();
    }
}

