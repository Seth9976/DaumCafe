package androidx.glance.appwidget;

import U7.p;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import androidx.glance.session.SessionWorkerKt;
import androidx.glance.v;
import g0.q;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;

public abstract class AppWidgetComposerKt {
    public static final Object compose-DR8WL-M(GlanceAppWidget glanceAppWidget0, Context context0, v v0, Bundle bundle0, q q0, Object object0, d d0) {
        if(bundle0 == null) {
            bundle0 = new Bundle();
        }
        if(q0 != null) {
            q0.unbox-impl();
            return j.first(AppWidgetComposerKt.runComposition(glanceAppWidget0, context0, v0, bundle0, f0.listOf(q0), object0), d0);
        }
        return j.first(AppWidgetComposerKt.runComposition(glanceAppWidget0, context0, v0, bundle0, null, object0), d0);
    }

    public static Object compose-DR8WL-M$default(GlanceAppWidget glanceAppWidget0, Context context0, v v0, Bundle bundle0, q q0, Object object0, d d0, int v1, Object object1) {
        if((v1 & 2) != 0) {
            v0 = AppWidgetUtilsKt.createFakeAppWidgetId();
        }
        Bundle bundle1 = (v1 & 4) == 0 ? bundle0 : null;
        q q1 = (v1 & 8) == 0 ? q0 : null;
        return (v1 & 16) == 0 ? AppWidgetComposerKt.compose-DR8WL-M(glanceAppWidget0, context0, v0, bundle1, q1, object0, d0) : AppWidgetComposerKt.compose-DR8WL-M(glanceAppWidget0, context0, v0, bundle1, q1, null, d0);
    }

    @SuppressLint({"PrimitiveInCollection"})
    public static final h runComposition(GlanceAppWidget glanceAppWidget0, Context context0, v v0, Bundle bundle0, List list0, Object object0) {
        return j.flow(new p(v0, list0, bundle0, context0, glanceAppWidget0, object0, null) {
            final Context $context;
            final v $id;
            final Bundle $options;
            final List $sizes;
            final Object $state;
            final GlanceAppWidget $this_runComposition;
            private Object L$0;
            int label;

            {
                this.$id = v0;
                this.$sizes = list0;
                this.$options = bundle0;
                this.$context = context0;
                this.$this_runComposition = glanceAppWidget0;
                this.$state = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.AppWidgetComposerKt.runComposition.1(this.$id, this.$sizes, this.$options, this.$context, this.$this_runComposition, this.$state, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((androidx.glance.appwidget.AppWidgetComposerKt.runComposition.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                B0 b00;
                Bundle bundle0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        A.checkNotNull(this.$id, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetId");
                        f f0 = (f)this.$id;
                        List list0 = this.$sizes;
                        if(list0 == null) {
                            bundle0 = this.$options;
                        }
                        else {
                            bundle0 = AppWidgetUtilsKt.optionsBundleOf(list0);
                            bundle0.putAll(this.$options);
                        }
                        ComponentName componentName0 = new ComponentName(this.$context, UnmanagedSessionReceiver.class);
                        if(this.$sizes != null) {
                            b00 = y0.INSTANCE;
                        }
                        else if(this.$this_runComposition.getSizeMode() instanceof z0 || AppWidgetUtilsKt.isRealId(((f)this.$id))) {
                            b00 = this.$this_runComposition.getSizeMode();
                        }
                        else {
                            b00 = y0.INSTANCE;
                        }
                        androidx.glance.appwidget.AppWidgetComposerKt.runComposition.1.1 appWidgetComposerKt$runComposition$1$10 = new p(this.$id, this.$context, i0, null) {
                            final i $$this$flow;
                            final Context $context;
                            final v $id;
                            final AppWidgetSession $session;
                            private Object L$0;
                            int label;

                            {
                                this.$session = appWidgetSession0;
                                this.$id = v0;
                                this.$context = context0;
                                this.$$this$flow = i0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.glance.appwidget.AppWidgetComposerKt.runComposition.1.1(this.$session, this.$id, this.$context, this.$$this$flow, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.glance.appwidget.AppWidgetComposerKt.runComposition.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        V v0 = (V)this.L$0;
                                        l.launch$default(v0, null, null, new p(this.$session, null) {
                                            final v $id;
                                            final AppWidgetSession $session;
                                            int label;

                                            {
                                                this.$id = v0;
                                                this.$session = appWidgetSession0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                return new androidx.glance.appwidget.AppWidgetComposerKt.runComposition.1.1.1(this.$id, this.$session, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((d)object1));
                                            }

                                            public final Object invoke(V v0, d d0) {
                                                return ((androidx.glance.appwidget.AppWidgetComposerKt.runComposition.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        int v = ((f)this.$id).getAppWidgetId();
                                                        this.label = 1;
                                                        if(UnmanagedSessionReceiver.Companion.registerSession(v, this.$session, this) == object1) {
                                                            return object1;
                                                        }
                                                        break;
                                                    }
                                                    case 1: {
                                                        r.throwOnFailure(object0);
                                                        break;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                                throw new KotlinNothingValueException();
                                            }
                                        }, 3, null);
                                        l.launch$default(v0, null, null, new p(this.$context, v0, null) {
                                            final V $$this$coroutineScope;
                                            final Context $context;
                                            final AppWidgetSession $session;
                                            int label;

                                            {
                                                this.$session = appWidgetSession0;
                                                this.$context = context0;
                                                this.$$this$coroutineScope = v0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                return new androidx.glance.appwidget.AppWidgetComposerKt.runComposition.1.1.2(this.$session, this.$context, this.$$this$coroutineScope, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((d)object1));
                                            }

                                            public final Object invoke(V v0, d d0) {
                                                return ((androidx.glance.appwidget.AppWidgetComposerKt.runComposition.1.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        this.label = 1;
                                                        if(SessionWorkerKt.runSession(this.$session, this.$context, this) == object1) {
                                                            return object1;
                                                        }
                                                        break;
                                                    }
                                                    case 1: {
                                                        r.throwOnFailure(object0);
                                                        break;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                                W.cancel$default(this.$$this$coroutineScope, null, 1, null);
                                                return L.INSTANCE;
                                            }
                                        }, 3, null);
                                        h h0 = j.filterNotNull(this.$session.getLastRemoteViews$glance_appwidget_release());
                                        e e0 = new e(this.$$this$flow);
                                        this.label = 1;
                                        return h0.collect(e0, this) == object1 ? object1 : L.INSTANCE;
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
                        this.label = 1;
                        return W.coroutineScope(appWidgetComposerKt$runComposition$1$10, this) == object1 ? object1 : L.INSTANCE;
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
    }

    public static h runComposition$default(GlanceAppWidget glanceAppWidget0, Context context0, v v0, Bundle bundle0, List list0, Object object0, int v1, Object object1) {
        if((v1 & 2) != 0) {
            v0 = AppWidgetUtilsKt.createFakeAppWidgetId();
        }
        if((v1 & 4) != 0) {
            bundle0 = new Bundle();
        }
        List list1 = (v1 & 8) == 0 ? list0 : null;
        return (v1 & 16) == 0 ? AppWidgetComposerKt.runComposition(glanceAppWidget0, context0, v0, bundle0, list1, object0) : AppWidgetComposerKt.runComposition(glanceAppWidget0, context0, v0, bundle0, list1, null);
    }
}

