package v9;

import Ea.d;
import Ib.n1;
import Qb.m;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.j;
import net.daum.android.cafe.model.AppEntranceType.EntranceImage;

public final class g extends z1 {
    public static final int $stable;
    public static final f Companion;
    public final n1 b;

    static {
        g.Companion = new f(null);
        g.$stable = 8;
    }

    public g(n1 n10) {
        A.checkNotNullParameter(n10, "binding");
        super(n10.getRoot());
        this.b = n10;
    }

    public final void bind(EntranceImage appEntranceType$EntranceImage0) {
        A.checkNotNullParameter(appEntranceType$EntranceImage0, "entranceImage");
        String s = c.convertImageSize(appEntranceType$EntranceImage0.getImageUrl(), new j(0x400, 0));
        n1 n10 = this.b;
        A.checkNotNullExpressionValue(n10.bannerImage, "bannerImage");
        d d0 = new d(this, 13);
        m.loadImage$default(n10.bannerImage, s, null, d0, null, null, 26, null);
        String s1 = appEntranceType$EntranceImage0.getLinkUrl();
        if(U.isHttpOrHttps(s1)) {
            net.daum.android.cafe.activity.search.suggest.j j0 = new net.daum.android.cafe.activity.search.suggest.j(s1, this);
            n10.bannerImage.setOnClickListener(j0);
        }
    }
}

