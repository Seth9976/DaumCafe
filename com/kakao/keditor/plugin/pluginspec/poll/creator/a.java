package com.kakao.keditor.plugin.pluginspec.poll.creator;

import android.view.View.OnClickListener;
import android.view.View;

public final class a implements View.OnClickListener {
    public final int b;
    public final PollItemListener c;
    public final PollAddItemViewHolder d;

    public a(PollItemListener pollItemListener0, PollAddItemViewHolder pollAddItemViewHolder0, int v) {
        this.b = v;
        this.c = pollItemListener0;
        this.d = pollAddItemViewHolder0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            PollAddItemViewHolder._init_$lambda$1(this.c, this.d, view0);
            return;
        }
        PollAddItemViewHolder._init_$lambda$0(this.c, this.d, view0);
    }
}

