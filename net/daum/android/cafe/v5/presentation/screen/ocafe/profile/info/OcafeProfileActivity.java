package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import Ib.m;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000F2\u00020\u0001:\u0001\u000FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rH\u0014J\b\u0010\u000E\u001A\u00020\u000BH\u0002R\u001A\u0010\u0004\u001A\u00020\u0005X\u0086.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "binding", "Lnet/daum/android/cafe/databinding/ActivityOcafeProfileInfoBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/ActivityOcafeProfileInfoBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/ActivityOcafeProfileInfoBinding;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "observeViewModel", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileActivity extends b {
    public static final int $stable = 0;
    public static final d Companion = null;
    public static final String PROFILE_LOOKUP = "PROFILE_LOOKUP";
    public m binding;

    static {
        OcafeProfileActivity.Companion = new d(null);
        OcafeProfileActivity.$stable = 8;
    }

    public OcafeProfileActivity() {
        super();
    }

    public final m getBinding() {
        m m0 = this.binding;
        if(m0 != null) {
            return m0;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.b
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        m m0 = m.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(m0, "inflate(...)");
        this.setBinding(m0);
        this.setContentView(this.getBinding().getRoot());
    }

    public final void setBinding(m m0) {
        A.checkNotNullParameter(m0, "<set-?>");
        this.binding = m0;
    }
}

