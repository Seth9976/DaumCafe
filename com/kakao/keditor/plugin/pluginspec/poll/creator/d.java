package com.kakao.keditor.plugin.pluginspec.poll.creator;

import android.view.View.OnClickListener;
import android.view.View;

public final class d implements View.OnClickListener {
    public final int b;
    public final PollItemListener c;
    public final PollItemViewHolder d;

    public d(PollItemListener pollItemListener0, PollItemViewHolder pollItemViewHolder0, int v) {
        this.b = v;
        this.c = pollItemListener0;
        this.d = pollItemViewHolder0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            PollItemViewHolder._init_$lambda$3(this.c, this.d, view0);
            return;
        }
        PollItemViewHolder._init_$lambda$0(this.c, this.d, view0);
    }
}

