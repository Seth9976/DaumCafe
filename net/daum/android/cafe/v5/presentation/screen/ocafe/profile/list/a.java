package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final OcafeProfileListActivity a;

    public a(OcafeProfileListActivity ocafeProfileListActivity0) {
        super();
        this.a = ocafeProfileListActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OcafeProfileListActivity ocafeProfileListActivity0 = this.a;
        if(!ocafeProfileListActivity0.w) {
            ocafeProfileListActivity0.w = true;
            ((k)(((e)ocafeProfileListActivity0.generatedComponent()))).injectOcafeProfileListActivity(ocafeProfileListActivity0);
        }
    }
}

