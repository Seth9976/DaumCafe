package net.daum.android.cafe.activity.profile.view;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class t implements DialogInterface.OnClickListener {
    public final ProfileSettingViewInfoOpen b;

    public t(ProfileSettingViewInfoOpen profileSettingViewInfoOpen0) {
        super();
        this.b = profileSettingViewInfoOpen0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        this.b.d.setText(this.b.j[v]);
        this.b.m.setSaopenlvl(((String)this.b.l.get(this.b.j[v])));
        this.b.b.getMediator().onRequestChangeUserInfoOpen(this.b.m);
        dialogInterface0.dismiss();
    }
}

