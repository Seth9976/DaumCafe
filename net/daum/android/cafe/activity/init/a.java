package net.daum.android.cafe.activity.init;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final InitActivity a;

    public a(InitActivity initActivity0) {
        super();
        this.a = initActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        InitActivity initActivity0 = this.a;
        if(!initActivity0.w) {
            initActivity0.w = true;
            ((k)(((c)initActivity0.generatedComponent()))).injectInitActivity(initActivity0);
        }
    }
}

