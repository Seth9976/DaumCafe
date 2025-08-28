package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import androidx.compose.runtime.D0;
import coil.request.e;
import coil.request.k;
import coil.request.l;
import coil.request.w;
import kotlin.jvm.internal.A;

public final class i implements k {
    public final D0 a;

    public i(D0 d00) {
        super();
        this.a = d00;
    }

    @Override  // coil.request.k
    public void onCancel(l l0) {
        k.super.onCancel(l0);
    }

    @Override  // coil.request.k
    public void onError(l l0, e e0) {
        A.checkNotNullParameter(l0, "request");
        A.checkNotNullParameter(e0, "result");
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.k.access$ProfileImageViewerScreen$lambda$5(this.a, false);
        k.super.onError(l0, e0);
    }

    @Override  // coil.request.k
    public void onStart(l l0) {
        A.checkNotNullParameter(l0, "request");
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.k.access$ProfileImageViewerScreen$lambda$5(this.a, true);
        k.super.onStart(l0);
    }

    @Override  // coil.request.k
    public void onSuccess(l l0, w w0) {
        A.checkNotNullParameter(l0, "request");
        A.checkNotNullParameter(w0, "result");
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.k.access$ProfileImageViewerScreen$lambda$5(this.a, false);
        k.super.onSuccess(l0, w0);
    }
}

