package net.daum.android.cafe.appwidget.popular;

import O7.d;
import U7.p;
import android.content.Context;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.glance.appwidget.GlanceAppWidgetManager;
import androidx.glance.appwidget.state.GlanceAppWidgetStateKt;
import androidx.glance.v;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "net.daum.android.cafe.appwidget.popular.PopularReceiver$onUpdate$job$1", f = "PopularReceiver.kt", i = {0, 0, 0, 0, 0, 0}, l = {24}, m = "invokeSuspend", n = {"$this$forEach$iv", "glanceId", "$i$f$forEach", "element$iv", "appWidgetId", "$i$a$-forEach-PopularReceiver$onUpdate$job$1$1"}, s = {"L$0", "L$2", "I$0", "I$3", "I$4", "I$5"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PopularReceiver.onUpdate.job.1 extends SuspendLambda implements p {
    final int[] $appWidgetIds;
    final Context $context;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    public PopularReceiver.onUpdate.job.1(int[] arr_v, Context context0, kotlin.coroutines.d d0) {
        this.$appWidgetIds = arr_v;
        this.$context = context0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new PopularReceiver.onUpdate.job.1(this.$appWidgetIds, this.$context, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((PopularReceiver.onUpdate.job.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        int v2;
        int v1;
        int v;
        Context context0;
        int[] arr_v;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                arr_v = this.$appWidgetIds;
                context0 = this.$context;
                v = 0;
                v1 = this.$appWidgetIds.length;
                v2 = 0;
                goto label_18;
            }
            case 1: {
                v1 = this.I$2;
                v2 = this.I$1;
                v = this.I$0;
                v v3 = (v)this.L$2;
                context0 = (Context)this.L$1;
                arr_v = (int[])this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            ++v2;
        label_18:
            if(v2 >= v1) {
                break;
            }
            int v4 = arr_v[v2];
            v v5 = new GlanceAppWidgetManager(context0).getGlanceIdBy(v4);
            net.daum.android.cafe.appwidget.popular.PopularReceiver.onUpdate.job.1.1.1 popularReceiver$onUpdate$job$1$1$10 = new p(v5, null) {
                final Context $context;
                final v $glanceId;
                int label;

                {
                    this.$context = context0;
                    this.$glanceId = v0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    return new net.daum.android.cafe.appwidget.popular.PopularReceiver.onUpdate.job.1.1.1(this.$context, this.$glanceId, d0);
                }

                public final Object invoke(MutablePreferences mutablePreferences0, kotlin.coroutines.d d0) {
                    return ((net.daum.android.cafe.appwidget.popular.PopularReceiver.onUpdate.job.1.1.1)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((MutablePreferences)object0), ((kotlin.coroutines.d)object1));
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            PopularWidget popularWidget0 = new PopularWidget();
                            this.label = 1;
                            return popularWidget0.update(this.$context, this.$glanceId, this) == object1 ? object1 : L.INSTANCE;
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
            this.L$0 = arr_v;
            this.L$1 = context0;
            this.L$2 = null;
            this.I$0 = v;
            this.I$1 = v2;
            this.I$2 = v1;
            this.I$3 = v4;
            this.I$4 = v4;
            this.I$5 = 0;
            this.label = 1;
            if(GlanceAppWidgetStateKt.updateAppWidgetState(context0, v5, popularReceiver$onUpdate$job$1$1$10, this) != object1) {
                continue;
            }
            return object1;
        }
        return L.INSTANCE;
    }
}

