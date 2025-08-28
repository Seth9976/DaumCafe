package androidx.glance.appwidget;

import U7.p;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Y0;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.snapshots.c;
import androidx.compose.runtime.snapshots.l;
import androidx.glance.m;
import androidx.glance.session.Session;
import androidx.glance.state.GlanceState;
import androidx.glance.state.a;
import androidx.glance.state.b;
import g0.q;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.collections.G0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.D;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.P0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.f0;

public final class AppWidgetSession extends Session {
    public static final int $stable = 0;
    @Deprecated
    public static final boolean DEBUG = false;
    @Deprecated
    public static final String TAG = "AppWidgetSession";
    public final GlanceAppWidget d;
    public final f e;
    public final a f;
    public final ComponentName g;
    public final B0 h;
    public final boolean i;
    public final D0 j;
    public final D0 k;
    public Map l;
    public final D m;
    public final P n;

    static {
        new h(null);
        AppWidgetSession.$stable = 8;
    }

    public AppWidgetSession(GlanceAppWidget glanceAppWidget0, f f0, Bundle bundle0, a a0, ComponentName componentName0, B0 b00, boolean z, Object object0) {
        super(AppWidgetUtilsKt.toSessionKey(f0));
        this.d = glanceAppWidget0;
        this.e = f0;
        this.f = a0;
        this.g = componentName0;
        this.h = b00;
        this.i = z;
        if(AppWidgetUtilsKt.isFakeId(f0)) {
            if(componentName0 == null) {
                throw new IllegalArgumentException("If the AppWidgetSession is not created for a bound widget, you must provide a lambda action receiver");
            }
            if(z) {
                throw new IllegalArgumentException("Cannot publish RemoteViews to AppWidgetManager since we are not running for a bound widget");
            }
        }
        this.j = N1.mutableStateOf(object0, N1.neverEqualPolicy());
        this.k = N1.mutableStateOf(bundle0, N1.neverEqualPolicy());
        this.l = G0.emptyMap();
        this.m = Q0.Job$default(null, 1, null);
        this.n = f0.MutableStateFlow(null);
    }

    public AppWidgetSession(GlanceAppWidget glanceAppWidget0, f f0, Bundle bundle0, a a0, ComponentName componentName0, B0 b00, boolean z, Object object0, int v, s s0) {
        a a1 = (v & 8) == 0 ? a0 : GlanceState.INSTANCE;
        this(glanceAppWidget0, f0, ((v & 4) == 0 ? bundle0 : null), a1, ((v & 16) == 0 ? componentName0 : null), ((v & 0x20) == 0 ? b00 : glanceAppWidget0.getSizeMode()), ((v & 0x40) == 0 ? z : true), ((v & 0x80) == 0 ? object0 : null));
    }

    public static final Object access$getGlanceState(AppWidgetSession appWidgetSession0) {
        return appWidgetSession0.j.getValue();
    }

    public static final Bundle access$getOptions(AppWidgetSession appWidgetSession0) {
        return (Bundle)appWidgetSession0.k.getValue();
    }

    public static final void access$setGlanceState(AppWidgetSession appWidgetSession0, Object object0) {
        appWidgetSession0.j.setValue(object0);
    }

    public static final void access$setOptions(AppWidgetSession appWidgetSession0, Bundle bundle0) {
        appWidgetSession0.k.setValue(bundle0);
    }

    public s0 createRootEmittable() {
        return new s0(50);
    }

    @Override  // androidx.glance.session.Session
    public androidx.glance.s createRootEmittable() {
        return this.createRootEmittable();
    }

    public final P getLastRemoteViews$glance_appwidget_release() {
        return this.n;
    }

    @Override  // androidx.glance.session.Session
    public void onClosed() {
        L0.cancel$default(this.m, null, 1, null);
    }

    @Override  // androidx.glance.session.Session
    public Object onCompositionError(Context context0, Throwable throwable0, d d0) {
        AppWidgetUtilsKt.logException(throwable0);
        if(!this.i) {
            throw throwable0;
        }
        this.d.onCompositionError(context0, this.e, this.e.getAppWidgetId(), throwable0);
        return L.INSTANCE;
    }

    @Override  // androidx.glance.session.Session
    public Object processEmittableTree(Context context0, androidx.glance.s s0, d d0) {
        ComponentName componentName1;
        Throwable throwable0;
        AppWidgetSession appWidgetSession0;
        Context context1;
        androidx.glance.s s1;
        androidx.glance.appwidget.AppWidgetSession.processEmittableTree.1 appWidgetSession$processEmittableTree$10;
        if(d0 instanceof androidx.glance.appwidget.AppWidgetSession.processEmittableTree.1) {
            appWidgetSession$processEmittableTree$10 = (androidx.glance.appwidget.AppWidgetSession.processEmittableTree.1)d0;
            int v = appWidgetSession$processEmittableTree$10.label;
            if((v & 0x80000000) == 0) {
                appWidgetSession$processEmittableTree$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        AppWidgetSession.this = appWidgetSession0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AppWidgetSession.this.processEmittableTree(null, null, this);
                    }
                };
            }
            else {
                appWidgetSession$processEmittableTree$10.label = v ^ 0x80000000;
            }
        }
        else {
            appWidgetSession$processEmittableTree$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    AppWidgetSession.this = appWidgetSession0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AppWidgetSession.this.processEmittableTree(null, null, this);
                }
            };
        }
        Object object0 = appWidgetSession$processEmittableTree$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(appWidgetSession$processEmittableTree$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(IgnoreResultKt.shouldIgnoreResult(s0)) {
                    return O7.a.boxBoolean(false);
                }
                A.checkNotNull(s0, "null cannot be cast to non-null type androidx.glance.appwidget.RemoteViewsRoot");
                s0 s00 = (s0)s0;
                appWidgetSession$processEmittableTree$10.L$0 = this;
                appWidgetSession$processEmittableTree$10.L$1 = context0;
                appWidgetSession$processEmittableTree$10.L$2 = s0;
                appWidgetSession$processEmittableTree$10.label = 1;
                object0 = LayoutConfiguration.Companion.load$glance_appwidget_release(context0, this.e.getAppWidgetId(), appWidgetSession$processEmittableTree$10);
                if(object0 == object1) {
                    return object1;
                }
                appWidgetSession0 = this;
                context1 = context0;
                s1 = s0;
                break;
            }
            case 1: {
                s1 = (androidx.glance.s)appWidgetSession$processEmittableTree$10.L$2;
                context1 = (Context)appWidgetSession$processEmittableTree$10.L$1;
                appWidgetSession0 = (AppWidgetSession)appWidgetSession$processEmittableTree$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: 
            case 3: 
            case 4: {
                r.throwOnFailure(object0);
                H0.INSTANCE.endGlanceAppWidgetUpdate();
                return O7.a.boxBoolean(true);
            }
            case 5: {
                throwable0 = (Throwable)appWidgetSession$processEmittableTree$10.L$0;
                r.throwOnFailure(object0);
                H0.INSTANCE.endGlanceAppWidgetUpdate();
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        LayoutConfiguration layoutConfiguration0 = (LayoutConfiguration)object0;
        AppWidgetManager appWidgetManager0 = AppWidgetUtilsKt.getAppWidgetManager(context1);
        try {
            ComponentName componentName0 = appWidgetSession0.g;
            f f0 = appWidgetSession0.e;
            if(componentName0 == null) {
                AppWidgetProviderInfo appWidgetProviderInfo0 = appWidgetManager0.getAppWidgetInfo(f0.getAppWidgetId());
                if(appWidgetProviderInfo0 == null) {
                    throw new IllegalArgumentException(("No app widget info for " + f0.getAppWidgetId()).toString());
                }
                componentName1 = appWidgetProviderInfo0.provider;
            }
            else {
                componentName1 = componentName0;
            }
            NormalizeCompositionTreeKt.normalizeCompositionTree(((s0)s1));
            appWidgetSession0.l = NormalizeCompositionTreeKt.updateLambdaActionKeys(s1);
            RemoteViews remoteViews0 = v0.translateComposition-KpG6l20(context1, f0.getAppWidgetId(), ((s0)s1), layoutConfiguration0, layoutConfiguration0.addLayout(s1), q.Companion.getUnspecified-MYxV2XQ(), componentName1);
            if(appWidgetSession0.i) {
                appWidgetManager0.updateAppWidget(f0.getAppWidgetId(), remoteViews0);
            }
            ((StateFlowImpl)appWidgetSession0.n).setValue(remoteViews0);
            goto label_85;
        }
        catch(CancellationException unused_ex) {
        }
        catch(Throwable throwable1) {
            goto label_64;
        }
        appWidgetSession$processEmittableTree$10.L$0 = null;
        appWidgetSession$processEmittableTree$10.L$1 = null;
        appWidgetSession$processEmittableTree$10.L$2 = null;
        appWidgetSession$processEmittableTree$10.label = 3;
        if(layoutConfiguration0.save(appWidgetSession$processEmittableTree$10) == object1) {
            return object1;
            try {
            label_64:
                appWidgetSession0.getClass();
                AppWidgetUtilsKt.logException(throwable1);
                if(!appWidgetSession0.i) {
                    throw throwable1;
                }
                appWidgetSession0.d.onCompositionError(context1, appWidgetSession0.e, appWidgetSession0.e.getAppWidgetId(), throwable1);
            }
            catch(Throwable throwable0) {
                appWidgetSession$processEmittableTree$10.L$0 = throwable0;
                appWidgetSession$processEmittableTree$10.L$1 = null;
                appWidgetSession$processEmittableTree$10.L$2 = null;
                appWidgetSession$processEmittableTree$10.label = 5;
                if(layoutConfiguration0.save(appWidgetSession$processEmittableTree$10) == object1) {
                    return object1;
                }
                H0.INSTANCE.endGlanceAppWidgetUpdate();
                throw throwable0;
            }
            appWidgetSession$processEmittableTree$10.L$0 = null;
            appWidgetSession$processEmittableTree$10.L$1 = null;
            appWidgetSession$processEmittableTree$10.L$2 = null;
            appWidgetSession$processEmittableTree$10.label = 4;
            if(layoutConfiguration0.save(appWidgetSession$processEmittableTree$10) == object1) {
                return object1;
            label_85:
                appWidgetSession$processEmittableTree$10.L$0 = null;
                appWidgetSession$processEmittableTree$10.L$1 = null;
                appWidgetSession$processEmittableTree$10.L$2 = null;
                appWidgetSession$processEmittableTree$10.label = 2;
                if(layoutConfiguration0.save(appWidgetSession$processEmittableTree$10) == object1) {
                    return object1;
                }
            }
        }
        H0.INSTANCE.endGlanceAppWidgetUpdate();
        return O7.a.boxBoolean(true);
    }

    @Override  // androidx.glance.session.Session
    public Object processEvent(Context context0, Object object0, d d0) {
        l l3;
        AppWidgetSession appWidgetSession0;
        l l2;
        l l1;
        androidx.glance.appwidget.AppWidgetSession.processEvent.1 appWidgetSession$processEvent$10;
        if(d0 instanceof androidx.glance.appwidget.AppWidgetSession.processEvent.1) {
            appWidgetSession$processEvent$10 = (androidx.glance.appwidget.AppWidgetSession.processEvent.1)d0;
            int v = appWidgetSession$processEvent$10.label;
            if((v & 0x80000000) == 0) {
                appWidgetSession$processEvent$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        AppWidgetSession.this = appWidgetSession0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AppWidgetSession.this.processEvent(null, null, this);
                    }
                };
            }
            else {
                appWidgetSession$processEvent$10.label = v ^ 0x80000000;
            }
        }
        else {
            appWidgetSession$processEvent$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    AppWidgetSession.this = appWidgetSession0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AppWidgetSession.this.processEvent(null, null, this);
                }
            };
        }
        Object object1 = appWidgetSession$processEvent$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        L l0 = null;
        switch(appWidgetSession$processEvent$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                if(!(object0 instanceof k)) {
                    goto label_28;
                }
                b b0 = this.d.getStateDefinition();
                if(b0 == null) {
                    appWidgetSession0 = this;
                    object1 = null;
                    break;
                label_28:
                    if(object0 instanceof j) {
                        c c0 = androidx.compose.runtime.snapshots.k.takeMutableSnapshot$default(l.Companion, null, null, 3, null);
                        try {
                            l1 = c0.makeCurrent();
                        }
                        catch(Throwable throwable0) {
                            c0.dispose();
                            throw throwable0;
                        }
                        try {
                            Bundle bundle0 = ((j)object0).getNewOptions();
                            this.k.setValue(bundle0);
                            goto label_37;
                        }
                        catch(Throwable throwable1) {
                            try {
                                c0.restoreCurrent(l1);
                                throw throwable1;
                            label_37:
                                c0.restoreCurrent(l1);
                                c0.apply().check();
                                goto label_43;
                            }
                            catch(Throwable throwable0) {
                            }
                        }
                        c0.dispose();
                        throw throwable0;
                    label_43:
                        c0.dispose();
                        return L.INSTANCE;
                    }
                    if(object0 instanceof i) {
                        c c1 = androidx.compose.runtime.snapshots.k.takeMutableSnapshot$default(l.Companion, null, null, 3, null);
                        try {
                            l2 = c1.makeCurrent();
                        }
                        catch(Throwable throwable2) {
                            c1.dispose();
                            throw throwable2;
                        }
                        try {
                            List list0 = (List)this.l.get(((i)object0).getKey());
                            if(list0 != null) {
                                for(Object object3: list0) {
                                    ((a1.h)object3).getBlock().invoke();
                                }
                                l0 = L.INSTANCE;
                            }
                            goto label_60;
                        }
                        catch(Throwable throwable3) {
                        }
                        try {
                            c1.restoreCurrent(l2);
                            throw throwable3;
                        label_60:
                            c1.restoreCurrent(l2);
                            c1.apply().check();
                        }
                        catch(Throwable throwable2) {
                            c1.dispose();
                            throw throwable2;
                        }
                        c1.dispose();
                        if(l0 != null) {
                            return L.INSTANCE;
                        }
                        Log.w("AppWidgetSession", "Triggering Action(" + ((i)object0).getKey() + ") for session(" + this.getKey() + ") failed");
                        return L.INSTANCE;
                    }
                    if(!(object0 instanceof androidx.glance.appwidget.l)) {
                        throw new IllegalArgumentException("Sent unrecognized event type " + object0.getClass() + " to AppWidgetSession");
                    }
                    D d1 = ((androidx.glance.appwidget.l)object0).getJob();
                    if(((JobSupport)d1).isActive()) {
                        ((P0)d1).complete();
                    }
                    return L.INSTANCE;
                }
                else {
                    appWidgetSession$processEvent$10.L$0 = this;
                    appWidgetSession$processEvent$10.label = 1;
                    object1 = ((GlanceState)this.f).getValue(context0, b0, this.getKey(), appWidgetSession$processEvent$10);
                    if(object1 == object2) {
                        return object2;
                    }
                    appWidgetSession0 = this;
                }
                break;
            }
            case 1: {
                appWidgetSession0 = (AppWidgetSession)appWidgetSession$processEvent$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        c c2 = androidx.compose.runtime.snapshots.k.takeMutableSnapshot$default(l.Companion, null, null, 3, null);
        try {
            l3 = c2.makeCurrent();
        }
        catch(Throwable throwable4) {
            c2.dispose();
            throw throwable4;
        }
        try {
            appWidgetSession0.j.setValue(object1);
            goto label_85;
        }
        catch(Throwable throwable5) {
            try {
                c2.restoreCurrent(l3);
                throw throwable5;
            label_85:
                c2.restoreCurrent(l3);
                c2.apply().check();
                goto label_91;
            }
            catch(Throwable throwable4) {
            }
        }
        c2.dispose();
        throw throwable4;
    label_91:
        c2.dispose();
        return L.INSTANCE;
    }

    @Override  // androidx.glance.session.Session
    public p provideGlance(Context context0) {
        return androidx.compose.runtime.internal.b.composableLambdaInstance(0x95A6036F, true, new p(this) {
            final Context $context;

            {
                this.$context = context0;
                AppWidgetSession.this = appWidgetSession0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                    ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                    return;
                }
                a1 a10 = m.getLocalContext().provides(this.$context);
                a1 a11 = m.getLocalGlanceId().provides(AppWidgetSession.this.e);
                Z0 z00 = v.getLocalAppWidgetOptions();
                Bundle bundle0 = AppWidgetSession.access$getOptions(AppWidgetSession.this);
                if(bundle0 == null) {
                    bundle0 = Bundle.EMPTY;
                }
                CompositionLocalKt.CompositionLocalProvider(new a1[]{a10, a11, z00.provides(bundle0), m.getLocalState().provides(AppWidgetSession.access$getGlanceState(AppWidgetSession.this))}, androidx.compose.runtime.internal.b.composableLambda(o0, 0x64ABA82F, true, new p(this.$context) {
                    final Context $context;

                    {
                        AppWidgetSession.this = appWidgetSession0;
                        this.$context = context0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((o)object0), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(o o0, int v) {
                        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                            return;
                        }
                        androidx.compose.runtime.s s0 = (androidx.compose.runtime.s)o0;
                        s0.startReplaceableGroup(0x702CF9DC);
                        Object object0 = s0.rememberedValue();
                        n n0 = o.Companion;
                        L l0 = null;
                        if(object0 == n0.getEmpty()) {
                            object0 = S1.mutableStateOf$default(q.box-impl(q.Companion.getZero-MYxV2XQ()), null, 2, null);
                            s0.updateRememberedValue(object0);
                        }
                        s0.endReplaceableGroup();
                        s0.startReplaceableGroup(0x702D0A3F);
                        boolean z = s0.changed(AppWidgetSession.this);
                        boolean z1 = s0.changed(this.$context);
                        boolean z2 = s0.changed(((D0)object0));
                        AppWidgetSession appWidgetSession0 = AppWidgetSession.this;
                        Context context0 = this.$context;
                        Object object1 = s0.rememberedValue();
                        if((z | z1 | z2) != 0 || object1 == n0.getEmpty()) {
                            object1 = new p(context0, ((D0)object0), null) {
                                final Context $context;
                                final D0 $minSize$delegate;
                                private Object L$0;
                                int label;

                                {
                                    AppWidgetSession.this = appWidgetSession0;
                                    this.$context = context0;
                                    this.$minSize$delegate = d00;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    d d1 = new androidx.glance.appwidget.AppWidgetSession.provideGlance.1.1.configIsReady.2.1(AppWidgetSession.this, this.$context, this.$minSize$delegate, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                public final Object invoke(Y0 y00, d d0) {
                                    return ((androidx.glance.appwidget.AppWidgetSession.provideGlance.1.1.configIsReady.2.1)this.create(y00, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((Y0)object0), ((d)object1));
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    l l0;
                                    Y0 y01;
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            Y0 y00 = (Y0)this.L$0;
                                            if(AppWidgetSession.access$getGlanceState(AppWidgetSession.this) == null) {
                                                b b0 = AppWidgetSession.this.d.getStateDefinition();
                                                if(b0 == null) {
                                                    y01 = y00;
                                                    object0 = null;
                                                }
                                                else {
                                                    this.L$0 = y00;
                                                    this.label = 1;
                                                    Object object2 = ((GlanceState)AppWidgetSession.this.f).getValue(this.$context, b0, AppWidgetSession.this.getKey(), this);
                                                    if(object2 == object1) {
                                                        return object1;
                                                    }
                                                    y01 = y00;
                                                    object0 = object2;
                                                }
                                            }
                                            else {
                                                y01 = y00;
                                                object0 = null;
                                            }
                                            break;
                                        }
                                        case 1: {
                                            y01 = (Y0)this.L$0;
                                            r.throwOnFailure(object0);
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                    AppWidgetSession appWidgetSession0 = AppWidgetSession.this;
                                    Context context0 = this.$context;
                                    D0 d00 = this.$minSize$delegate;
                                    c c0 = androidx.compose.runtime.snapshots.k.takeMutableSnapshot$default(l.Companion, null, null, 3, null);
                                    try {
                                        l0 = c0.makeCurrent();
                                    }
                                    catch(Throwable throwable0) {
                                        c0.dispose();
                                        throw throwable0;
                                    }
                                    try {
                                        if(AppWidgetUtilsKt.isRealId(appWidgetSession0.e)) {
                                            AppWidgetManager appWidgetManager0 = AppWidgetUtilsKt.getAppWidgetManager(context0);
                                            androidx.glance.appwidget.AppWidgetSession.provideGlance.1.1.invoke$lambda$2(d00, AppWidgetUtilsKt.appWidgetMinSize(context0.getResources().getDisplayMetrics(), appWidgetManager0, appWidgetSession0.e.getAppWidgetId()));
                                            if(AppWidgetSession.access$getOptions(appWidgetSession0) == null) {
                                                AppWidgetSession.access$setOptions(appWidgetSession0, appWidgetManager0.getAppWidgetOptions(appWidgetSession0.e.getAppWidgetId()));
                                            }
                                        }
                                        if(object0 != null) {
                                            AppWidgetSession.access$setGlanceState(appWidgetSession0, object0);
                                        }
                                        ((ProduceStateScopeImpl)y01).setValue(O7.a.boxBoolean(true));
                                        goto label_41;
                                    }
                                    catch(Throwable throwable1) {
                                    }
                                    try {
                                        c0.restoreCurrent(l0);
                                        throw throwable1;
                                    label_41:
                                        c0.restoreCurrent(l0);
                                        c0.apply().check();
                                    }
                                    catch(Throwable throwable0) {
                                        c0.dispose();
                                        throw throwable0;
                                    }
                                    c0.dispose();
                                    return L.INSTANCE;
                                }
                            };
                            s0.updateRememberedValue(object1);
                        }
                        s0.endReplaceableGroup();
                        if(androidx.glance.appwidget.AppWidgetSession.provideGlance.1.1.invoke$lambda$4(N1.produceState(Boolean.FALSE, ((p)object1), s0, 6))) {
                            s0.startReplaceableGroup(0x9586D2ED);
                            s0.startReplaceableGroup(0x702DA53E);
                            AppWidgetSession appWidgetSession1 = AppWidgetSession.this;
                            Context context1 = this.$context;
                            Object object2 = s0.rememberedValue();
                            if(object2 == n0.getEmpty()) {
                                object2 = AppWidgetUtilsKt.runGlance(appWidgetSession1.d, context1, appWidgetSession1.e);
                                s0.updateRememberedValue(object2);
                            }
                            s0.endReplaceableGroup();
                            Object object3 = N1.collectAsState(((kotlinx.coroutines.flow.h)object2), null, null, s0, 0x30, 2).getValue();
                            s0.startReplaceableGroup(1882043230);
                            if(((p)object3) != null) {
                                SizeBoxKt.ForEachSize-eVKgIn8(AppWidgetSession.this.h, androidx.glance.appwidget.AppWidgetSession.provideGlance.1.1.invoke$lambda$1(((D0)object0)), ((p)object3), s0, 0);
                                l0 = L.INSTANCE;
                            }
                            s0.endReplaceableGroup();
                            if(l0 == null) {
                                IgnoreResultKt.IgnoreResult(s0, 0);
                            }
                        }
                        else {
                            s0.startReplaceableGroup(0x958A3C60);
                            IgnoreResultKt.IgnoreResult(s0, 0);
                        }
                        s0.endReplaceableGroup();
                        s0.startReplaceableGroup(0x702DDD43);
                        boolean z3 = s0.changed(AppWidgetSession.this);
                        AppWidgetSession appWidgetSession2 = AppWidgetSession.this;
                        Object object4 = s0.rememberedValue();
                        if(z3 || object4 == n0.getEmpty()) {
                            object4 = new U7.a() {
                                {
                                    AppWidgetSession.this = appWidgetSession0;
                                    super(0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    this.invoke();
                                    return L.INSTANCE;
                                }

                                public final void invoke() {
                                    AppWidgetSession.access$getGlanceState(AppWidgetSession.this);
                                }
                            };
                            s0.updateRememberedValue(object4);
                        }
                        s0.endReplaceableGroup();
                        EffectsKt.SideEffect(((U7.a)object4), s0, 0);
                    }

                    private static final long invoke$lambda$1(D0 d00) {
                        return ((q)d00.getValue()).unbox-impl();
                    }

                    private static final void invoke$lambda$2(D0 d00, long v) {
                        d00.setValue(q.box-impl(v));
                    }

                    private static final boolean invoke$lambda$4(a2 a20) {
                        return ((Boolean)a20.getValue()).booleanValue();
                    }
                }), o0, 0x30);
            }
        });
    }

    public final Object runLambda(String s, d d0) {
        Object object0 = this.a(new i(s), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateAppWidgetOptions(Bundle bundle0, d d0) {
        Object object0 = this.a(new j(bundle0), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateGlance(d d0) {
        Object object0 = this.a(k.INSTANCE, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object waitForReady(d d0) {
        androidx.glance.appwidget.AppWidgetSession.waitForReady.1 appWidgetSession$waitForReady$10;
        if(d0 instanceof androidx.glance.appwidget.AppWidgetSession.waitForReady.1) {
            appWidgetSession$waitForReady$10 = (androidx.glance.appwidget.AppWidgetSession.waitForReady.1)d0;
            int v = appWidgetSession$waitForReady$10.label;
            if((v & 0x80000000) == 0) {
                appWidgetSession$waitForReady$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        AppWidgetSession.this = appWidgetSession0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AppWidgetSession.this.waitForReady(this);
                    }
                };
            }
            else {
                appWidgetSession$waitForReady$10.label = v ^ 0x80000000;
            }
        }
        else {
            appWidgetSession$waitForReady$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    AppWidgetSession.this = appWidgetSession0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AppWidgetSession.this.waitForReady(this);
                }
            };
        }
        Object object0 = appWidgetSession$waitForReady$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(appWidgetSession$waitForReady$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.glance.appwidget.l l0 = new androidx.glance.appwidget.l(Q0.Job(this.m));
                appWidgetSession$waitForReady$10.L$0 = l0;
                appWidgetSession$waitForReady$10.label = 1;
                return this.a(l0, appWidgetSession$waitForReady$10) == object1 ? object1 : l0.getJob();
            }
            case 1: {
                androidx.glance.appwidget.l l1 = (androidx.glance.appwidget.l)appWidgetSession$waitForReady$10.L$0;
                r.throwOnFailure(object0);
                return l1.getJob();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

