package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.Cafe;
import va.h;

public final class s implements View.OnClickListener {
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public s(n n0, boolean z, t t0) {
        this.b = 0;
        super();
        this.d = n0;
        this.c = z;
        this.e = t0;
    }

    public s(h h0, Cafe cafe0, boolean z) {
        this.b = 1;
        super();
        this.d = h0;
        this.e = cafe0;
        this.c = z;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            ((net.daum.android.cafe.activity.myhome.t)((h)this.d).b).onClickCafeImage(((Cafe)this.e));
            if(this.c) {
                net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.my_cafe, Layer.favorite_cafe_title, null, null, null, 56, null);
                return;
            }
            net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.my_cafe, Layer.my_cafe_title, null, null, null, 56, null);
            return;
        }
        ((n)this.d).setExpanded(!this.c);
        ((t)this.e).b.invoke(Boolean.valueOf(!this.c));
    }
}

