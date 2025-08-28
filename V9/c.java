package v9;

import Ib.m1;
import android.view.LayoutInflater;
import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.adfit.ads.media.NativeAdLayout.Builder;
import com.kakao.adfit.ads.media.NativeAdLoader;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public c(s s0) {
        super();
    }

    public final e create(ViewGroup viewGroup0, NativeAdLoader nativeAdLoader0, View.OnTouchListener view$OnTouchListener0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(nativeAdLoader0, "nativeAdLoader");
        A.checkNotNullParameter(view$OnTouchListener0, "onTouchListener");
        m1 m10 = m1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        m10.getRoot().setOnTouchListener(view$OnTouchListener0);
        A.checkNotNullExpressionValue(m10, "apply(...)");
        FrameLayout frameLayout0 = m10.getRoot();
        A.checkNotNullExpressionValue(frameLayout0, "getRoot(...)");
        return new e(m10, nativeAdLoader0, Builder.setMediaAdView$default(new Builder(frameLayout0), m10.mediaAdView, null, 2, null).setContainerViewClickable(true).build());
    }
}

