package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final OcafeProfileCertifiedActivity a;

    public a(OcafeProfileCertifiedActivity ocafeProfileCertifiedActivity0) {
        super();
        this.a = ocafeProfileCertifiedActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OcafeProfileCertifiedActivity ocafeProfileCertifiedActivity0 = this.a;
        if(!ocafeProfileCertifiedActivity0.w) {
            ocafeProfileCertifiedActivity0.w = true;
            ((k)(((g)ocafeProfileCertifiedActivity0.generatedComponent()))).injectOcafeProfileCertifiedActivity(ocafeProfileCertifiedActivity0);
        }
    }
}

