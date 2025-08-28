package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final OcafeSearchShotActivity a;

    public a(OcafeSearchShotActivity ocafeSearchShotActivity0) {
        super();
        this.a = ocafeSearchShotActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OcafeSearchShotActivity ocafeSearchShotActivity0 = this.a;
        if(!ocafeSearchShotActivity0.w) {
            ocafeSearchShotActivity0.w = true;
            ((k)(((e)ocafeSearchShotActivity0.generatedComponent()))).injectOcafeSearchShotActivity(ocafeSearchShotActivity0);
        }
    }
}

