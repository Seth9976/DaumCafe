package net.daum.android.cafe.schedule.detail.List;

import android.content.Intent;
import android.net.Uri;
import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class e implements View.OnClickListener {
    public final String b;
    public final h c;

    public e(h h0, String s) {
        super();
        this.c = h0;
        this.b = s;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        t.click(Section.calendar, Page.article_view, Layer.place);
        Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse(("geo:0,0?q=" + this.b)));
        this.c.a.tvLocation.getContext().startActivity(intent0);
    }
}

