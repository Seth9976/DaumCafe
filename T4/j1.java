package t4;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import u4.s;

public final class j1 implements Runnable {
    public final h1 b;
    public final k1 c;

    public j1(k1 k10, h1 h10) {
        super();
        this.c = k10;
        this.b = h10;
    }

    @Override
    public final void run() {
        if(!this.c.c) {
            return;
        }
        ConnectionResult connectionResult0 = this.b.b;
        if(connectionResult0.hasResolution()) {
            Intent intent0 = GoogleApiActivity.zaa(this.c.getActivity(), ((PendingIntent)s.checkNotNull(connectionResult0.getResolution())), this.b.a, false);
            this.c.b.startActivityForResult(intent0, 1);
            return;
        }
        Activity activity0 = this.c.getActivity();
        if(this.c.f.getErrorResolutionIntent(activity0, connectionResult0.getErrorCode(), null) != null) {
            Activity activity1 = this.c.getActivity();
            this.c.f.zag(activity1, this.c.b, connectionResult0.getErrorCode(), 2, this.c);
            return;
        }
        if(connectionResult0.getErrorCode() == 18) {
            Activity activity2 = this.c.getActivity();
            Dialog dialog0 = this.c.f.zab(activity2, this.c);
            Context context0 = this.c.getActivity().getApplicationContext();
            i1 i10 = new i1(this, dialog0);
            this.c.f.zac(context0, i10);
            return;
        }
        this.c.d.set(null);
        this.c.b(connectionResult0, this.b.a);
    }
}

