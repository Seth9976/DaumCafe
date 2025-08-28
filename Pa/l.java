package pa;

import Ib.y2;
import U7.a;
import android.widget.Button;
import androidx.recyclerview.widget.z1;
import com.kakao.adfit.ads.media.NativeAdLayout;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.v5.presentation.screen.composable.common.b;
import qa.d;

public final class l extends z1 {
    public static final int $stable;
    public static final k Companion;
    public final y2 b;
    public final NativeAdLayout c;
    public final a d;

    static {
        l.Companion = new k(null);
        l.$stable = 8;
    }

    public l(y2 y20, NativeAdLayout nativeAdLayout0, a a0, s s0) {
        super(y20.getRoot());
        this.b = y20;
        this.c = nativeAdLayout0;
        this.d = a0;
    }

    public final void bind(d d0) {
        A.checkNotNullParameter(d0, "ad");
        d0.getNativeAdBinder().bind(this.c);
        if(!d0.getNativeAdBinder().isBound()) {
            this.d.invoke();
        }
        A.checkNotNullExpressionValue(this.b.rlRoot, "rlRoot");
        kotlin.reflect.d d1 = G.getOrCreateKotlinClass(Button.class);
        b b0 = new b(this, 7);
        j.applyAccessibilityInfo$default(this.b.rlRoot, d1, b0, null, null, null, null, 60, null);
    }

    public final y2 getBinding() {
        return this.b;
    }
}

