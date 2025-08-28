package v9;

import Ib.m1;
import androidx.recyclerview.widget.z1;
import com.kakao.adfit.ads.media.NativeAdLayout;
import com.kakao.adfit.ads.media.NativeAdLoader;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.AppEntranceType.Advertisement;

public final class e extends z1 {
    public static final int $stable;
    public static final c Companion;
    public final m1 b;
    public final NativeAdLoader c;
    public final NativeAdLayout d;

    static {
        e.Companion = new c(null);
        e.$stable = 8;
    }

    public e(m1 m10, NativeAdLoader nativeAdLoader0, NativeAdLayout nativeAdLayout0) {
        A.checkNotNullParameter(m10, "binding");
        A.checkNotNullParameter(nativeAdLoader0, "nativeAdLoader");
        A.checkNotNullParameter(nativeAdLayout0, "layout");
        super(m10.getRoot());
        this.b = m10;
        this.c = nativeAdLoader0;
        this.d = nativeAdLayout0;
    }

    public static final m1 access$getBinding$p(e e0) {
        return e0.b;
    }

    public static final NativeAdLayout access$getLayout$p(e e0) {
        return e0.d;
    }

    public final void bind(Advertisement appEntranceType$Advertisement0) {
        A.checkNotNullParameter(appEntranceType$Advertisement0, "advertisement");
        this.c.putExtra("channel", appEntranceType$Advertisement0.getChannel());
        this.c.putExtra("cp", appEntranceType$Advertisement0.getCp());
        d d0 = new d(this);
        this.c.load(1, d0);
    }
}

