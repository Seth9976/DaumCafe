package net.daum.android.cafe.activity.cafe;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class c0 implements d {
    public final CafeActivity a;

    public c0(CafeActivity cafeActivity0) {
        super();
        this.a = cafeActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        CafeActivity cafeActivity0 = this.a;
        if(!cafeActivity0.w) {
            cafeActivity0.w = true;
            ((k)(((U)cafeActivity0.generatedComponent()))).injectCafeActivity(cafeActivity0);
        }
    }
}

