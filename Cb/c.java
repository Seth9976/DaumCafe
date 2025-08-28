package cb;

import Hb.e;
import Wa.d;
import Xa.C;
import Xa.x;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.Boards;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.HotplyBoards;
import v7.N;
import v7.j;

public final class c implements a {
    public static final int $stable = 8;
    public final Cafe a;
    public final d b;
    public final e c;
    public C d;
    public final RetrofitManager e;
    public Boards f;
    public HotplyBoards g;

    public c(Cafe cafe0, d d0) {
        A.checkNotNullParameter(d0, "onHotplaceContentLoadListener");
        super();
        this.a = cafe0;
        this.b = d0;
        this.c = v.getCafeApi();
        this.e = new RetrofitManager();
    }

    public static final Boards access$getBoards$p(c c0) {
        return c0.f;
    }

    public static final Cafe access$getCafe$p(c c0) {
        return c0.a;
    }

    public static final HotplyBoards access$getHotplyBoards$p(c c0) {
        return c0.g;
    }

    public static final d access$getOnHotplaceContentLoadListener$p(c c0) {
        return c0.b;
    }

    public static final C access$getView$p(c c0) {
        return c0.d;
    }

    public static final void access$setBoards$p(c c0, Boards boards0) {
        c0.f = boards0;
    }

    public static final void access$setHotplyBoards$p(c c0, HotplyBoards hotplyBoards0) {
        c0.g = hotplyBoards0;
    }

    @Override  // cb.a
    public void bind(C c0) {
        A.checkNotNullParameter(c0, "view");
        this.d = c0;
    }

    @Override  // cb.a
    public void load() {
        C c0 = this.d;
        if(c0 != null) {
            ((x)c0).setLoadingProgress(true);
        }
        j j0 = N.merge(this.c.getHotplyListSingle(), this.c.getBoardsList((this.a == null ? null : this.a.getGrpcode())));
        A.checkNotNullExpressionValue(j0, "merge(...)");
        b b0 = new b(this);
        this.e.subscribe(j0, b0);
    }

    @Override  // cb.a
    public void unsubscribe() {
        this.e.unsubscribeAll();
    }
}

