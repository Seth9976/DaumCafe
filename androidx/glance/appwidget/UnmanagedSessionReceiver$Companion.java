package androidx.glance.appwidget;

import O7.f;
import U7.l;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.s;
import kotlin.r;

public final class UnmanagedSessionReceiver.Companion {
    public UnmanagedSessionReceiver.Companion(s s0) {
        super();
    }

    public final AppWidgetSession getSession(int v) {
        AppWidgetSession appWidgetSession0;
        UnmanagedSessionReceiver.Companion unmanagedSessionReceiver$Companion0 = UnmanagedSessionReceiver.Companion;
        __monitor_enter(unmanagedSessionReceiver$Companion0);
        try {
            K0 k00 = (K0)UnmanagedSessionReceiver.access$getActiveSessions$cp().get(v);
            appWidgetSession0 = k00 == null ? null : k00.getSession();
        }
        catch(Throwable throwable0) {
            __monitor_exit(unmanagedSessionReceiver$Companion0);
            throw throwable0;
        }
        __monitor_exit(unmanagedSessionReceiver$Companion0);
        return appWidgetSession0;
    }

    public final Object registerSession(int v, AppWidgetSession appWidgetSession0, d d0) {
        androidx.glance.appwidget.UnmanagedSessionReceiver.Companion.registerSession.1 unmanagedSessionReceiver$Companion$registerSession$10;
        if(d0 instanceof androidx.glance.appwidget.UnmanagedSessionReceiver.Companion.registerSession.1) {
            unmanagedSessionReceiver$Companion$registerSession$10 = (androidx.glance.appwidget.UnmanagedSessionReceiver.Companion.registerSession.1)d0;
            int v1 = unmanagedSessionReceiver$Companion$registerSession$10.label;
            if((v1 & 0x80000000) == 0) {
                unmanagedSessionReceiver$Companion$registerSession$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        UnmanagedSessionReceiver.Companion.this = unmanagedSessionReceiver$Companion0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return UnmanagedSessionReceiver.Companion.this.registerSession(0, null, this);
                    }
                };
            }
            else {
                unmanagedSessionReceiver$Companion$registerSession$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            unmanagedSessionReceiver$Companion$registerSession$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                int label;
                Object result;

                {
                    UnmanagedSessionReceiver.Companion.this = unmanagedSessionReceiver$Companion0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return UnmanagedSessionReceiver.Companion.this.registerSession(0, null, this);
                }
            };
        }
        Object object0 = unmanagedSessionReceiver$Companion$registerSession$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(unmanagedSessionReceiver$Companion$registerSession$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                unmanagedSessionReceiver$Companion$registerSession$10.L$0 = appWidgetSession0;
                unmanagedSessionReceiver$Companion$registerSession$10.I$0 = v;
                unmanagedSessionReceiver$Companion$registerSession$10.label = 1;
                kotlinx.coroutines.s s0 = new kotlinx.coroutines.s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(unmanagedSessionReceiver$Companion$registerSession$10), 1);
                s0.initCancellability();
                UnmanagedSessionReceiver.Companion unmanagedSessionReceiver$Companion0 = UnmanagedSessionReceiver.Companion;
                __monitor_enter(unmanagedSessionReceiver$Companion0);
                try {
                    K0 k00 = (K0)UnmanagedSessionReceiver.access$getActiveSessions$cp().get(O7.a.boxInt(v));
                    if(k00 != null) {
                        kotlinx.coroutines.r r0 = k00.getCoroutine();
                        if(r0 != null) {
                            r0.resumeWith(Result.constructor-impl(r.createFailure(new IllegalStateException("Another session for " + v + " has started"))));
                        }
                    }
                    UnmanagedSessionReceiver.access$getActiveSessions$cp().put(O7.a.boxInt(v), new K0(appWidgetSession0, s0));
                }
                catch(Throwable throwable0) {
                    __monitor_exit(unmanagedSessionReceiver$Companion0);
                    throw throwable0;
                }
                __monitor_exit(unmanagedSessionReceiver$Companion0);
                s0.invokeOnCancellation(new l() {
                    final int $appWidgetId;

                    {
                        this.$appWidgetId = v;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Throwable)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Throwable throwable0) {
                        UnmanagedSessionReceiver.Companion unmanagedSessionReceiver$Companion0 = UnmanagedSessionReceiver.Companion;
                        __monitor_enter(unmanagedSessionReceiver$Companion0);
                        try {
                            UnmanagedSessionReceiver.access$getActiveSessions$cp().remove(this.$appWidgetId);
                        }
                        catch(Throwable throwable1) {
                            __monitor_exit(unmanagedSessionReceiver$Companion0);
                            throw throwable1;
                        }
                        __monitor_exit(unmanagedSessionReceiver$Companion0);
                    }
                });
                Object object2 = s0.getResult();
                if(object2 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(unmanagedSessionReceiver$Companion$registerSession$10);
                }
                if(object2 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                AppWidgetSession appWidgetSession1 = (AppWidgetSession)unmanagedSessionReceiver$Companion$registerSession$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new KotlinNothingValueException();
    }
}

