package ia;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class n implements Runnable {
    public final o b;

    public n(o o0) {
        super();
        this.b = o0;
    }

    @Override
    public void run() {
        o o0 = this.b;
        o0.b();
        if(o.access$getIncorrectCount$p(o0) >= o.access$getMAX_COUNT$p(o0)) {
            o.access$setIncorrectCount$p(o0, 0);
            o.access$hideIncorrectPwTextView(o0);
            String s = o0.a.getResources().getString(Z0.LockScreenActivity_warrning_dialog_message);
            A.checkNotNullExpressionValue(s, "getString(...)");
            o.access$showIncorrectPwTextView(o0, s);
            return;
        }
        o.access$setIncorrectCount$p(o0, o.access$getIncorrectCount$p(o0) + 1);
        o.access$showIncorrectPwTextView(o0, o.access$getIncorrectCountDesc(o0));
    }
}

