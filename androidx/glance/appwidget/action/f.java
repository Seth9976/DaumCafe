package androidx.glance.appwidget.action;

import U7.l;
import a1.a;
import a1.h;
import a1.k;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.glance.appwidget.J0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;

public abstract class f {
    public static final Intent a(m m0, J0 j00) {
        if(m0 instanceof p) {
            return new Intent().setComponent(((p)m0).getComponentName());
        }
        if(m0 instanceof o) {
            return new Intent(j00.getContext(), ((o)m0).getReceiverClass());
        }
        if(m0 instanceof q) {
            return ((q)m0).getIntent();
        }
        if(!(m0 instanceof n)) {
            throw new NoWhenBranchMatchedException();
        }
        return new Intent(((n)m0).getAction()).setComponent(((n)m0).getComponentName());
    }

    public static final void applyAction(J0 j00, RemoteViews remoteViews0, a a0, int v) {
        Integer integer0 = j00.getActionTargetId();
        if(integer0 != null) {
            v = (int)integer0;
        }
        try {
            if(j00.isLazyCollectionDescendant()) {
                Intent intent0 = f.b(a0, j00, v, ApplyActionKt.getFillInIntentForAction.1.INSTANCE);
                if(a0 instanceof g && Build.VERSION.SDK_INT >= 0x1F) {
                    e.INSTANCE.setOnCheckedChangeResponse(remoteViews0, v, intent0);
                    return;
                }
                remoteViews0.setOnClickFillInIntent(v, intent0);
                return;
            }
            PendingIntent pendingIntent0 = f.c(a0, j00, v, ApplyActionKt.getPendingIntentForAction.1.INSTANCE, 0x4000000);
            if(a0 instanceof g && Build.VERSION.SDK_INT >= 0x1F) {
                e.INSTANCE.setOnCheckedChangeResponse(remoteViews0, v, pendingIntent0);
                return;
            }
            remoteViews0.setOnClickPendingIntent(v, pendingIntent0);
            return;
        }
        catch(Throwable throwable0) {
        }
        Log.e("GlanceAppWidget", "Unrecognized Action: " + a0, throwable0);
    }

    public static final Intent b(a a0, J0 j00, int v, l l0) {
        if(a0 instanceof k) {
            Intent intent0 = f.e(((k)a0), j00, ((a1.f)l0.invoke(((k)a0).getParameters())));
            if(intent0.getData() == null) {
                intent0.setData(ActionTrampolineKt.createUniqueUri$default(j00, v, ActionTrampolineType.CALLBACK, null, 8, null));
                return intent0;
            }
            return intent0;
        }
        if(a0 instanceof s) {
            Intent intent1 = f.d(((s)a0), j00);
            return ((s)a0).isForegroundService() ? ActionTrampolineKt.applyTrampolineIntent$default(intent1, j00, v, ActionTrampolineType.FOREGROUND_SERVICE, null, 8, null) : ActionTrampolineKt.applyTrampolineIntent$default(intent1, j00, v, ActionTrampolineType.SERVICE, null, 8, null);
        }
        if(a0 instanceof m) {
            return ActionTrampolineKt.applyTrampolineIntent$default(f.a(((m)a0), j00), j00, v, ActionTrampolineType.BROADCAST, null, 8, null);
        }
        if(a0 instanceof androidx.glance.appwidget.action.k) {
            Class class0 = ((androidx.glance.appwidget.action.k)a0).getCallbackClass();
            a1.f f0 = (a1.f)l0.invoke(((androidx.glance.appwidget.action.k)a0).getParameters());
            return ActionTrampolineKt.applyTrampolineIntent$default(ActionCallbackBroadcastReceiver.Companion.createIntent$glance_appwidget_release(j00.getContext(), class0, j00.getAppWidgetId(), f0), j00, v, ActionTrampolineType.BROADCAST, null, 8, null);
        }
        if(a0 instanceof h) {
            if(j00.getActionBroadcastReceiver() == null) {
                throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
            }
            return ActionTrampolineKt.applyTrampolineIntent$default(androidx.glance.appwidget.action.h.INSTANCE.createIntent$glance_appwidget_release(j00.getActionBroadcastReceiver(), ((h)a0).getKey(), j00.getAppWidgetId()), j00, v, ActionTrampolineType.BROADCAST, null, 8, null);
        }
        if(!(a0 instanceof g)) {
            throw new IllegalStateException(("Cannot create fill-in Intent for action type: " + a0).toString());
        }
        return f.b(((g)a0).getInnerAction(), j00, v, new ApplyActionKt.getActionParameters.1(((g)a0)));
    }

    public static final PendingIntent c(a a0, J0 j00, int v, l l0, int v1) {
        if(a0 instanceof k) {
            a1.f f0 = (a1.f)l0.invoke(((k)a0).getParameters());
            Context context0 = j00.getContext();
            Intent intent0 = f.e(((k)a0), j00, f0);
            if(intent0.getData() == null) {
                intent0.setData(ActionTrampolineKt.createUniqueUri$default(j00, v, ActionTrampolineType.CALLBACK, null, 8, null));
            }
            return PendingIntent.getActivity(context0, 0, intent0, v1 | 0x8000000, ((k)a0).getActivityOptions());
        }
        if(a0 instanceof s) {
            Intent intent1 = f.d(((s)a0), j00);
            if(intent1.getData() == null) {
                intent1.setData(ActionTrampolineKt.createUniqueUri$default(j00, v, ActionTrampolineType.CALLBACK, null, 8, null));
            }
            return ((s)a0).isForegroundService() ? d.INSTANCE.getForegroundServicePendingIntent(j00.getContext(), intent1) : PendingIntent.getService(j00.getContext(), 0, intent1, v1 | 0x8000000);
        }
        if(a0 instanceof m) {
            Context context1 = j00.getContext();
            Intent intent2 = f.a(((m)a0), j00);
            if(intent2.getData() == null) {
                intent2.setData(ActionTrampolineKt.createUniqueUri$default(j00, v, ActionTrampolineType.CALLBACK, null, 8, null));
            }
            return PendingIntent.getBroadcast(context1, 0, intent2, v1 | 0x8000000);
        }
        if(a0 instanceof androidx.glance.appwidget.action.k) {
            Class class0 = ((androidx.glance.appwidget.action.k)a0).getCallbackClass();
            a1.f f1 = (a1.f)l0.invoke(((androidx.glance.appwidget.action.k)a0).getParameters());
            Intent intent3 = ActionCallbackBroadcastReceiver.Companion.createIntent$glance_appwidget_release(j00.getContext(), class0, j00.getAppWidgetId(), f1);
            intent3.setData(ActionTrampolineKt.createUniqueUri$default(j00, v, ActionTrampolineType.CALLBACK, null, 8, null));
            return PendingIntent.getBroadcast(j00.getContext(), 0, intent3, v1 | 0x8000000);
        }
        if(a0 instanceof h) {
            if(j00.getActionBroadcastReceiver() == null) {
                throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
            }
            Intent intent4 = androidx.glance.appwidget.action.h.INSTANCE.createIntent$glance_appwidget_release(j00.getActionBroadcastReceiver(), ((h)a0).getKey(), j00.getAppWidgetId());
            intent4.setData(ActionTrampolineKt.createUniqueUri(j00, v, ActionTrampolineType.CALLBACK, ((h)a0).getKey()));
            return PendingIntent.getBroadcast(j00.getContext(), 0, intent4, v1 | 0x8000000);
        }
        if(!(a0 instanceof g)) {
            throw new IllegalStateException(("Cannot create PendingIntent for action type: " + a0).toString());
        }
        a a1 = ((g)a0).getInnerAction();
        ApplyActionKt.getActionParameters.1 applyActionKt$getActionParameters$10 = new ApplyActionKt.getActionParameters.1(((g)a0));
        if(Build.VERSION.SDK_INT >= 0x1F && !(((g)a0).getInnerAction() instanceof h)) {
            v1 = 0x2000000;
        }
        return f.c(a1, j00, v, applyActionKt$getActionParameters$10, v1);
    }

    public static final Intent d(s s0, J0 j00) {
        if(s0 instanceof u) {
            return new Intent().setComponent(((u)s0).getComponentName());
        }
        if(s0 instanceof t) {
            return new Intent(j00.getContext(), ((t)s0).getServiceClass());
        }
        if(!(s0 instanceof v)) {
            throw new NoWhenBranchMatchedException();
        }
        return ((v)s0).getIntent();
    }

    public static final Intent e(k k0, J0 j00, a1.f f0) {
        Intent intent0;
        if(k0 instanceof a1.m) {
            intent0 = new Intent().setComponent(((a1.m)k0).getComponentName());
        }
        else if(k0 instanceof a1.l) {
            intent0 = new Intent(j00.getContext(), ((a1.l)k0).getActivityClass());
        }
        else if(k0 instanceof r) {
            intent0 = ((r)k0).getIntent();
        }
        else {
            throw new IllegalStateException(("Action type not defined in app widget package: " + k0).toString());
        }
        Map map0 = f0.asMap();
        ArrayList arrayList0 = new ArrayList(map0.size());
        for(Object object0: map0.entrySet()) {
            arrayList0.add(kotlin.t.to(((a1.d)((Map.Entry)object0).getKey()).getName(), ((Map.Entry)object0).getValue()));
        }
        Pair[] arr_pair = (Pair[])arrayList0.toArray(new Pair[0]);
        intent0.putExtras(androidx.core.os.f.bundleOf(((Pair[])Arrays.copyOf(arr_pair, arr_pair.length))));
        return intent0;
    }
}

