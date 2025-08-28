package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import Ib.l;
import android.os.Bundle;
import androidx.fragment.app.Q0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0014J\u0006\u0010\b\u001A\u00020\u0005¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileCreateOrEditActivity extends b {
    public static final int $stable = 0;
    public static final e Companion = null;
    public static final String EXTRA_PROFILE = "EXTRA_PROFILE";
    public static final String EXTRA_PROFILE_TYPE = "EXTRA_PROFILE_TYPE";
    public static final String EXTRA_TYPE = "EXTRA_TYPE";

    static {
        OcafeProfileCreateOrEditActivity.Companion = new e(null);
        OcafeProfileCreateOrEditActivity.$stable = 8;
    }

    public OcafeProfileCreateOrEditActivity() {
        super();
    }

    public final void initView() {
        Q0 q00 = this.getSupportFragmentManager().beginTransaction();
        int v = T0.content_view;
        Bundle bundle0 = this.getIntent().getExtras();
        q00.add(v, OcafeProfileCreateOrEditFragment.class, bundle0).commit();
        this.getSupportFragmentManager().setFragmentResultListener("RESULT_FOR_OCAFE_PROFILE", this, new d(this, 0));
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.b
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        l l0 = l.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(l0, "inflate(...)");
        this.setContentView(l0.getRoot());
        this.initView();
    }
}

