package androidx.glance.appwidget;

import U7.p;
import U7.q;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.glance.session.Session;
import androidx.glance.session.SessionManagerImpl.scope.1;
import androidx.glance.session.SessionManagerImpl;
import androidx.glance.session.f;
import androidx.glance.session.h;
import androidx.glance.session.i;
import androidx.glance.state.GlanceState;
import androidx.glance.state.PreferencesGlanceStateDefinition;
import androidx.glance.state.b;
import androidx.glance.v;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;

public abstract class GlanceAppWidget {
    public static final int $stable = 8;
    public final int a;
    public final f b;
    public final A0 c;
    public final PreferencesGlanceStateDefinition d;

    public GlanceAppWidget() {
        this(0, 1, null);
    }

    public GlanceAppWidget(int v) {
        super();
        this.a = v;
        this.b = h.getGlanceSessionManager();
        this.c = A0.INSTANCE;
        this.d = PreferencesGlanceStateDefinition.INSTANCE;
    }

    public GlanceAppWidget(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = i0.glance_error_layout;
        }
        this(v);
    }

    public final Object a(f f0, Context context0, androidx.glance.appwidget.f f1, Bundle bundle0, q q0, d d0) {
        Object object0 = ((SessionManagerImpl)f0).runWithLock(new GlanceAppWidget.getOrCreateAppWidgetSession.2(context0, f1, this, bundle0, q0, null), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object access$getOrCreateAppWidgetSession(GlanceAppWidget glanceAppWidget0, f f0, Context context0, androidx.glance.appwidget.f f1, Bundle bundle0, q q0, d d0) {
        return glanceAppWidget0.a(f0, context0, f1, bundle0, q0, d0);
    }

    public final Object deleted$glance_appwidget_release(Context context0, int v, d d0) {
        Throwable throwable2;
        int v2;
        Context context2;
        GlanceAppWidget glanceAppWidget0;
        androidx.glance.appwidget.f f0;
        androidx.glance.appwidget.GlanceAppWidget.deleted.1 glanceAppWidget$deleted$10;
        if(d0 instanceof androidx.glance.appwidget.GlanceAppWidget.deleted.1) {
            glanceAppWidget$deleted$10 = (androidx.glance.appwidget.GlanceAppWidget.deleted.1)d0;
            int v1 = glanceAppWidget$deleted$10.label;
            if((v1 & 0x80000000) == 0) {
                glanceAppWidget$deleted$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        GlanceAppWidget.this = glanceAppWidget0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GlanceAppWidget.this.deleted$glance_appwidget_release(null, 0, this);
                    }
                };
            }
            else {
                glanceAppWidget$deleted$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            glanceAppWidget$deleted$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    GlanceAppWidget.this = glanceAppWidget0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GlanceAppWidget.this.deleted$glance_appwidget_release(null, 0, this);
                }
            };
        }
        Object object0 = glanceAppWidget$deleted$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(glanceAppWidget$deleted$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                f0 = new androidx.glance.appwidget.f(v);
                androidx.glance.appwidget.GlanceAppWidget.deleted.2 glanceAppWidget$deleted$20 = new p(null) {
                    final androidx.glance.appwidget.f $glanceId;
                    private Object L$0;
                    int label;

                    {
                        this.$glanceId = f0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.glance.appwidget.GlanceAppWidget.deleted.2(this.$glanceId, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(i i0, d d0) {
                        return ((androidx.glance.appwidget.GlanceAppWidget.deleted.2)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((i)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                i i0 = (i)this.L$0;
                                String s = AppWidgetUtilsKt.toSessionKey(this.$glanceId);
                                this.label = 1;
                                return ((SessionManagerImpl.scope.1)i0).closeSession(s, this) == object1 ? object1 : L.INSTANCE;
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
                };
                glanceAppWidget$deleted$10.L$0 = this;
                glanceAppWidget$deleted$10.L$1 = context0;
                glanceAppWidget$deleted$10.L$2 = f0;
                glanceAppWidget$deleted$10.I$0 = v;
                glanceAppWidget$deleted$10.label = 1;
                if(((SessionManagerImpl)this.b).runWithLock(glanceAppWidget$deleted$20, glanceAppWidget$deleted$10) == object1) {
                    return object1;
                }
                glanceAppWidget0 = this;
                goto label_35;
            }
            case 1: {
                v = glanceAppWidget$deleted$10.I$0;
                androidx.glance.appwidget.f f1 = (androidx.glance.appwidget.f)glanceAppWidget$deleted$10.L$2;
                Context context1 = (Context)glanceAppWidget$deleted$10.L$1;
                GlanceAppWidget glanceAppWidget1 = (GlanceAppWidget)glanceAppWidget$deleted$10.L$0;
                r.throwOnFailure(object0);
                f0 = f1;
                context0 = context1;
                glanceAppWidget0 = glanceAppWidget1;
                try {
                label_35:
                    glanceAppWidget$deleted$10.L$0 = glanceAppWidget0;
                    glanceAppWidget$deleted$10.L$1 = context0;
                    glanceAppWidget$deleted$10.L$2 = null;
                    glanceAppWidget$deleted$10.I$0 = v;
                    glanceAppWidget$deleted$10.label = 2;
                    if(glanceAppWidget0.onDelete(context0, f0, glanceAppWidget$deleted$10) == object1) {
                        return object1;
                    }
                    context2 = context0;
                    v2 = v;
                    goto label_88;
                }
                catch(CancellationException unused_ex) {
                    context2 = context0;
                    v2 = v;
                    goto label_58;
                }
                catch(Throwable throwable0) {
                    context2 = context0;
                    v2 = v;
                    goto label_67;
                }
                return object1;
            }
            case 2: {
                v2 = glanceAppWidget$deleted$10.I$0;
                context2 = (Context)glanceAppWidget$deleted$10.L$1;
                glanceAppWidget0 = (GlanceAppWidget)glanceAppWidget$deleted$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_88;
                }
                catch(CancellationException unused_ex) {
                label_58:
                    b b0 = glanceAppWidget0.getStateDefinition();
                    if(b0 == null) {
                        return L.INSTANCE;
                    }
                    glanceAppWidget$deleted$10.L$0 = null;
                    glanceAppWidget$deleted$10.L$1 = null;
                    glanceAppWidget$deleted$10.L$2 = null;
                    glanceAppWidget$deleted$10.label = 4;
                    return GlanceState.INSTANCE.deleteStore(context2, b0, AppWidgetUtilsKt.createUniqueRemoteUiName(v2), glanceAppWidget$deleted$10) != object1 ? L.INSTANCE : object1;
                }
                catch(Throwable throwable0) {
                }
                try {
                label_67:
                    Log.e("GlanceAppWidget", "Error in user-provided deletion callback", throwable0);
                }
                catch(Throwable throwable1) {
                    b b1 = glanceAppWidget0.getStateDefinition();
                    if(b1 == null) {
                        throw throwable1;
                    }
                    glanceAppWidget$deleted$10.L$0 = throwable1;
                    glanceAppWidget$deleted$10.L$1 = null;
                    glanceAppWidget$deleted$10.L$2 = null;
                    glanceAppWidget$deleted$10.label = 6;
                    if(GlanceState.INSTANCE.deleteStore(context2, b1, AppWidgetUtilsKt.createUniqueRemoteUiName(v2), glanceAppWidget$deleted$10) == object1) {
                        return object1;
                    }
                    throwable2 = throwable1;
                    throwable1 = throwable2;
                    throw throwable1;
                }
                b b2 = glanceAppWidget0.getStateDefinition();
                if(b2 != null) {
                    glanceAppWidget$deleted$10.L$0 = null;
                    glanceAppWidget$deleted$10.L$1 = null;
                    glanceAppWidget$deleted$10.L$2 = null;
                    glanceAppWidget$deleted$10.label = 5;
                    if(GlanceState.INSTANCE.deleteStore(context2, b2, AppWidgetUtilsKt.createUniqueRemoteUiName(v2), glanceAppWidget$deleted$10) == object1) {
                        return object1;
                    label_88:
                        b b3 = glanceAppWidget0.getStateDefinition();
                        if(b3 != null) {
                            glanceAppWidget$deleted$10.L$0 = null;
                            glanceAppWidget$deleted$10.L$1 = null;
                            glanceAppWidget$deleted$10.label = 3;
                            if(GlanceState.INSTANCE.deleteStore(context2, b3, AppWidgetUtilsKt.createUniqueRemoteUiName(v2), glanceAppWidget$deleted$10) == object1) {
                                return object1;
                            }
                        }
                    }
                }
                return L.INSTANCE;
            }
            case 3: 
            case 4: 
            case 5: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            case 6: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throwable2 = (Throwable)glanceAppWidget$deleted$10.L$0;
        r.throwOnFailure(object0);
        throwable1 = throwable2;
        throw throwable1;
    }

    public int getErrorUiLayout$glance_appwidget_release() {
        return this.a;
    }

    public B0 getSizeMode() {
        return this.c;
    }

    public b getStateDefinition() {
        return this.d;
    }

    public void onCompositionError(Context context0, v v0, int v1, Throwable throwable0) {
        if(this.getErrorUiLayout$glance_appwidget_release() == 0) {
            throw throwable0;
        }
        RemoteViews remoteViews0 = new RemoteViews(context0.getPackageName(), this.getErrorUiLayout$glance_appwidget_release());
        AppWidgetManager.getInstance(context0).updateAppWidget(v1, remoteViews0);
    }

    public Object onDelete(Context context0, v v0, d d0) {
        return L.INSTANCE;
    }

    public abstract Object provideGlance(Context arg1, v arg2, d arg3);

    public final Object resize$glance_appwidget_release(Context context0, int v, Bundle bundle0, d d0) {
        if(!(this.getSizeMode() instanceof A0) && (Build.VERSION.SDK_INT <= 0x1F || !(this.getSizeMode() instanceof z0))) {
            androidx.glance.appwidget.f f0 = new androidx.glance.appwidget.f(v);
            androidx.glance.appwidget.GlanceAppWidget.resize.2 glanceAppWidget$resize$20 = new q(null) {
                final Bundle $options;
                Object L$0;
                int label;

                {
                    this.$options = bundle0;
                    super(3, d0);
                }

                public final Object invoke(i i0, AppWidgetSession appWidgetSession0, d d0) {
                    androidx.glance.appwidget.GlanceAppWidget.resize.2 glanceAppWidget$resize$20 = new androidx.glance.appwidget.GlanceAppWidget.resize.2(this.$options, d0);
                    glanceAppWidget$resize$20.L$0 = appWidgetSession0;
                    return glanceAppWidget$resize$20.invokeSuspend(L.INSTANCE);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    return this.invoke(((i)object0), ((AppWidgetSession)object1), ((d)object2));
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return ((AppWidgetSession)this.L$0).updateAppWidgetOptions(this.$options, this) == object1 ? object1 : L.INSTANCE;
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
            };
            Object object0 = this.a(this.b, context0, f0, bundle0, glanceAppWidget$resize$20, d0);
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    public final Object triggerAction$glance_appwidget_release(Context context0, int v, String s, Bundle bundle0, d d0) {
        androidx.glance.appwidget.f f0 = new androidx.glance.appwidget.f(v);
        androidx.glance.appwidget.GlanceAppWidget.triggerAction.2 glanceAppWidget$triggerAction$20 = new q(null) {
            final String $actionKey;
            Object L$0;
            int label;

            {
                this.$actionKey = s;
                super(3, d0);
            }

            public final Object invoke(i i0, AppWidgetSession appWidgetSession0, d d0) {
                androidx.glance.appwidget.GlanceAppWidget.triggerAction.2 glanceAppWidget$triggerAction$20 = new androidx.glance.appwidget.GlanceAppWidget.triggerAction.2(this.$actionKey, d0);
                glanceAppWidget$triggerAction$20.L$0 = appWidgetSession0;
                return glanceAppWidget$triggerAction$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((AppWidgetSession)object1), ((d)object2));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ((AppWidgetSession)this.L$0).runLambda(this.$actionKey, this) == object1 ? object1 : L.INSTANCE;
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
        };
        Object object0 = this.a(this.b, context0, f0, bundle0, glanceAppWidget$triggerAction$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object triggerAction$glance_appwidget_release$default(GlanceAppWidget glanceAppWidget0, Context context0, int v, String s, Bundle bundle0, d d0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: triggerAction");
        }
        if((v1 & 8) != 0) {
            bundle0 = null;
        }
        return glanceAppWidget0.triggerAction$glance_appwidget_release(context0, v, s, bundle0, d0);
    }

    public final Object update(Context context0, v v0, d d0) {
        if(!(v0 instanceof androidx.glance.appwidget.f) || !AppWidgetUtilsKt.isRealId(((androidx.glance.appwidget.f)v0))) {
            throw new IllegalArgumentException("Invalid Glance ID");
        }
        Object object0 = GlanceAppWidget.update$glance_appwidget_release$default(this, context0, ((androidx.glance.appwidget.f)v0).getAppWidgetId(), null, d0, 4, null);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object update$glance_appwidget_release(Context context0, int v, Bundle bundle0, d d0) {
        H0.INSTANCE.beginGlanceAppWidgetUpdate();
        androidx.glance.appwidget.GlanceAppWidget.update.4 glanceAppWidget$update$40 = new p(new androidx.glance.appwidget.f(v), this, bundle0, null) {
            final Context $context;
            final androidx.glance.appwidget.f $glanceId;
            final Bundle $options;
            private Object L$0;
            int label;

            {
                this.$context = context0;
                this.$glanceId = f0;
                GlanceAppWidget.this = glanceAppWidget0;
                this.$options = bundle0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.GlanceAppWidget.update.4(this.$context, this.$glanceId, GlanceAppWidget.this, this.$options, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(i i0, d d0) {
                return ((androidx.glance.appwidget.GlanceAppWidget.update.4)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object2;
                i i1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        String s = AppWidgetUtilsKt.toSessionKey(this.$glanceId);
                        this.L$0 = i0;
                        this.label = 1;
                        i1 = (SessionManagerImpl.scope.1)i0;
                        object2 = ((SessionManagerImpl.scope.1)i1).isSessionRunning(this.$context, s, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        i1 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        object2 = object0;
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(!((Boolean)object2).booleanValue()) {
                    AppWidgetSession appWidgetSession0 = new AppWidgetSession(GlanceAppWidget.this, this.$glanceId, this.$options, null, null, null, false, null, 0xF8, null);
                    this.L$0 = null;
                    this.label = 2;
                    return ((SessionManagerImpl.scope.1)i1).startSession(this.$context, appWidgetSession0, this) == object1 ? object1 : L.INSTANCE;
                }
                Session session0 = ((SessionManagerImpl.scope.1)i1).getSession(AppWidgetUtilsKt.toSessionKey(this.$glanceId));
                A.checkNotNull(session0, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
                this.L$0 = null;
                this.label = 3;
                return ((AppWidgetSession)session0).updateGlance(this) == object1 ? object1 : L.INSTANCE;
            }
        };
        Object object0 = ((SessionManagerImpl)this.b).runWithLock(glanceAppWidget$update$40, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object update$glance_appwidget_release$default(GlanceAppWidget glanceAppWidget0, Context context0, int v, Bundle bundle0, d d0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if((v1 & 4) != 0) {
            bundle0 = null;
        }
        return glanceAppWidget0.update$glance_appwidget_release(context0, v, bundle0, d0);
    }
}

