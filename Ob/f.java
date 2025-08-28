package ob;

import android.os.CountDownTimer;
import android.text.Editable;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.z;

public final class f extends CountDownTimer {
    public final h a;

    public f(h h0) {
        this.a = h0;
        super(300L, 1L);
    }

    @Override  // android.os.CountDownTimer
    public void onFinish() {
        h h0 = this.a;
        Editable editable0 = h.access$getBinding$p(h0).etKeyword.getText();
        if(z.isNotEmpty(editable0)) {
            r r0 = h.access$getListener$p(h0);
            if(r0 == null) {
                A.throwUninitializedPropertyAccessException("listener");
                r0 = null;
            }
            r0.onRequestData("INPUT", editable0.toString());
        }
    }

    @Override  // android.os.CountDownTimer
    public void onTick(long v) {
    }
}

