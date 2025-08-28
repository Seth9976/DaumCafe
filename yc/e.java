package yc;

import android.content.Context;
import android.net.Uri;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.model.CafeInitialData;
import net.daum.android.cafe.util.z;

public final class e extends f {
    @Override  // yc.f
    public CafeInitialData getCafeInitData() {
        String s = this.a.getQueryParameter("grpcode");
        return new CafeInitialData(CafeFragmentType.CAFE_HOME, s, "", "");
    }

    @Override  // yc.f
    public void startActivityByScheme(Context context0) {
        Uri uri0 = this.a;
        if(z.isNotEmpty(uri0.getQueryParameter("grpcode"))) {
            CafeActivity.intent(context0).grpCode(uri0.getQueryParameter("grpcode")).start();
        }
    }
}

