package androidx.activity;

import F9.n;
import android.content.Intent;
import android.content.IntentSender.SendIntentException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.m;
import j.a;
import j.b;
import kotlin.jvm.internal.A;
import s0.l;
import s0.r;

public final class q extends m {
    public final ComponentActivity h;

    public q(ComponentActivity componentActivity0) {
        this.h = componentActivity0;
        super();
    }

    @Override  // androidx.activity.result.m
    public void onLaunch(int v, b b0, Object object0, r r0) {
        Bundle bundle2;
        A.checkNotNullParameter(b0, "contract");
        ComponentActivity componentActivity0 = this.h;
        a a0 = b0.getSynchronousResult(componentActivity0, object0);
        if(a0 != null) {
            new Handler(Looper.getMainLooper()).post(new n(this, v, a0, 1));
            return;
        }
        Intent intent0 = b0.createIntent(componentActivity0, object0);
        if(intent0.getExtras() != null) {
            Bundle bundle0 = intent0.getExtras();
            A.checkNotNull(bundle0);
            if(bundle0.getClassLoader() == null) {
                intent0.setExtrasClassLoader(componentActivity0.getClassLoader());
            }
        }
        if(intent0.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundle1 = intent0.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intent0.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle2 = bundle1;
        }
        else {
            bundle2 = r0 == null ? null : r0.toBundle();
        }
        if(A.areEqual("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", intent0.getAction())) {
            String[] arr_s = intent0.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if(arr_s == null) {
                arr_s = new String[0];
            }
            l.requestPermissions(componentActivity0, arr_s, v);
            return;
        }
        if(A.areEqual("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", intent0.getAction())) {
            IntentSenderRequest intentSenderRequest0 = (IntentSenderRequest)intent0.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                A.checkNotNull(intentSenderRequest0);
                l.startIntentSenderForResult(componentActivity0, intentSenderRequest0.getIntentSender(), v, intentSenderRequest0.getFillInIntent(), intentSenderRequest0.getFlagsMask(), intentSenderRequest0.getFlagsValues(), 0, bundle2);
            }
            catch(IntentSender.SendIntentException intentSender$SendIntentException0) {
                new Handler(Looper.getMainLooper()).post(new n(this, v, intentSender$SendIntentException0, 2));
            }
            return;
        }
        l.startActivityForResult(componentActivity0, intent0, v, bundle2);
    }
}

