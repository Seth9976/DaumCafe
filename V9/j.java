package v9;

import Ib.o1;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.AppEntranceType.NewAdvertisement;

public final class j extends z1 {
    public static final int $stable;
    public static final h Companion;
    public final o1 b;

    static {
        j.Companion = new h(null);
        j.$stable = 8;
    }

    public j(o1 o10) {
        A.checkNotNullParameter(o10, "binding");
        super(o10.getRoot());
        this.b = o10;
    }

    public static final o1 access$getBinding$p(j j0) {
        return j0.b;
    }

    public final void bind(NewAdvertisement appEntranceType$NewAdvertisement0) {
        A.checkNotNullParameter(appEntranceType$NewAdvertisement0, "newAdvertisement");
        String s = appEntranceType$NewAdvertisement0.getClientId();
        this.b.bannerAdView.setClientId(s);
        i i0 = new i(this);
        this.b.bannerAdView.setAdListener(i0);
        this.b.bannerAdView.loadAd();
    }

    public final void pauseBannerAd() {
        this.b.bannerAdView.pause();
    }

    public final void resumeBannerAd() {
        this.b.bannerAdView.resume();
    }
}

