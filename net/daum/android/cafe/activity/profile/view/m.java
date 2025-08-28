package net.daum.android.cafe.activity.profile.view;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.activity.photo.e;
import net.daum.android.cafe.activity.profile.ProfileSettingActivity;

public final class m implements View.OnClickListener {
    public final int b;
    public final p c;

    public m(p p0, int v) {
        this.b = v;
        this.c = p0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            p p0 = this.c;
            if(!p0.d) {
                p0.d = true;
                n n0 = new n(p0);
                ProfileSettingActivity profileSettingActivity0 = p0.a;
                if(p0.c) {
                    e.showWithRandom(profileSettingActivity0, n0);
                    return;
                }
                e.showWithoutDelete(profileSettingActivity0, n0);
            }
            return;
        }
        p p1 = this.c;
        if(!p1.d) {
            p1.d = true;
            n n1 = new n(p1);
            ProfileSettingActivity profileSettingActivity1 = p1.a;
            if(p1.c) {
                e.showWithRandom(profileSettingActivity1, n1);
                return;
            }
            e.showWithoutDelete(profileSettingActivity1, n1);
        }
    }
}

