package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import Ib.k;
import android.os.Bundle;
import android.view.Window;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.f0;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0014¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/latest/OcafeLatestPostActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeLatestPostActivity extends d {
    public static final int $stable;
    public static final i Companion;

    static {
        OcafeLatestPostActivity.Companion = new i(null);
        OcafeLatestPostActivity.$stable = 8;
    }

    public OcafeLatestPostActivity() {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.latest.d
    public final void onCreate(Bundle bundle0) {
        Window window0 = this.getWindow();
        A.checkNotNullExpressionValue(window0, "getWindow(...)");
        f0.setStatusBarFullScreen(window0, true);
        super.onCreate(bundle0);
        k k0 = k.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(k0, "inflate(...)");
        this.setContentView(k0.getRoot());
    }
}

