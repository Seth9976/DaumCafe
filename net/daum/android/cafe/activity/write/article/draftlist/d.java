package net.daum.android.cafe.activity.write.article.draftlist;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.T0;

public final class d implements View.OnClickListener {
    public final int b;
    public final DraftListActivity c;

    public d(DraftListActivity draftListActivity0, int v) {
        this.b = v;
        this.c = draftListActivity0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        DraftListActivity draftListActivity0 = this.c;
        switch(this.b) {
            case 0: {
                draftListActivity0.h().setMode(Mode.Edit);
                return;
            }
            case 1: {
                draftListActivity0.finish();
                return;
            }
            case 2: {
                draftListActivity0.h().setMode(Mode.List);
                return;
            }
            default: {
                if(view0.getId() == T0.error_layout_button_retry) {
                    draftListActivity0.h().loadList();
                }
            }
        }
    }
}

