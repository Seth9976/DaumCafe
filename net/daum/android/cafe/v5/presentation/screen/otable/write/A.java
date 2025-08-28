package net.daum.android.cafe.v5.presentation.screen.otable.write;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final OtableWriteActivity a;

    public a(OtableWriteActivity otableWriteActivity0) {
        super();
        this.a = otableWriteActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OtableWriteActivity otableWriteActivity0 = this.a;
        if(!otableWriteActivity0.w) {
            otableWriteActivity0.w = true;
            ((k)(((t)otableWriteActivity0.generatedComponent()))).injectOtableWriteActivity(otableWriteActivity0);
        }
    }
}

