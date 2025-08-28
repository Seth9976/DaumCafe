package Qc;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.M0;
import g0.e;
import net.daum.android.cafe.util.z0;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final float getStatusBarHeight-DwT6o7Y(boolean z, o o0, int v, int v1) {
        ((s)o0).startReplaceGroup(0x1AE2AEF9);
        if((v1 & 1) != 0) {
            z = ((Boolean)((s)o0).consume(M0.getLocalInspectionMode())).booleanValue();
        }
        if(z) {
            ((s)o0).endReplaceGroup();
            return 28.0f;
        }
        float f = ((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())).toDp-u2uoSUM(z0.getStatusBarHeight());
        ((s)o0).endReplaceGroup();
        return f;
    }
}

