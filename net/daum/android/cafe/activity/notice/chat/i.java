package net.daum.android.cafe.activity.notice.chat;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.T0;

public final class i implements View.OnClickListener {
    public final int b;
    public final NoticeChatSubTabFragment c;

    public i(NoticeChatSubTabFragment noticeChatSubTabFragment0, int v) {
        this.b = v;
        this.c = noticeChatSubTabFragment0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        NoticeChatSubTabFragment noticeChatSubTabFragment0 = this.c;
        if(this.b != 0) {
            if(view0.getId() == T0.error_layout_button_retry) {
                noticeChatSubTabFragment0.onRefresh();
            }
            return;
        }
        noticeChatSubTabFragment0.loadData(true);
    }
}

