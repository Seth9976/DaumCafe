package Vc;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.n;

public final class h implements a {
    public final int b;
    public final n c;

    public h(n n0, int v) {
        this.b = v;
        this.c = n0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                TiaraSectionKt.clickCode$default(this.c, Layer.guide_shortcut_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 1: {
                TiaraSectionKt.clickCode$default(this.c, Layer.ad_banner, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 2: {
                TiaraSectionKt.clickCode$default(this.c, Layer.realtime_popular_more, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 3: {
                TiaraSectionKt.clickCode$default(this.c, Layer.recommend_table_more, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 4: {
                TiaraSectionKt.clickCode$default(this.c, Layer.recommend_cafe_tab, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 5: {
                TiaraSectionKt.clickCode$default(this.c, Layer.fancafe_more, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 6: {
                TiaraSectionKt.clickCode$default(this.c, Layer.hotplace_more, null, null, null, 14, null);
                return L.INSTANCE;
            }
            default: {
                TiaraSectionKt.clickCode$default(this.c, Layer.hotplace_tab, null, null, null, 14, null);
                return L.INSTANCE;
            }
        }
    }
}

