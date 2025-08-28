package net.daum.android.cafe.v5.presentation.screen.otable.home;

import android.os.Bundle;
import androidx.core.os.f;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import net.daum.android.cafe.v5.presentation.model.OtableHome;

public final class i {
    public i(s s0) {
        super();
    }

    public final Bundle bundle(OtableHome otableHome0) {
        A.checkNotNullParameter(otableHome0, "tableHome");
        return f.bundleOf(new Pair[]{t.to("TABLE_HOME", otableHome0)});
    }
}

