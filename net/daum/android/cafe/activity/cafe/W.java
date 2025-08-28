package net.daum.android.cafe.activity.cafe;

import U7.l;
import Yb.g;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.join.JoinActivity;
import yc.f;

public final class w implements l {
    public final int b;
    public final CafeActivity c;

    public w(CafeActivity cafeActivity0, int v) {
        this.b = v;
        this.c = cafeActivity0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        CafeActivity cafeActivity0 = this.c;
        switch(this.b) {
            case 0: {
                cafeActivity0.z.setEnabled(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
            case 1: {
                ((f)object0).startActivityByScheme(cafeActivity0);
                if(cafeActivity0.getSupportFragmentManager().getFragments().size() <= 0) {
                    cafeActivity0.finish();
                }
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((g)object0), "it");
                cafeActivity0.getViewController().closeDrawer();
                String s = cafeActivity0.l();
                cafeActivity0.startActivityForResult(JoinActivity.Companion.newIntent(cafeActivity0, s), RequestCode.JOIN_ACTIVITY.getCode());
                return L.INSTANCE;
            }
        }
    }
}

