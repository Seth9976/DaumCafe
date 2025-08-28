package Ac;

import android.content.Context;
import android.net.Uri;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.CafeInitialData;
import yc.f;
import zc.l;

public final class j implements l {
    public static final int $stable;
    public static final i Companion;
    public final long a;
    public final String b;

    static {
        j.Companion = new i(null);
    }

    public j(long v, String s) {
        A.checkNotNullParameter(s, "postId");
        super();
        this.a = v;
        this.b = s;
    }

    @Override  // zc.l
    public CafeInitialData getCafeInitData() {
        return new CafeInitialData();
    }

    @Override  // zc.l
    public f getCafeScheme() {
        String s = String.format("daumcafe://tablepost?tableid=%s&postid=%s", Arrays.copyOf(new Object[]{this.a, this.b}, 2));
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

