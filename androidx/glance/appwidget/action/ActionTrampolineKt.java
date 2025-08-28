package androidx.glance.appwidget.action;

import U7.a;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri.Builder;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.StrictMode.VmPolicy.Builder;
import android.os.StrictMode.VmPolicy;
import android.os.StrictMode;
import androidx.glance.appwidget.J0;
import g0.q;
import kotlin.L;

public abstract class ActionTrampolineKt {
    public static final void allowUnsafeIntentLaunch(a a0) {
        StrictMode.VmPolicy strictMode$VmPolicy1;
        StrictMode.VmPolicy strictMode$VmPolicy0 = StrictMode.getVmPolicy();
        if(Build.VERSION.SDK_INT >= 0x1F) {
            StrictMode.VmPolicy.Builder strictMode$VmPolicy$Builder0 = new StrictMode.VmPolicy.Builder(strictMode$VmPolicy0);
            strictMode$VmPolicy1 = w.INSTANCE.permitUnsafeIntentLaunch(strictMode$VmPolicy$Builder0).build();
        }
        else {
            strictMode$VmPolicy1 = new StrictMode.VmPolicy.Builder().build();
        }
        StrictMode.setVmPolicy(strictMode$VmPolicy1);
        a0.invoke();
        StrictMode.setVmPolicy(strictMode$VmPolicy0);
    }

    public static final Intent applyTrampolineIntent(Intent intent0, J0 j00, int v, ActionTrampolineType actionTrampolineType0, Bundle bundle0) {
        Intent intent1 = new Intent(j00.getContext(), (actionTrampolineType0 == ActionTrampolineType.ACTIVITY ? ActionTrampolineActivity.class : InvisibleActionTrampolineActivity.class));
        intent1.setData(ActionTrampolineKt.createUniqueUri$default(j00, v, actionTrampolineType0, null, 8, null));
        intent1.putExtra("ACTION_TYPE", actionTrampolineType0.name());
        intent1.putExtra("ACTION_INTENT", intent0);
        if(bundle0 != null) {
            intent1.putExtra("ACTIVITY_OPTIONS", bundle0);
        }
        return intent1;
    }

    public static Intent applyTrampolineIntent$default(Intent intent0, J0 j00, int v, ActionTrampolineType actionTrampolineType0, Bundle bundle0, int v1, Object object0) {
        if((v1 & 8) != 0) {
            bundle0 = null;
        }
        return ActionTrampolineKt.applyTrampolineIntent(intent0, j00, v, actionTrampolineType0, bundle0);
    }

    public static final Uri createUniqueUri(J0 j00, int v, ActionTrampolineType actionTrampolineType0, String s) {
        Uri.Builder uri$Builder0 = new Uri.Builder();
        uri$Builder0.scheme("glance-action");
        uri$Builder0.path(actionTrampolineType0.name());
        uri$Builder0.appendQueryParameter("appWidgetId", String.valueOf(j00.getAppWidgetId()));
        uri$Builder0.appendQueryParameter("viewId", String.valueOf(v));
        uri$Builder0.appendQueryParameter("viewSize", q.toString-impl(j00.getLayoutSize-MYxV2XQ()));
        uri$Builder0.appendQueryParameter("extraData", s);
        if(j00.isLazyCollectionDescendant()) {
            uri$Builder0.appendQueryParameter("lazyCollection", String.valueOf(j00.getLayoutCollectionViewId()));
            uri$Builder0.appendQueryParameter("lazeViewItem", String.valueOf(j00.getLayoutCollectionItemId()));
        }
        return uri$Builder0.build();
    }

    public static Uri createUniqueUri$default(J0 j00, int v, ActionTrampolineType actionTrampolineType0, String s, int v1, Object object0) {
        if((v1 & 8) != 0) {
            s = "";
        }
        return ActionTrampolineKt.createUniqueUri(j00, v, actionTrampolineType0, s);
    }

    public static final void launchTrampolineAction(Activity activity0, Intent intent0) {
        Parcelable parcelable0 = intent0.getParcelableExtra("ACTION_INTENT");
        if(parcelable0 == null) {
            throw new IllegalArgumentException("List adapter activity trampoline invoked without specifying target intent.");
        }
        if(intent0.hasExtra("android.widget.extra.CHECKED")) {
            ((Intent)parcelable0).putExtra("android.widget.extra.CHECKED", intent0.getBooleanExtra("android.widget.extra.CHECKED", false));
        }
        String s = intent0.getStringExtra("ACTION_TYPE");
        if(s == null) {
            throw new IllegalArgumentException("List adapter activity trampoline invoked without trampoline type");
        }
        ActionTrampolineKt.allowUnsafeIntentLaunch(new a(s, activity0, ((Intent)parcelable0), intent0.getBundleExtra("ACTIVITY_OPTIONS")) {
            final Intent $actionIntent;
            final Bundle $activityOptions;
            final Activity $this_launchTrampolineAction;
            final String $type;

            {
                this.$type = s;
                this.$this_launchTrampolineAction = activity0;
                this.$actionIntent = intent0;
                this.$activityOptions = bundle0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                switch(c.$EnumSwitchMapping$0[ActionTrampolineType.valueOf(this.$type).ordinal()]) {
                    case 1: {
                        this.$this_launchTrampolineAction.startActivity(this.$actionIntent, this.$activityOptions);
                        return;
                    }
                    case 2: 
                    case 3: {
                        this.$this_launchTrampolineAction.sendBroadcast(this.$actionIntent);
                        return;
                    }
                    case 4: {
                        this.$this_launchTrampolineAction.startService(this.$actionIntent);
                        return;
                    }
                    case 5: {
                        i.INSTANCE.startForegroundService(this.$this_launchTrampolineAction, this.$actionIntent);
                    }
                }
            }
        });
        activity0.finish();
    }
}

