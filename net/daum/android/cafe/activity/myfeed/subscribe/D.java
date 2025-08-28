package net.daum.android.cafe.activity.myfeed.subscribe;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class d implements View.OnClickListener {
    public final int b;
    public final w c;

    public d(w w0, int v) {
        this.b = v;
        this.c = w0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        w w0 = this.c;
        switch(this.b) {
            case 0: {
                SubscribeViewModel.loadInit$default(w0.m(), null, null, 3, null);
                t.click$default(Section.top, Page.my_feed, Layer.new_post_btn, null, null, null, 56, null);
                return;
            }
            case 1: {
                if(view0.getId() == T0.error_layout_button_retry) {
                    SubscribeViewModel.loadInit$default(w0.m(), null, null, 3, null);
                }
                return;
            }
            default: {
                w0.m().showNewArticleButtonIfHasNewFeed();
                t.click$default(Section.top, Page.my_feed, Layer.top_feed_btn, null, null, null, 56, null);
            }
        }
    }
}

