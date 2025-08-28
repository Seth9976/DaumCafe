package zc;

import android.content.Context;
import android.net.Uri;
import java.util.regex.Pattern;
import net.daum.android.cafe.model.CafeInitialData;
import yc.f;
import yc.t;

public final class i implements l {
    public static final Pattern PATTERN;
    public final Uri a;

    static {
        i.PATTERN = Pattern.compile("http(s)?://(m.|cluster1.)?(cafe.|cafe[0-9]{3}.)?daum.net/_c21_/bbs_search_read", 2);
    }

    public i(Uri uri0) {
        super();
        this.a = uri0;
    }

    @Override  // zc.l
    public CafeInitialData getCafeInitData() {
        return new CafeInitialData();
    }

    @Override  // zc.l
    public f getCafeScheme() {
        return new t(this.a);
    }

    @Override  // zc.l
    public boolean matches() {
        return true;
    }

    @Override  // zc.l
    public void startScheme(Context context0) {
        this.getCafeScheme().startActivityByScheme(context0);
    }

    @Override  // zc.l
    public boolean useNewActivity() {
        return true;
    }
}

