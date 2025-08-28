package net.daum.android.cafe.v5.presentation.screen.otable.shot;

import android.os.Bundle;
import androidx.core.os.f;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;

public final class k {
    public k(s s0) {
        super();
    }

    public final Bundle bundle(String s) {
        A.checkNotNullParameter(s, "postId");
        return f.bundleOf(new Pair[]{t.to("POST_ID", s)});
    }
}

