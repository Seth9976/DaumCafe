package net.daum.android.cafe.download;

import android.app.Activity;
import androidx.lifecycle.F;
import androidx.lifecycle.G;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final CafeDownloadManager newInstance(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        return new CafeDownloadManager(activity0, G.getLifecycleScope(((F)activity0)));
    }
}

