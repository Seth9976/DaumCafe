package net.daum.android.cafe.activity.write.article.setting;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import net.daum.android.cafe.util.setting.PhotoSize;

public final class a implements DialogInterface.OnClickListener {
    public final int b;
    public final SettingWriteActivity c;

    public a(SettingWriteActivity settingWriteActivity0, int v) {
        this.b = v;
        this.c = settingWriteActivity0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        boolean z = true;
        SettingWriteActivity settingWriteActivity0 = this.c;
        switch(this.b) {
            case 0: {
                dialogInterface0.dismiss();
                settingWriteActivity0.h().setPhotoSize(PhotoSize.Companion.get(v));
                settingWriteActivity0.k();
                return;
            }
            case 1: {
                dialogInterface0.dismiss();
                if(v != 0) {
                    z = false;
                }
                settingWriteActivity0.h().setGuestOpen(z);
                settingWriteActivity0.i();
                return;
            }
            default: {
                dialogInterface0.dismiss();
                switch(v) {
                    case 0: {
                        settingWriteActivity0.h().setNotice(false);
                        settingWriteActivity0.h().setAllNotice(false);
                        break;
                    }
                    case 1: {
                        settingWriteActivity0.h().setNotice(true);
                        settingWriteActivity0.h().setAllNotice(false);
                        break;
                    }
                    default: {
                        if(v == 2) {
                            settingWriteActivity0.h().setNotice(true);
                            settingWriteActivity0.h().setAllNotice(true);
                        }
                    }
                }
                settingWriteActivity0.j();
            }
        }
    }
}

