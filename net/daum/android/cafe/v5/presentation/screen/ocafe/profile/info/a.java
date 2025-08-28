package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final OcafeProfileActivity a;

    public a(OcafeProfileActivity ocafeProfileActivity0) {
        super();
        this.a = ocafeProfileActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OcafeProfileActivity ocafeProfileActivity0 = this.a;
        if(!ocafeProfileActivity0.w) {
            ocafeProfileActivity0.w = true;
            ((k)(((e)ocafeProfileActivity0.generatedComponent()))).injectOcafeProfileActivity(ocafeProfileActivity0);
        }
    }
}

