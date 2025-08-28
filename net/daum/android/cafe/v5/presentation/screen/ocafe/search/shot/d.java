package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, String s, String s1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "shot");
        Intent intent0 = new Intent(context0, OcafeSearchShotActivity.class);
        intent0.putExtra("SHOT_NAME", s);
        if(s1 != null) {
            intent0.putExtra("SORT_ORDER", s1);
        }
        return intent0;
    }

    public static Intent newIntent$default(d d0, Context context0, String s, String s1, int v, Object object0) {
        if((v & 4) != 0) {
            s1 = null;
        }
        return d0.newIntent(context0, s, s1);
    }
}

