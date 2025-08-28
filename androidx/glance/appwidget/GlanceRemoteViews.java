package androidx.glance.appwidget;

import U7.p;
import android.content.Context;
import android.os.Bundle;
import androidx.compose.runtime.BroadcastFrameClock;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.m;
import g0.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class GlanceRemoteViews {
    public static final int $stable = 8;
    public final b a;
    public LayoutConfiguration b;

    public GlanceRemoteViews() {
        super();
        this.a = MutexKt.Mutex$default(false, 1, null);
    }

    public static final Object access$initializeLayoutConfiguration(GlanceRemoteViews glanceRemoteViews0, Context context0, d d0) {
        LayoutConfiguration layoutConfiguration1;
        b b0;
        GlanceRemoteViews.initializeLayoutConfiguration.1 glanceRemoteViews$initializeLayoutConfiguration$10;
        glanceRemoteViews0.getClass();
        if(d0 instanceof GlanceRemoteViews.initializeLayoutConfiguration.1) {
            glanceRemoteViews$initializeLayoutConfiguration$10 = (GlanceRemoteViews.initializeLayoutConfiguration.1)d0;
            int v = glanceRemoteViews$initializeLayoutConfiguration$10.label;
            if((v & 0x80000000) == 0) {
                glanceRemoteViews$initializeLayoutConfiguration$10 = new GlanceRemoteViews.initializeLayoutConfiguration.1(glanceRemoteViews0, d0);
            }
            else {
                glanceRemoteViews$initializeLayoutConfiguration$10.label = v ^ 0x80000000;
            }
        }
        else {
            glanceRemoteViews$initializeLayoutConfiguration$10 = new GlanceRemoteViews.initializeLayoutConfiguration.1(glanceRemoteViews0, d0);
        }
        Object object0 = glanceRemoteViews$initializeLayoutConfiguration$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(glanceRemoteViews$initializeLayoutConfiguration$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                LayoutConfiguration layoutConfiguration0 = glanceRemoteViews0.b;
                if(layoutConfiguration0 != null) {
                    return layoutConfiguration0;
                }
                glanceRemoteViews$initializeLayoutConfiguration$10.L$0 = glanceRemoteViews0;
                glanceRemoteViews$initializeLayoutConfiguration$10.L$1 = context0;
                b0 = glanceRemoteViews0.a;
                glanceRemoteViews$initializeLayoutConfiguration$10.L$2 = b0;
                glanceRemoteViews$initializeLayoutConfiguration$10.label = 1;
                if(b0.lock(null, glanceRemoteViews$initializeLayoutConfiguration$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                b b1 = (b)glanceRemoteViews$initializeLayoutConfiguration$10.L$2;
                context0 = (Context)glanceRemoteViews$initializeLayoutConfiguration$10.L$1;
                GlanceRemoteViews glanceRemoteViews1 = (GlanceRemoteViews)glanceRemoteViews$initializeLayoutConfiguration$10.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                glanceRemoteViews0 = glanceRemoteViews1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            layoutConfiguration1 = glanceRemoteViews0.b == null ? LayoutConfiguration.Companion.create$glance_appwidget_release(context0, 0) : glanceRemoteViews0.b;
            glanceRemoteViews0.b = layoutConfiguration1;
            A.checkNotNull(layoutConfiguration1);
        }
        catch(Throwable throwable0) {
            b0.unlock(null);
            throw throwable0;
        }
        b0.unlock(null);
        return layoutConfiguration1;
    }

    public final Object compose-YuIfr8w(Context context0, long v, Object object0, Bundle bundle0, p p0, d d0) {
        return j.withContext(new BroadcastFrameClock(null, 1, null), new p(context0, v, object0, bundle0, p0, null) {
            final Bundle $appWidgetOptions;
            final p $content;
            final Context $context;
            final long $size;
            final Object $state;
            private Object L$0;
            Object L$1;
            int label;

            {
                GlanceRemoteViews.this = glanceRemoteViews0;
                this.$context = context0;
                this.$size = v;
                this.$state = object0;
                this.$appWidgetOptions = bundle0;
                this.$content = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.GlanceRemoteViews.compose.2(GlanceRemoteViews.this, this.$context, this.$size, this.$state, this.$appWidgetOptions, this.$content, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.appwidget.GlanceRemoteViews.compose.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                s0 s01;
                LayoutConfiguration layoutConfiguration0;
                Object object2;
                V v0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v0 = (V)this.L$0;
                        this.L$0 = v0;
                        this.label = 1;
                        object2 = GlanceRemoteViews.access$initializeLayoutConfiguration(GlanceRemoteViews.this, this.$context, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        goto label_13;
                    }
                    case 1: {
                        v0 = (V)this.L$0;
                        r.throwOnFailure(object0);
                        object2 = object0;
                    label_13:
                        s0 s00 = new s0(50);
                        androidx.glance.b b0 = new androidx.glance.b(s00);
                        Recomposer recomposer0 = new Recomposer(v0.getCoroutineContext());
                        androidx.compose.runtime.A.Composition(b0, recomposer0).setContent(androidx.compose.runtime.internal.b.composableLambdaInstance(0x28564115, true, new p(this.$state, this.$appWidgetOptions, this.$size, this.$content) {
                            final Bundle $appWidgetOptions;
                            final p $content;
                            final Context $context;
                            final long $size;
                            final Object $state;

                            {
                                this.$context = context0;
                                this.$state = object0;
                                this.$appWidgetOptions = bundle0;
                                this.$size = v;
                                this.$content = p0;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                this.invoke(((o)object0), ((Number)object1).intValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(o o0, int v) {
                                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                    ((s)o0).skipToGroupEnd();
                                    return;
                                }
                                CompositionLocalKt.CompositionLocalProvider(new a1[]{m.getLocalContext().provides(this.$context), m.getLocalGlanceId().provides(W.access$getREMOTE_VIEWS_ID$p()), m.getLocalState().provides(this.$state), v.getLocalAppWidgetOptions().provides(this.$appWidgetOptions), m.getLocalSize().provides(q.box-impl(this.$size))}, this.$content, o0, 0);
                            }
                        }));
                        l.launch$default(v0, null, null, new p(null) {
                            final Recomposer $recomposer;
                            int label;

                            {
                                this.$recomposer = recomposer0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.glance.appwidget.GlanceRemoteViews.compose.2.2(this.$recomposer, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.glance.appwidget.GlanceRemoteViews.compose.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return this.$recomposer.runRecomposeAndApplyChanges(this) == object1 ? object1 : L.INSTANCE;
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
                        }, 3, null);
                        recomposer0.close();
                        this.L$0 = (LayoutConfiguration)object2;
                        this.L$1 = s00;
                        this.label = 2;
                        if(recomposer0.join(this) == object1) {
                            return object1;
                        }
                        layoutConfiguration0 = (LayoutConfiguration)object2;
                        s01 = s00;
                        break;
                    }
                    case 2: {
                        s0 s02 = (s0)this.L$1;
                        LayoutConfiguration layoutConfiguration1 = (LayoutConfiguration)this.L$0;
                        r.throwOnFailure(object0);
                        s01 = s02;
                        layoutConfiguration0 = layoutConfiguration1;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                NormalizeCompositionTreeKt.normalizeCompositionTree(s01);
                int v1 = layoutConfiguration0.addLayout(s01);
                return new q0(v0.translateComposition-KpG6l20$default(this.$context, 0, s01, layoutConfiguration0, v1, this.$size, null, 0x40, null));
            }
        }, d0);
    }

    public static Object compose-YuIfr8w$default(GlanceRemoteViews glanceRemoteViews0, Context context0, long v, Object object0, Bundle bundle0, p p0, d d0, int v1, Object object1) {
        Object object2 = (v1 & 4) == 0 ? object0 : null;
        return (v1 & 8) == 0 ? glanceRemoteViews0.compose-YuIfr8w(context0, v, object2, bundle0, p0, d0) : glanceRemoteViews0.compose-YuIfr8w(context0, v, object2, new Bundle(), p0, d0);
    }
}

