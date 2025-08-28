package ja;

import android.view.View.OnClickListener;
import android.view.View;
import androidx.fragment.app.Y;
import kotlin.Pair;
import kotlin.t;
import net.daum.android.cafe.util.setting.SettingManager;

public final class d implements View.OnClickListener {
    public final int b;
    public final f c;

    public d(f f0, int v) {
        this.b = v;
        this.c = f0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        f f0 = this.c;
        if(this.b != 0) {
            f0.getClass();
            SettingManager.setClosedFirstFingerprintAuth();
            SettingManager.setLockScreenUseFingerPrint(true);
            Y.setFragmentResult(f0, "RECOMMEND_USE_FINGERPRINT_DIALOG_REQUEST_KEY", androidx.core.os.f.bundleOf(new Pair[]{t.to("USE_FINGER_PRINT", Boolean.TRUE)}));
            f0.dismiss();
            return;
        }
        f0.getClass();
        SettingManager.setClosedFirstFingerprintAuth();
        f0.dismiss();
    }
}

