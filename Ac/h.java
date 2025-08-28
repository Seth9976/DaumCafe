package Ac;

import android.content.Context;
import android.net.Uri;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.CafeInitialData;
import yc.f;
import zc.l;

public final class h implements l {
    public static final int $stable = 0;
    public static final g Companion = null;
    public final long a;
    public final String b;
    public final String c;
    public static final String schemeFormat = "daumcafe://tablecomments?tableid=%s&postid=%s&commentid=%s";

    static {
        h.Companion = new g(null);
    }

    public h(long v, String s, String s1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "commentId");
        super();
        this.a = v;
        this.b = s;
        this.c = s1;
    }

    @Override  // zc.l
    public CafeInitialData getCafeInitData() {
        return new CafeInitialData();
    }

    @Override  // zc.l
    public f getCafeScheme() {
        String s = String.format("daumcafe://tablecomments?tableid=%s&postid=%s&commentid=%s", Arrays.copyOf(new Object[]{this.a, this.b, this.c}, 3));
        A.checkNotNullExpressionValue(s, "format(...)");
        f f0 = f.getCafeScheme(Uri.parse(s));
        A.checkNotNullExpressionValue(f0, "getCafeScheme(...)");
        return f0;
    }

    @Override  // zc.l
    public boolean matches() {
        return true;
    }

    @Override  // zc.l
    public void startScheme(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this.getCafeScheme().startActivityByScheme(context0);
    }

    @Override  // zc.l
    public boolean useNewActivity() {
        return false;
    }
}

