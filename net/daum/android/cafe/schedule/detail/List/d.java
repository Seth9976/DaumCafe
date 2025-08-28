package net.daum.android.cafe.schedule.detail.List;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.activity.image.ImageViewerActivity;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class d implements View.OnClickListener {
    public final String b;
    public final h c;

    public d(h h0, String s) {
        super();
        this.c = h0;
        this.b = s;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        t.click(Section.calendar, Page.article_view, Layer.image_2);
        ImageViewerActivity.start(this.c.a.getRoot().getContext(), this.b);
    }
}

