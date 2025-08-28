package androidx.glance.appwidget;

import U7.p;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000B2\u00020\u0001:\u0001\u000BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001F\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/glance/appwidget/UnmanagedSessionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lkotlin/L;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Companion", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class UnmanagedSessionReceiver extends BroadcastReceiver {
    public static final int $stable;
    public static final UnmanagedSessionReceiver.Companion Companion;
    public static final LinkedHashMap a;

    static {
        UnmanagedSessionReceiver.Companion = new UnmanagedSessionReceiver.Companion(null);
        UnmanagedSessionReceiver.a = new LinkedHashMap();
    }

    public UnmanagedSessionReceiver() {
        super();
    }

    public static final Map access$getActiveSessions$cp() {
        return UnmanagedSessionReceiver.a;
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        if(A.areEqual(intent0.getAction(), "ACTION_TRIGGER_LAMBDA")) {
            String s = intent0.getStringExtra("EXTRA_ACTION_KEY");
            if(s == null) {
                throw new IllegalStateException("Intent is missing ActionKey extra");
            }
            int v = intent0.getIntExtra("EXTRA_APPWIDGET_ID", -1);
            if(v == -1) {
                throw new IllegalStateException("Intent is missing AppWidgetId extra");
            }
            AppWidgetSession appWidgetSession0 = UnmanagedSessionReceiver.Companion.getSession(v);
            if(appWidgetSession0 != null) {
                CoroutineBroadcastReceiverKt.goAsync(this, j0.getMain(), new p(s, null) {
                    final String $actionKey;
                    final AppWidgetSession $session;
                    int label;

                    {
                        this.$session = appWidgetSession0;
                        this.$actionKey = s;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.glance.appwidget.UnmanagedSessionReceiver.onReceive.1.1(this.$session, this.$actionKey, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.glance.appwidget.UnmanagedSessionReceiver.onReceive.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return this.$session.runLambda(this.$actionKey, this) == object1 ? object1 : L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                });
                return;
            }
            Log.e("GlanceAppWidget", "A lambda created by an unmanaged glance session cannot be servicedbecause that session is no longer running.");
        }
    }
}

