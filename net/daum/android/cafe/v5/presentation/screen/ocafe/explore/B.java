package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class b implements d {
    public final OcafeTableExploreActivity a;

    public b(OcafeTableExploreActivity ocafeTableExploreActivity0) {
        super();
        this.a = ocafeTableExploreActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OcafeTableExploreActivity ocafeTableExploreActivity0 = this.a;
        if(!ocafeTableExploreActivity0.w) {
            ocafeTableExploreActivity0.w = true;
            ((k)(((f)ocafeTableExploreActivity0.generatedComponent()))).injectOcafeTableExploreActivity(ocafeTableExploreActivity0);
        }
    }
}

