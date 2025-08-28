package i9;

import A7.g;
import D9.q;
import S9.e;
import androidx.room.support.f;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import v7.N;

public final class c {
    public static final int $stable = 8;
    public final String a;
    public final String b;
    public final RetrofitManager c;
    public final Hb.c d;
    public int e;
    public String f;
    public String g;
    public Integer h;

    public c(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        super();
        this.a = s;
        this.b = s1;
        this.c = new RetrofitManager();
        this.d = v.INSTANCE.getArticleListApi();
        this.e = 1;
        this.f = "";
        this.g = "";
    }

    public final void getArticleList(boolean z, g g0, g g1) {
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onError");
        int v = z ? 1 : this.e;
        N n0 = Hb.c.getArticleList$default(this.d, this.a, this.b, this.f, this.g, (z ? "true" : "false"), v, v - 1, 0, 0x80, null).map(new e(new f(z, 1), 3));
        A.checkNotNullExpressionValue(n0, "map(...)");
        b b0 = new b(this, v, g0, g1);
        a a0 = new a(g1, 2);
        this.c.subscribe(n0, b0, a0);
    }

    public static void getArticleList$default(c c0, boolean z, g g0, g g1, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        c0.getArticleList(z, g0, g1);
    }

    public final void getArticlesFromBoard(boolean z, String s, String s1, g g0, g g1) {
        int v;
        A.checkNotNullParameter(s, "headCont");
        A.checkNotNullParameter(s1, "sortType");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onError");
        if(!z) {
            v = this.e;
        }
        else if(s.length() == 0) {
            v = 0;
        }
        else {
            v = 1;
        }
        N n0 = Hb.c.getArticlesFromBoard$default(this.d, this.a, this.b, null, s, null, s1, v, 0, 0x94, null).map(new e(new bd.a(4), 4));
        A.checkNotNullExpressionValue(n0, "map(...)");
        M8.f f0 = new M8.f(this, v, g0, 2);
        a a0 = new a(g1, 3);
        this.c.subscribe(n0, f0, a0);
    }

    public final void getBoard(g g0, g g1) {
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.d.getBoardsList(this.a);
        M8.c c0 = new M8.c(this, 12, g0, g1);
        a a0 = new a(g1, 1);
        this.c.subscribe(n0, c0, a0);
    }

    public final String getFldId() {
        return this.b;
    }

    public final String getGrpCode() {
        return this.a;
    }

    public final void getMemoList(boolean z, g g0, g g1) {
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onError");
        if(z) {
            this.h = null;
        }
        N n0 = this.d.getMemoList(this.a, this.b, this.h).map(new e(new Ac.c(this, 13), 2));
        A.checkNotNullExpressionValue(n0, "map(...)");
        q q0 = new q(11, g0, this);
        a a0 = new a(g1, 0);
        this.c.subscribe(n0, q0, a0);
    }
}

