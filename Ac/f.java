package Ac;

import android.content.Context;
import android.net.Uri;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.CafeInitialData;
import zc.l;

public final class f implements l {
    public static final int $stable;
    public static final e Companion;
    public final long a;

    static {
        f.Companion = new e(null);
    }

    public f(long v) {
        super();
        this.a = v;
    }

    @Override  // zc.l
    public CafeInitialData getCafeInitData() {
        return new CafeInitialData();
    }

    @Override  // zc.l
    public yc.f getCafeScheme() {
        String s = String.format("daumcafe://tablehome?tableid=%s", Arrays.copyOf(new Object[]{this.a}, 1));
        A.checkNotNullExpressionValue(s, "format(...)");
        yc.f f0 = yc.f.getCafeScheme(Uri.parse(s));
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

