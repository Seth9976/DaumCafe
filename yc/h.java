package yc;

import android.content.Context;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.model.CafeInitialData;

public final class h extends f {
    @Override  // yc.f
    public CafeInitialData getCafeInitData() {
        String s = this.a.getQueryParameter("grpcode");
        String s1 = this.a.getQueryParameter("fldid");
        return new CafeInitialData(CafeFragmentType.FOLDER_FROM_SCHEME, s, s1, "");
    }

    @Override  // yc.f
    public void startActivityByScheme(Context context0) {
        CafeActivity.intent(context0).startFragment(CafeFragmentType.FOLDER_FROM_SCHEME).grpCode(this.a.getQueryParameter("grpcode")).fldId(this.a.getQueryParameter("fldid")).dataId(this.a.getQueryParameter("dataid")).start();
    }
}

