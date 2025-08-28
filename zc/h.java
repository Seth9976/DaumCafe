package zc;

import android.content.Context;
import net.daum.android.cafe.model.CafeInitialData;
import yc.f;
import yc.o;

public final class h implements l {
    public h() {
        super();
    }

    @Override  // zc.l
    public CafeInitialData getCafeInitData() {
        return new CafeInitialData();
    }

    @Override  // zc.l
    public f getCafeScheme() {
        return new o();
    }

    @Override  // zc.l
    public boolean matches() {
        return false;
    }

    @Override  // zc.l
    public void startScheme(Context context0) {
    }

    @Override  // zc.l
    public boolean useNewActivity() {
        return false;
    }
}

