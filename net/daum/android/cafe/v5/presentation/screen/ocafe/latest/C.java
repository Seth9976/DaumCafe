package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class c implements d {
    public final OcafeLatestPostActivity a;

    public c(OcafeLatestPostActivity ocafeLatestPostActivity0) {
        super();
        this.a = ocafeLatestPostActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OcafeLatestPostActivity ocafeLatestPostActivity0 = this.a;
        if(!ocafeLatestPostActivity0.w) {
            ocafeLatestPostActivity0.w = true;
            ((k)(((j)ocafeLatestPostActivity0.generatedComponent()))).injectOcafeLatestPostActivity(ocafeLatestPostActivity0);
        }
    }
}

