package com.kakao.common.widget;

import android.view.View.OnClickListener;
import android.view.View;

public final class b implements View.OnClickListener {
    public final int b;
    public final KeditorAlertDialog c;

    public b(KeditorAlertDialog keditorAlertDialog0, int v) {
        this.b = v;
        this.c = keditorAlertDialog0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                KeditorAlertDialog.onViewCreated$lambda$0(this.c, view0);
                return;
            }
            case 1: {
                KeditorAlertDialog.onViewCreated$lambda$1(this.c, view0);
                return;
            }
            default: {
                KeditorAlertDialog.onViewCreated$lambda$2(this.c, view0);
            }
        }
    }
}

