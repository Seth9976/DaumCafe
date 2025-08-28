package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import Ib.o;
import android.os.Bundle;
import androidx.fragment.app.A0;
import androidx.fragment.app.Q0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000F2\u00020\u0001:\u0001\u000FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rH\u0014J\b\u0010\u000E\u001A\u00020\u000BH\u0002R\u001A\u0010\u0004\u001A\u00020\u0005X\u0086.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/OcafeSearchShotActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "binding", "Lnet/daum/android/cafe/databinding/ActivityOcafeSearchShotBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/ActivityOcafeSearchShotBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/ActivityOcafeSearchShotBinding;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeSearchShotActivity extends b {
    public static final int $stable = 0;
    public static final d Companion = null;
    public static final String SHOT_NAME = "SHOT_NAME";
    public static final String SORT_ORDER = "SORT_ORDER";
    public o binding;

    static {
        OcafeSearchShotActivity.Companion = new d(null);
        OcafeSearchShotActivity.$stable = 8;
    }

    public OcafeSearchShotActivity() {
        super();
    }

    public final o getBinding() {
        o o0 = this.binding;
        if(o0 != null) {
            return o0;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.b
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        o o0 = o.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(o0, "inflate(...)");
        this.setBinding(o0);
        this.setContentView(this.getBinding().getRoot());
        A0 a00 = this.getSupportFragmentManager();
        A.checkNotNullExpressionValue(a00, "getSupportFragmentManager(...)");
        Q0 q00 = a00.beginTransaction();
        int v = T0.fragment_container;
        Bundle bundle1 = this.getIntent().getExtras();
        q00.replace(v, OcafeSearchShotFragment.class, bundle1);
        q00.commit();
    }

    public final void setBinding(o o0) {
        A.checkNotNullParameter(o0, "<set-?>");
        this.binding = o0;
    }
}

