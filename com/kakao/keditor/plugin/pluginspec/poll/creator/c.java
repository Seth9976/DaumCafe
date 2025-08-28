package com.kakao.keditor.plugin.pluginspec.poll.creator;

import android.view.View.OnClickListener;
import android.view.View;

public final class c implements View.OnClickListener {
    public final int b;
    public final PollItemListener c;

    public c(PollItemListener pollItemListener0, int v) {
        this.b = v;
        this.c = pollItemListener0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                PollFooterViewHolder._init_$lambda$2(this.c, view0);
                return;
            }
            case 1: {
                PollFooterViewHolder._init_$lambda$3(this.c, view0);
                return;
            }
            case 2: {
                PollFooterViewHolder._init_$lambda$4(this.c, view0);
                return;
            }
            default: {
                PollFooterViewHolder._init_$lambda$5(this.c, view0);
            }
        }
    }
}

