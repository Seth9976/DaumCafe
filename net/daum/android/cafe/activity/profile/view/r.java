package net.daum.android.cafe.activity.profile.view;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class r implements DialogInterface.OnClickListener {
    public final ProfileSettingViewInfoOpen b;

    public r(ProfileSettingViewInfoOpen profileSettingViewInfoOpen0) {
        super();
        this.b = profileSettingViewInfoOpen0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        this.b.c.setText(this.b.i[v]);
        this.b.m.setIdopenlvl(((String)this.b.l.get(this.b.i[v])));
        this.b.b.getMediator().onRequestChangeUserInfoOpen(this.b.m);
        dialogInterface0.dismiss();
    }
}

