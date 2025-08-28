package androidx.glance.appwidget;

import U7.p;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.L;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l;

public abstract class GlanceAppWidgetReceiver extends AppWidgetProvider {
    public static final int $stable = 0;
    public static final String ACTION_DEBUG_UPDATE = "androidx.glance.appwidget.action.DEBUG_UPDATE";
    public static final U Companion;
    public final L a;

    static {
        GlanceAppWidgetReceiver.Companion = new U(null);
        GlanceAppWidgetReceiver.$stable = 8;
    }

    public GlanceAppWidgetReceiver() {
        super();
        this.a = j0.getDefault();
    }

    public static final void access$updateManager(GlanceAppWidgetReceiver glanceAppWidgetReceiver0, V v0, Context context0) {
        glanceAppWidgetReceiver0.getClass();
        l.launch$default(v0, null, null, new GlanceAppWidgetReceiver.updateManager.1(context0, glanceAppWidgetReceiver0, null), 3, null);
    }

    public m getCoroutineContext() {
        return this.a;
    }

    public static void getCoroutineContext$annotations() {
    }

    public abstract GlanceAppWidget getGlanceAppWidget();

    @Override  // android.appwidget.AppWidgetProvider
    public void onAppWidgetOptionsChanged(Context context0, AppWidgetManager appWidgetManager0, int v, Bundle bundle0) {
        CoroutineBroadcastReceiverKt.goAsync(this, this.getCoroutineContext(), new p(context0, v, bundle0, null) {
            final int $appWidgetId;
            final Context $context;
            final Bundle $newOptions;
            private Object L$0;
            int label;

            {
                GlanceAppWidgetReceiver.this = glanceAppWidgetReceiver0;
                this.$context = context0;
                this.$appWidgetId = v;
                this.$newOptions = bundle0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.GlanceAppWidgetReceiver.onAppWidgetOptionsChanged.1(GlanceAppWidgetReceiver.this, this.$context, this.$appWidgetId, this.$newOptions, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.appwidget.GlanceAppWidgetReceiver.onAppWidgetOptionsChanged.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        GlanceAppWidgetReceiver.access$updateManager(GlanceAppWidgetReceiver.this, ((V)this.L$0), this.$context);
                        GlanceAppWidget glanceAppWidget0 = GlanceAppWidgetReceiver.this.getGlanceAppWidget();
                        this.label = 1;
                        return glanceAppWidget0.resize$glance_appwidget_release(this.$context, this.$appWidgetId, this.$newOptions, this) == object1 ? object1 : kotlin.L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    @Override  // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context0, int[] arr_v) {
        CoroutineBroadcastReceiverKt.goAsync(this, this.getCoroutineContext(), new p(context0, arr_v, null) {
            final int[] $appWidgetIds;
            final Context $context;
            int I$0;
            int I$1;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                GlanceAppWidgetReceiver.this = glanceAppWidgetReceiver0;
                this.$context = context0;
                this.$appWidgetIds = arr_v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.GlanceAppWidgetReceiver.onDeleted.1(GlanceAppWidgetReceiver.this, this.$context, this.$appWidgetIds, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.appwidget.GlanceAppWidgetReceiver.onDeleted.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                int v1;
                Context context0;
                int v;
                GlanceAppWidgetReceiver glanceAppWidgetReceiver0;
                int[] arr_v;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        GlanceAppWidgetReceiver.access$updateManager(GlanceAppWidgetReceiver.this, ((V)this.L$0), this.$context);
                        arr_v = this.$appWidgetIds;
                        glanceAppWidgetReceiver0 = GlanceAppWidgetReceiver.this;
                        v = this.$appWidgetIds.length;
                        context0 = this.$context;
                        v1 = 0;
                        goto label_18;
                    }
                    case 1: {
                        v = this.I$1;
                        v1 = this.I$0;
                        context0 = (Context)this.L$2;
                        glanceAppWidgetReceiver0 = (GlanceAppWidgetReceiver)this.L$1;
                        arr_v = (int[])this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    ++v1;
                label_18:
                    if(v1 >= v) {
                        break;
                    }
                    int v2 = arr_v[v1];
                    GlanceAppWidget glanceAppWidget0 = glanceAppWidgetReceiver0.getGlanceAppWidget();
                    this.L$0 = arr_v;
                    this.L$1 = glanceAppWidgetReceiver0;
                    this.L$2 = context0;
                    this.I$0 = v1;
                    this.I$1 = v;
                    this.label = 1;
                    if(glanceAppWidget0.deleted$glance_appwidget_release(context0, v2, this) != object1) {
                        continue;
                    }
                    return object1;
                }
                return kotlin.L.INSTANCE;
            }
        });
    }

    @Override  // android.appwidget.AppWidgetProvider
    public void onReceive(Context context0, Intent intent0) {
        int[] arr_v;
        try {
            String s = intent0.getAction();
            if(s != null) {
                switch(s) {
                    case "ACTION_TRIGGER_LAMBDA": {
                        String s3 = intent0.getStringExtra("EXTRA_ACTION_KEY");
                        if(s3 == null) {
                            throw new IllegalStateException("Intent is missing ActionKey extra");
                        }
                        int v = intent0.getIntExtra("EXTRA_APPWIDGET_ID", -1);
                        if(v == -1) {
                            throw new IllegalStateException("Intent is missing AppWidgetId extra");
                        }
                        CoroutineBroadcastReceiverKt.goAsync(this, this.getCoroutineContext(), new p(context0, v, s3, null) {
                            final String $actionKey;
                            final Context $context;
                            final int $id;
                            private Object L$0;
                            int label;

                            {
                                GlanceAppWidgetReceiver.this = glanceAppWidgetReceiver0;
                                this.$context = context0;
                                this.$id = v;
                                this.$actionKey = s;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.glance.appwidget.GlanceAppWidgetReceiver.onReceive.1.1(GlanceAppWidgetReceiver.this, this.$context, this.$id, this.$actionKey, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.glance.appwidget.GlanceAppWidgetReceiver.onReceive.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        GlanceAppWidgetReceiver.access$updateManager(GlanceAppWidgetReceiver.this, ((V)this.L$0), this.$context);
                                        GlanceAppWidget glanceAppWidget0 = GlanceAppWidgetReceiver.this.getGlanceAppWidget();
                                        this.label = 1;
                                        return GlanceAppWidget.triggerAction$glance_appwidget_release$default(glanceAppWidget0, this.$context, this.$id, this.$actionKey, null, this, 8, null) == object1 ? object1 : kotlin.L.INSTANCE;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return kotlin.L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        });
                        return;
                    }
                    case "android.intent.action.LOCALE_CHANGED": 
                    case "androidx.glance.appwidget.action.DEBUG_UPDATE": {
                        AppWidgetManager appWidgetManager0 = AppWidgetManager.getInstance(context0);
                        String s1 = context0.getPackageName();
                        String s2 = this.getClass().getCanonicalName();
                        if(s2 == null) {
                            throw new IllegalStateException("no canonical name");
                        }
                        ComponentName componentName0 = new ComponentName(s1, s2);
                        if(intent0.hasExtra("appWidgetIds")) {
                            arr_v = intent0.getIntArrayExtra("appWidgetIds");
                            A.checkNotNull(arr_v);
                        }
                        else {
                            arr_v = appWidgetManager0.getAppWidgetIds(componentName0);
                        }
                        this.onUpdate(context0, appWidgetManager0, arr_v);
                        return;
                    }
                }
            }
            super.onReceive(context0, intent0);
            return;
        }
        catch(CancellationException unused_ex) {
            return;
        }
        catch(Throwable throwable0) {
        }
        AppWidgetUtilsKt.logException(throwable0);
    }

    @Override  // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context0, AppWidgetManager appWidgetManager0, int[] arr_v) {
        CoroutineBroadcastReceiverKt.goAsync(this, this.getCoroutineContext(), new p(context0, arr_v, null) {
            final int[] $appWidgetIds;
            final Context $context;
            private Object L$0;
            int label;

            {
                GlanceAppWidgetReceiver.this = glanceAppWidgetReceiver0;
                this.$context = context0;
                this.$appWidgetIds = arr_v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.GlanceAppWidgetReceiver.onUpdate.1(GlanceAppWidgetReceiver.this, this.$context, this.$appWidgetIds, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.appwidget.GlanceAppWidgetReceiver.onUpdate.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        GlanceAppWidgetReceiver.access$updateManager(GlanceAppWidgetReceiver.this, v0, this.$context);
                        int[] arr_v = this.$appWidgetIds;
                        GlanceAppWidgetReceiver glanceAppWidgetReceiver0 = GlanceAppWidgetReceiver.this;
                        Context context0 = this.$context;
                        ArrayList arrayList0 = new ArrayList(arr_v.length);
                        for(int v1 = 0; v1 < arr_v.length; ++v1) {
                            arrayList0.add(j.async$default(v0, null, null, new p(context0, arr_v[v1], null) {
                                final Context $context;
                                final int $it;
                                int label;

                                {
                                    GlanceAppWidgetReceiver.this = glanceAppWidgetReceiver0;
                                    this.$context = context0;
                                    this.$it = v;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new androidx.glance.appwidget.GlanceAppWidgetReceiver.onUpdate.1.1.1(GlanceAppWidgetReceiver.this, this.$context, this.$it, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((androidx.glance.appwidget.GlanceAppWidgetReceiver.onUpdate.1.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            GlanceAppWidget glanceAppWidget0 = GlanceAppWidgetReceiver.this.getGlanceAppWidget();
                                            this.label = 1;
                                            return GlanceAppWidget.update$glance_appwidget_release$default(glanceAppWidget0, this.$context, this.$it, null, this, 4, null) == object1 ? object1 : kotlin.L.INSTANCE;
                                        }
                                        case 1: {
                                            r.throwOnFailure(object0);
                                            return kotlin.L.INSTANCE;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                }
                            }, 3, null));
                        }
                        this.label = 1;
                        return AwaitKt.awaitAll(arrayList0, this) == object1 ? object1 : kotlin.L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }
}

