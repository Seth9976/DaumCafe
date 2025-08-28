package com.kakao.keditor.plugin.pluginspec.grammarcheck;

import android.view.View.OnClickListener;
import android.view.View;

public final class b implements View.OnClickListener {
    public final int b;
    public final GrammarEditBottomView c;

    public b(GrammarEditBottomView grammarEditBottomView0, int v) {
        this.b = v;
        this.c = grammarEditBottomView0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            GrammarEditBottomView._init_$lambda$1(this.c, view0);
            return;
        }
        GrammarEditBottomView._init_$lambda$0(this.c, view0);
    }
}

