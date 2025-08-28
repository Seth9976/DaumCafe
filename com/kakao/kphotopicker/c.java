package com.kakao.kphotopicker;

import android.view.View.OnClickListener;
import android.view.View;

public final class c implements View.OnClickListener {
    public final int b;
    public final PickerFragment c;

    public c(PickerFragment pickerFragment0, int v) {
        this.b = v;
        this.c = pickerFragment0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                PickerFragment.initViews$lambda$2$lambda$1(this.c, view0);
                return;
            }
            case 1: {
                PickerFragment.initViews$lambda$8(this.c, view0);
                return;
            }
            case 2: {
                PickerFragment.initViews$lambda$10$lambda$9(this.c, view0);
                return;
            }
            default: {
                PickerFragment.initViews$lambda$11(this.c, view0);
            }
        }
    }
}

