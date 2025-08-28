package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import Ib.p;
import android.os.Bundle;
import android.view.Window;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.f0;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteEventHandler;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000E2\u00020\u0001:\u0001\u000EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rH\u0014R\u001E\u0010\u0004\u001A\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/OcafeTableExploreActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "ocafeFavoriteEventHandler", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteEventHandler;", "getOcafeFavoriteEventHandler", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteEventHandler;", "setOcafeFavoriteEventHandler", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteEventHandler;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeTableExploreActivity extends c {
    public static final int $stable = 0;
    public static final String CATEGORY_ID = "category_id";
    public static final e Companion;
    public OcafeFavoriteEventHandler ocafeFavoriteEventHandler;

    static {
        OcafeTableExploreActivity.Companion = new e(null);
        OcafeTableExploreActivity.$stable = 8;
    }

    public OcafeTableExploreActivity() {
        super();
    }

    public final OcafeFavoriteEventHandler getOcafeFavoriteEventHandler() {
        OcafeFavoriteEventHandler ocafeFavoriteEventHandler0 = this.ocafeFavoriteEventHandler;
        if(ocafeFavoriteEventHandler0 != null) {
            return ocafeFavoriteEventHandler0;
        }
        A.throwUninitializedPropertyAccessException("ocafeFavoriteEventHandler");
        return null;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.explore.c
    public final void onCreate(Bundle bundle0) {
        Window window0 = this.getWindow();
        A.checkNotNullExpressionValue(window0, "getWindow(...)");
        f0.setStatusBarFullScreen(window0, true);
        super.onCreate(bundle0);
        p p0 = p.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(p0, "inflate(...)");
        this.setContentView(p0.getRoot());
    }

    public final void setOcafeFavoriteEventHandler(OcafeFavoriteEventHandler ocafeFavoriteEventHandler0) {
        A.checkNotNullParameter(ocafeFavoriteEventHandler0, "<set-?>");
        this.ocafeFavoriteEventHandler = ocafeFavoriteEventHandler0;
    }
}

