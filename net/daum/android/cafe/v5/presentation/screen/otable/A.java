package net.daum.android.cafe.v5.presentation.screen.otable;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final OtableActivity a;

    public a(OtableActivity otableActivity0) {
        super();
        this.a = otableActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OtableActivity otableActivity0 = this.a;
        if(!otableActivity0.w) {
            otableActivity0.w = true;
            ((k)(((v)otableActivity0.generatedComponent()))).injectOtableActivity(otableActivity0);
        }
    }
}

