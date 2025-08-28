package net.daum.android.cafe.activity.myfeed.subscribe;

import Bc.d;
import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import pa.c;

public final class t implements c {
    public final w a;

    public t(w w0) {
        super();
        this.a = w0;
    }

    @Override  // pa.c
    public void onArticleClick(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "schemeUrl");
        A.checkNotNullParameter(s1, "category");
        A.checkNotNullParameter(s2, "title");
        Context context0 = this.a.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        d.INSTANCE.openCafeSchemeOrWebBrowserActivity(context0, s);
        Map map0 = new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, s1, s2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFF9F, null).toMap();
        net.daum.android.cafe.external.tiara.t.click(Section.top, Page.my_feed, Layer.feed_category, map0);
    }
}

