package net.daum.android.cafe.activity.profile.view;

import android.view.View.OnClickListener;
import android.view.View;

public final class q implements View.OnClickListener {
    public final int b;
    public final ProfileSettingViewInfoOpen c;

    public q(ProfileSettingViewInfoOpen profileSettingViewInfoOpen0, int v) {
        this.b = v;
        this.c = profileSettingViewInfoOpen0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                this.c.selectLdtOpenLevel();
                return;
            }
            case 1: {
                this.c.selectIdOpenLevel();
                return;
            }
            default: {
                this.c.selectSaOpenLevel();
            }
        }
    }
}

