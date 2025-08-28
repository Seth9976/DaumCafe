package va;

import Ib.K1;
import U7.a;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.z1;
import com.kakao.adfit.ads.media.NativeAdBinder;
import com.kakao.adfit.ads.media.NativeAdLayout.Builder;
import kotlin.jvm.internal.A;

public final class o extends z1 {
    public static final int $stable = 8;
    public final K1 b;

    public o(K1 k10) {
        A.checkNotNullParameter(k10, "binding");
        super(k10.getRoot());
        this.b = k10;
    }

    public final void bind(NativeAdBinder nativeAdBinder0, a a0) {
        A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
        nativeAdBinder0.setAdClickListener(new n(a0));
        LinearLayout linearLayout0 = this.b.getRoot();
        A.checkNotNullExpressionValue(linearLayout0, "getRoot(...)");
        nativeAdBinder0.bind(Builder.setMediaAdView$default(new Builder(linearLayout0), this.b.mediaAdView, null, 2, null).setContainerViewClickable(true).build());
    }

    public static void bind$default(o o0, NativeAdBinder nativeAdBinder0, a a0, int v, Object object0) {
        if((v & 2) != 0) {
            a0 = null;
        }
        o0.bind(nativeAdBinder0, a0);
    }

    public final K1 getBinding() {
        return this.b;
    }
}

