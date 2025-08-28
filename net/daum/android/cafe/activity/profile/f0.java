package net.daum.android.cafe.activity.profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

public final class f0 {
    public final Intent a;
    public final Context b;

    public f0(Context context0) {
        super();
        this.b = context0;
        this.a = new Intent(context0, ProfileSettingResetActivity.class);
    }

    public f0 flags(int v) {
        this.a.setFlags(v);
        return this;
    }

    public Intent get() {
        return this.a;
    }

    public f0 grpcode(String s) {
        this.a.putExtra("grpcode", s);
        return this;
    }

    public void start() {
        this.b.startActivity(this.a);
    }

    public void startForResult(int v) {
        Context context0 = this.b;
        Intent intent0 = this.a;
        if(context0 instanceof Activity) {
            ((Activity)context0).startActivityForResult(intent0, v);
            return;
        }
        context0.startActivity(intent0);
    }

    public f0 userid(String s) {
        this.a.putExtra("userid", s);
        return this;
    }
}

