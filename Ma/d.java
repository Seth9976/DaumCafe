package ma;

import A7.g;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import okhttp3.B0;
import okhttp3.j0;
import org.json.JSONArray;
import org.json.JSONObject;
import v7.N;

public final class d {
    public static final int $stable = 0;
    public static final c Companion = null;
    public static final int PAGE_SIZE = 100;
    public final RetrofitManager a;
    public final a b;
    public final AtomicBoolean c;
    public int d;
    public String e;

    static {
        d.Companion = new c(null);
        d.$stable = 8;
    }

    public d() {
        super();
        this.a = new RetrofitManager();
        this.b = v.getBookmarkApi();
        this.c = new AtomicBoolean(true);
        this.e = "ALL";
    }

    public final void addPins(long v, g g0, g g1) {
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.addPinBookmark(v);
        this.a.subscribe(n0, g0, g1);
    }

    public final void deleteBookmark(long v, g g0, g g1) {
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        this.deleteBookmarks(f0.listOf(v), g0, g1);
    }

    public final void deleteBookmarks(List list0, g g0, g g1) {
        A.checkNotNullParameter(list0, "ids");
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        j0 j00 = j0.Companion.get("application/json; charset=utf-8");
        JSONObject jSONObject0 = new JSONObject();
        jSONObject0.put("bookmarkIds", new JSONArray(list0));
        String s = jSONObject0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        B0 b00 = B0.Companion.create(s, j00);
        N n0 = a.deleteBookmarks$default(this.b, b00, null, 2, null);
        this.a.subscribe(n0, g0, g1);
    }

    public final void deleteBookmarksArticleDeleted(g g0, g g1) {
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.deleteBookmarksArticleDeleted();
        this.a.subscribe(n0, g0, g1);
    }

    public final void getBookmarks(Integer integer0, g g0, g g1, boolean z) {
        String s;
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        AtomicBoolean atomicBoolean0 = this.c;
        if(atomicBoolean0.get()) {
            atomicBoolean0.set(false);
            if(z) {
                this.d = 0;
                if(integer0 == null) {
                    s = "ALL";
                }
                else {
                    s = ((int)integer0) >= 0 ? integer0.toString() : "NO-TAG";
                }
                this.e = s;
            }
            N n0 = this.b.getListTagedBookmarks(this.e, this.d, 100);
            b b0 = new b(this, g0);
            b b1 = new b(g1, this);
            this.a.subscribe(n0, b0, b1);
            return;
        }
        g1.accept(new IOException("It\'s still in the process of doing something else."));
    }

    public static void getBookmarks$default(d d0, Integer integer0, g g0, g g1, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            integer0 = null;
        }
        if((v & 8) != 0) {
            z = false;
        }
        d0.getBookmarks(integer0, g0, g1, z);
    }

    public final boolean getBookmarksIsIdle() {
        return this.c.get();
    }

    public final void getTags(g g0, g g1) {
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.getListTags();
        this.a.subscribe(n0, g0, g1);
    }

    public final void removePins(long v, g g0, g g1) {
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.removePinBookmark(v);
        this.a.subscribe(n0, g0, g1);
    }
}

