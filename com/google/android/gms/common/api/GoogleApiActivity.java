package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender.SendIntentException;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.ui.contentcapture.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepName;
import s4.c;
import t4.i;
import u4.s;

@KeepName
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {
    public int b;

    public GoogleApiActivity() {
        super();
        this.b = 0;
    }

    @Override  // android.app.Activity
    public final void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v == 1) {
            boolean z = this.getIntent().getBooleanExtra("notify_manager", true);
            this.b = 0;
            this.setResult(v1, intent0);
            if(z) {
                i i0 = i.zam(this);
                switch(v1) {
                    case -1: {
                        i0.zaA();
                        break;
                    }
                    case 0: {
                        i0.zaz(new ConnectionResult(13, null), this.getIntent().getIntExtra("failing_client_id", -1));
                    }
                }
            }
        }
        else if(v == 2) {
            this.b = 0;
            this.setResult(v1, intent0);
        }
        this.finish();
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public final void onCancel(DialogInterface dialogInterface0) {
        this.b = 0;
        this.setResult(0);
        this.finish();
    }

    @Override  // android.app.Activity
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(bundle0 != null) {
            this.b = bundle0.getInt("resolution");
        }
        if(this.b != 1) {
            Bundle bundle1 = this.getIntent().getExtras();
            if(bundle1 == null) {
                Log.e("GoogleApiActivity", "Activity started without extras");
                this.finish();
                return;
            }
            PendingIntent pendingIntent0 = (PendingIntent)bundle1.get("pending_intent");
            Integer integer0 = (Integer)bundle1.get("error_code");
            if(pendingIntent0 == null && integer0 == null) {
                Log.e("GoogleApiActivity", "Activity started without resolution");
                this.finish();
                return;
            }
            if(pendingIntent0 != null) {
                try {
                    this.startIntentSenderForResult(pendingIntent0.getIntentSender(), 1, null, 0, 0, 0);
                    this.b = 1;
                }
                catch(ActivityNotFoundException activityNotFoundException0) {
                    if(bundle1.getBoolean("notify_manager", true)) {
                        i.zam(this).zaz(new ConnectionResult(22, null), this.getIntent().getIntExtra("failing_client_id", -1));
                    }
                    else {
                        String s = pendingIntent0.toString();
                        String s1 = a.s(new StringBuilder(s.length() + 36), "Activity not found while launching ", s, ".");
                        if(Build.FINGERPRINT.contains("generic")) {
                            s1 = s1 + " This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.";
                        }
                        Log.e("GoogleApiActivity", s1, activityNotFoundException0);
                    }
                    this.b = 1;
                    this.finish();
                }
                catch(IntentSender.SendIntentException intentSender$SendIntentException0) {
                    Log.e("GoogleApiActivity", "Failed to launch pendingIntent", intentSender$SendIntentException0);
                    this.finish();
                }
                return;
            }
            c.getInstance().showErrorDialogFragment(this, ((int)(((Integer)s.checkNotNull(integer0)))), 2, this);
            this.b = 1;
        }
    }

    @Override  // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle0) {
        bundle0.putInt("resolution", this.b);
        super.onSaveInstanceState(bundle0);
    }

    public static Intent zaa(Context context0, PendingIntent pendingIntent0, int v, boolean z) {
        Intent intent0 = new Intent(context0, GoogleApiActivity.class);
        intent0.putExtra("pending_intent", pendingIntent0);
        intent0.putExtra("failing_client_id", v);
        intent0.putExtra("notify_manager", z);
        return intent0;
    }
}

