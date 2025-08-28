package androidx.glance.appwidget.action;

import U7.p;
import a1.e;
import a1.g;
import a1.j;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.glance.appwidget.AppWidgetUtilsKt;
import androidx.glance.appwidget.CoroutineBroadcastReceiverKt;
import androidx.glance.appwidget.f;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000B2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001F\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lkotlin/L;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Companion", "androidx/glance/appwidget/action/b", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ActionCallbackBroadcastReceiver extends BroadcastReceiver {
    public static final int $stable;
    public static final b Companion;

    static {
        ActionCallbackBroadcastReceiver.Companion = new b(null);
    }

    public ActionCallbackBroadcastReceiver() {
        super();
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        CoroutineBroadcastReceiverKt.goAsync$default(this, null, new p(context0, null) {
            final Context $context;
            final Intent $intent;
            int label;

            {
                this.$intent = intent0;
                this.$context = context0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.onReceive.1(this.$intent, this.$context, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.onReceive.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Bundle bundle0 = this.$intent.getExtras();
                            if(bundle0 == null) {
                                throw new IllegalArgumentException("The intent must have action parameters extras.");
                            }
                            Bundle bundle1 = bundle0.getBundle("ActionCallbackBroadcastReceiver:parameters");
                            if(bundle1 == null) {
                                throw new IllegalArgumentException("The intent must contain a parameters bundle using extra: ActionCallbackBroadcastReceiver:parameters");
                            }
                            j j0 = g.mutableActionParametersOf(new e[0]);
                            for(Object object2: bundle1.keySet()) {
                                j0.set(new a1.d(((String)object2)), bundle1.get(((String)object2)));
                            }
                            if(bundle0.containsKey("android.widget.extra.CHECKED")) {
                                j0.set(x.getToggleableStateKey(), O7.a.boxBoolean(bundle0.getBoolean("android.widget.extra.CHECKED")));
                            }
                            String s = bundle0.getString("ActionCallbackBroadcastReceiver:callbackClass");
                            if(s == null) {
                                throw new IllegalArgumentException("The intent must contain a work class name string using extra: ActionCallbackBroadcastReceiver:callbackClass");
                            }
                            if(!this.$intent.hasExtra("ActionCallbackBroadcastReceiver:appWidgetId")) {
                                throw new IllegalArgumentException("To update the widget, the intent must contain the AppWidgetId integer using extra: ActionCallbackBroadcastReceiver:appWidgetId");
                            }
                            f f0 = new f(bundle0.getInt("ActionCallbackBroadcastReceiver:appWidgetId"));
                            this.label = 1;
                            if(k.Companion.run(this.$context, s, f0, j0, this) == object1) {
                                return object1;
                            }
                        }
                        catch(CancellationException cancellationException0) {
                            throw cancellationException0;
                        }
                        catch(Throwable throwable0) {
                            AppWidgetUtilsKt.logException(throwable0);
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(CancellationException cancellationException0) {
                            throw cancellationException0;
                        }
                        catch(Throwable throwable0) {
                            AppWidgetUtilsKt.logException(throwable0);
                            return L.INSTANCE;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }
}

