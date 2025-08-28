package ja;

import Ib.Q;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.v;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001A\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001A\u00020\u00072\b\u0010\b\u001A\u0004\u0018\u00010\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016J\u001A\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u00052\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016J\u0010\u0010\u000F\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u0011H\u0002J\b\u0010\u0012\u001A\u00020\rH\u0002J\b\u0010\u0013\u001A\u00020\rH\u0002¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/activity/lock/fingerprint/RecommendUseFingerprintDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initView", "binding", "Lnet/daum/android/cafe/databinding/DialogRecommendUseFingerprintBinding;", "onClickCancel", "onClickUseFingerPrint", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class f extends v {
    public static final int $stable = 0;
    public static final e Companion = null;
    public static final String REQUEST_KEY = "RECOMMEND_USE_FINGERPRINT_DIALOG_REQUEST_KEY";
    public static final String SET_USE_FINGER_PRINT = "USE_FINGER_PRINT";
    public static final String b;

    static {
        f.Companion = new e(null);
        f.$stable = 8;
        String s = f.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        f.b = s;
    }

    public f() {
        super();
    }

    public static final String access$getTAG$cp() {
        return f.b;
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        return Q.inflate(layoutInflater0).getRoot();
    }

    @Override  // androidx.fragment.app.J
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        Q q0 = Q.bind(view0);
        A.checkNotNullExpressionValue(q0, "bind(...)");
        d d0 = new d(this, 0);
        q0.fingerprintAlertNegativeBtn.setOnClickListener(d0);
        d d1 = new d(this, 1);
        q0.fingerprintAlertNeutralBtn.setOnClickListener(d1);
    }
}

