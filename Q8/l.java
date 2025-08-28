package Q8;

import A7.g;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.util.x0;

public final class l implements g {
    public final int b;
    public final O c;

    public l(O o0, int v) {
        this.b = v;
        this.c = o0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        int v;
        if(this.b != 0) {
            String s = ((Throwable)object0) instanceof NestedCafeException ? ((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode() : "";
            if(A.areEqual(s, "60083")) {
                v = Z0.toast_fail_move_board_quota_exceeded;
            }
            else {
                v = A.areEqual(s, "60092") ? Z0.toast_fail_move_board_banned_post : Z0.toast_fail_move_board;
            }
            x0.showToast(this.c, v);
            return;
        }
        Exception exception0 = new Exception(((Throwable)object0));
        x0.showErrorToast(this.c, exception0);
    }
}

