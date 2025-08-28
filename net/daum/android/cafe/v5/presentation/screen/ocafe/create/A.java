package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final OcafeCreateOtableActivity a;

    public a(OcafeCreateOtableActivity ocafeCreateOtableActivity0) {
        super();
        this.a = ocafeCreateOtableActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OcafeCreateOtableActivity ocafeCreateOtableActivity0 = this.a;
        if(!ocafeCreateOtableActivity0.w) {
            ocafeCreateOtableActivity0.w = true;
            ((k)(((l)ocafeCreateOtableActivity0.generatedComponent()))).injectOcafeCreateOtableActivity(ocafeCreateOtableActivity0);
        }
    }
}

