package net.daum.mf.login.ui.web;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final void launch(Context context0, f f0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "launcher");
        f0.launch(new Intent(context0, DaumLoginMailCreationActivity.class));
    }
}

