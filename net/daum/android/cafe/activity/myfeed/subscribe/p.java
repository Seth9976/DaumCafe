package net.daum.android.cafe.activity.myfeed.subscribe;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class p implements a {
    public final int b;
    public final w c;
    public final String d;
    public final String e;

    public p(w w0, String s, String s1, int v) {
        this.b = v;
        this.c = w0;
        this.d = s;
        this.e = s1;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                w.access$getViewModel(this.c).unsubscribeHotple(this.d, this.e);
                t.click$default(Section.top, Page.my_feed, Layer.unsubscribe_btn, null, null, null, 56, null);
                return L.INSTANCE;
            }
            case 1: {
                w.access$getViewModel(this.c).unsubscribeBoard(this.d, this.e);
                t.click$default(Section.top, Page.my_feed, Layer.unsubscribe_btn, null, null, null, 56, null);
                return L.INSTANCE;
            }
            default: {
                w.access$getViewModel(this.c).unsubscribeFriend(this.d, this.e);
                t.click$default(Section.top, Page.my_feed, Layer.unsubscribe_btn, null, null, null, 56, null);
                return L.INSTANCE;
            }
        }
    }
}

