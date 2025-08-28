package ja;

import U7.a;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import u0.h;
import v.I;
import v.J;
import v.L;

public final class b {
    public static final int $stable;
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void requestFingerPrint(O o0, a a0) {
        A.checkNotNullParameter(o0, "activity");
        A.checkNotNullParameter(a0, "onAuthSuccess");
        L l0 = new L(o0, h.getMainExecutor(o0), new ja.a(a0));
        J j0 = new I().setTitle(o0.getString(Z0.lock_screen_fingerprint_title)).setAllowedAuthenticators(15).setDescription(o0.getString(Z0.lock_screen_fingerprint_description)).setNegativeButtonText(o0.getString(Z0.cancel)).build();
        A.checkNotNullExpressionValue(j0, "build(...)");
        l0.authenticate(j0);
    }
}

