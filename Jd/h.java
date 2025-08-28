package Jd;

import Ib.l3;
import android.view.View;
import android.widget.LinearLayout;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;

public final class h extends a {
    public static final int $stable;
    public static final f Companion;
    public final g b;

    static {
        h.Companion = new f(null);
        h.$stable = 8;
    }

    public h(l3 l30, View view0, int v, g g0, s s0) {
        LinearLayout linearLayout0 = l30.getRoot();
        A.checkNotNullExpressionValue(linearLayout0, "getRoot(...)");
        super(linearLayout0, view0);
        this.b = g0;
        A.checkNotNullExpressionValue(l30.downloadSingleButton, "downloadSingleButton");
        e e0 = new e(this, 0);
        ViewKt.onClick$default(l30.downloadSingleButton, 0L, 0, false, false, false, e0, 0x1F, null);
        A.checkNotNullExpressionValue(l30.downloadAllButton, "downloadAllButton");
        e e1 = new e(this, 1);
        ViewKt.onClick$default(l30.downloadAllButton, 0L, 0, false, false, false, e1, 0x1F, null);
        String s1 = l30.getRoot().getResources().getString(Z0.ImageViewerActivity_all_download, new Object[]{v});
        l30.downloadAllText.setText(s1);
    }
}

