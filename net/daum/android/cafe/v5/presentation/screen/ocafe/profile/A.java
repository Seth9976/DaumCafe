package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final OcafeProfileCreateOrEditActivity a;

    public a(OcafeProfileCreateOrEditActivity ocafeProfileCreateOrEditActivity0) {
        super();
        this.a = ocafeProfileCreateOrEditActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OcafeProfileCreateOrEditActivity ocafeProfileCreateOrEditActivity0 = this.a;
        if(!ocafeProfileCreateOrEditActivity0.w) {
            ocafeProfileCreateOrEditActivity0.w = true;
            ((k)(((f)ocafeProfileCreateOrEditActivity0.generatedComponent()))).injectOcafeProfileCreateOrEditActivity(ocafeProfileCreateOrEditActivity0);
        }
    }
}

