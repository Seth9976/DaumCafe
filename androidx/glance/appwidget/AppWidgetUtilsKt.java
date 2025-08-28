package androidx.glance.appwidget;

import M7.e;
import U7.a;
import U7.l;
import U7.p;
import android.annotation.SuppressLint;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SizeF;
import androidx.glance.v;
import g0.j;
import g0.k;
import g0.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlin.random.g;
import kotlin.random.h;
import kotlin.t;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.y;

public abstract class AppWidgetUtilsKt {
    public static final int MaxComposeTreeDepth = 50;

    public static final long appWidgetMinSize(DisplayMetrics displayMetrics0, AppWidgetManager appWidgetManager0, int v) {
        AppWidgetProviderInfo appWidgetProviderInfo0 = appWidgetManager0.getAppWidgetInfo(v);
        if(appWidgetProviderInfo0 == null) {
            return q.Companion.getZero-MYxV2XQ();
        }
        int v1 = 0x7FFFFFFF;
        int v2 = Math.min(appWidgetProviderInfo0.minWidth, ((appWidgetProviderInfo0.resizeMode & 1) == 0 ? 0x7FFFFFFF : appWidgetProviderInfo0.minResizeWidth));
        int v3 = appWidgetProviderInfo0.minHeight;
        if((appWidgetProviderInfo0.resizeMode & 2) != 0) {
            v1 = appWidgetProviderInfo0.minResizeHeight;
        }
        return k.DpSize-YgX7TsA(M0.pixelsToDp(v2, displayMetrics0), M0.pixelsToDp(Math.min(v3, v1), displayMetrics0));
    }

    public static final f createFakeAppWidgetId() {
        Z7.q q0 = new Z7.q(0x80000000, -2);
        return new f(h.nextInt(g.Default, q0));
    }

    public static final String createUniqueRemoteUiName(int v) {
        return "appWidget-" + v;
    }

    @SuppressLint({"PrimitiveInCollection", "ListIterator"})
    public static final List extractAllSizes(Bundle bundle0, @SuppressLint({"PrimitiveInLambda"}) a a0) {
        ArrayList arrayList0 = bundle0.getParcelableArrayList("appWidgetSizes");
        if(arrayList0 != null && !arrayList0.isEmpty()) {
            List list0 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
            for(Object object0: arrayList0) {
                list0.add(q.box-impl(k.DpSize-YgX7TsA(j.constructor-impl(((SizeF)object0).getWidth()), j.constructor-impl(((SizeF)object0).getHeight()))));
            }
            return list0;
        }
        int v = bundle0.getInt("appWidgetMinHeight", 0);
        int v1 = bundle0.getInt("appWidgetMaxHeight", 0);
        int v2 = bundle0.getInt("appWidgetMinWidth", 0);
        int v3 = bundle0.getInt("appWidgetMaxWidth", 0);
        return v == 0 || v1 == 0 || v2 == 0 || v3 == 0 ? f0.listOf(a0.invoke()) : h0.listOf(new q[]{q.box-impl(k.DpSize-YgX7TsA(v2, v1)), q.box-impl(k.DpSize-YgX7TsA(v3, v))});
    }

    @SuppressLint({"PrimitiveInCollection"})
    public static final List extractOrientationSizes(Bundle bundle0) {
        int v = bundle0.getInt("appWidgetMinHeight", 0);
        int v1 = bundle0.getInt("appWidgetMaxWidth", 0);
        q q0 = null;
        q q1 = v == 0 || v1 == 0 ? null : q.box-impl(k.DpSize-YgX7TsA(v1, v));
        int v2 = bundle0.getInt("appWidgetMaxHeight", 0);
        int v3 = bundle0.getInt("appWidgetMinWidth", 0);
        if(v2 != 0 && v3 != 0) {
            q0 = q.box-impl(k.DpSize-YgX7TsA(v3, v2));
        }
        return h0.listOfNotNull(new q[]{q1, q0});
    }

    @SuppressLint({"ListIterator"})
    public static final q findBestSize-itqla9I(long v, Collection collection0) {
        ArrayList arrayList0 = new ArrayList();
        Iterator iterator0 = collection0.iterator();
        while(true) {
            q q0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            long v1 = ((q)object0).unbox-impl();
            if(((float)Math.ceil(q.getWidth-D9Ej5fM(v))) + 1.0f > q.getWidth-D9Ej5fM(v1) && ((float)Math.ceil(q.getHeight-D9Ej5fM(v))) + 1.0f > q.getHeight-D9Ej5fM(v1)) {
                float f = q.getWidth-D9Ej5fM(v);
                float f1 = q.getWidth-D9Ej5fM(v1);
                float f2 = q.getHeight-D9Ej5fM(v);
                float f3 = q.getHeight-D9Ej5fM(v1);
                q0 = t.to(q.box-impl(v1), ((float)((f2 - f3) * (f2 - f3) + (f - f1) * (f - f1))));
            }
            if(q0 != null) {
                arrayList0.add(q0);
            }
        }
        Iterator iterator1 = arrayList0.iterator();
        if(!iterator1.hasNext()) {
            return null;
        }
        Object object1 = iterator1.next();
        if(iterator1.hasNext()) {
            float f4 = ((Number)((Pair)object1).getSecond()).floatValue();
            while(true) {
                Object object2 = iterator1.next();
                float f5 = ((Number)((Pair)object2).getSecond()).floatValue();
                if(Float.compare(f4, f5) > 0) {
                    object1 = object2;
                    f4 = f5;
                }
                if(!iterator1.hasNext()) {
                    break;
                }
            }
        }
        return ((Pair)object1) == null ? null : ((q)((Pair)object1).getFirst());
    }

    public static final AppWidgetManager getAppWidgetManager(Context context0) {
        Object object0 = context0.getSystemService("appwidget");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.appwidget.AppWidgetManager");
        return (AppWidgetManager)object0;
    }

    public static final long getMinSize(AppWidgetProviderInfo appWidgetProviderInfo0, DisplayMetrics displayMetrics0) {
        int v = 0x7FFFFFFF;
        int v1 = Math.min(appWidgetProviderInfo0.minWidth, ((appWidgetProviderInfo0.resizeMode & 1) == 0 ? 0x7FFFFFFF : appWidgetProviderInfo0.minResizeWidth));
        int v2 = appWidgetProviderInfo0.minHeight;
        if((appWidgetProviderInfo0.resizeMode & 2) != 0) {
            v = appWidgetProviderInfo0.minResizeHeight;
        }
        return k.DpSize-YgX7TsA(M0.pixelsToDp(v1, displayMetrics0), M0.pixelsToDp(Math.min(v2, v), displayMetrics0));
    }

    public static final boolean isFakeId(f f0) {
        int v = f0.getAppWidgetId();
        return 0x80000000 <= v && v < -1;
    }

    public static final boolean isRealId(f f0) {
        return !AppWidgetUtilsKt.isFakeId(f0);
    }

    public static final void logException(Throwable throwable0) {
        Log.e("GlanceAppWidget", "Error in Glance App Widget", throwable0);
    }

    @SuppressLint({"ListIterator"})
    public static final Bundle optionsBundleOf(@SuppressLint({"PrimitiveInCollection"}) List list0) {
        if(list0.isEmpty()) {
            throw new IllegalArgumentException("There must be at least one size");
        }
        Pair pair0 = t.to(list0.get(0), list0.get(0));
        for(Object object0: list0) {
            long v = ((q)object0).unbox-impl();
            pair0 = t.to(q.box-impl(k.DpSize-YgX7TsA(j.constructor-impl(Math.min(q.getWidth-D9Ej5fM(((q)pair0.getFirst()).unbox-impl()), q.getWidth-D9Ej5fM(v))), j.constructor-impl(Math.min(q.getHeight-D9Ej5fM(((q)pair0.getFirst()).unbox-impl()), q.getHeight-D9Ej5fM(v))))), q.box-impl(k.DpSize-YgX7TsA(j.constructor-impl(Math.max(q.getWidth-D9Ej5fM(((q)pair0.getSecond()).unbox-impl()), q.getWidth-D9Ej5fM(v))), j.constructor-impl(Math.max(q.getHeight-D9Ej5fM(((q)pair0.getSecond()).unbox-impl()), q.getHeight-D9Ej5fM(v))))));
        }
        long v1 = ((q)pair0.component1()).unbox-impl();
        long v2 = ((q)pair0.component2()).unbox-impl();
        Bundle bundle0 = new Bundle();
        bundle0.putInt("appWidgetMinWidth", ((int)q.getWidth-D9Ej5fM(v1)));
        bundle0.putInt("appWidgetMinHeight", ((int)q.getHeight-D9Ej5fM(v1)));
        bundle0.putInt("appWidgetMaxWidth", ((int)q.getWidth-D9Ej5fM(v2)));
        bundle0.putInt("appWidgetMaxHeight", ((int)q.getHeight-D9Ej5fM(v2)));
        if(Build.VERSION.SDK_INT >= 0x1F) {
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object1: list0) {
                arrayList0.add(AppWidgetUtilsKt.toSizeF-EaSLcWc(((q)object1).unbox-impl()));
            }
            bundle0.putParcelableArrayList("appWidgetSizes", new ArrayList(arrayList0));
        }
        return bundle0;
    }

    public static final kotlinx.coroutines.flow.h runGlance(GlanceAppWidget glanceAppWidget0, Context context0, v v0) {
        return kotlinx.coroutines.flow.j.channelFlow(new p(glanceAppWidget0, context0, v0, null) {
            final Context $context;
            final v $id;
            final GlanceAppWidget $this_runGlance;
            private Object L$0;
            int label;

            {
                this.$this_runGlance = glanceAppWidget0;
                this.$context = context0;
                this.$id = v0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.AppWidgetUtilsKt.runGlance.1(this.$this_runGlance, this.$context, this.$id, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((androidx.glance.appwidget.AppWidgetUtilsKt.runGlance.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = (y)this.L$0;
                        AppWidgetUtilsKt.runGlance.1.receiver.1 appWidgetUtilsKt$runGlance$1$receiver$10 = new AppWidgetUtilsKt.runGlance.1.receiver.1(new AtomicReference(null), y0);
                        androidx.glance.appwidget.AppWidgetUtilsKt.runGlance.1.1 appWidgetUtilsKt$runGlance$1$10 = new p(this.$context, this.$id, null) {
                            final Context $context;
                            final v $id;
                            final GlanceAppWidget $this_runGlance;
                            int label;

                            {
                                this.$this_runGlance = glanceAppWidget0;
                                this.$context = context0;
                                this.$id = v0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.glance.appwidget.AppWidgetUtilsKt.runGlance.1.1(this.$this_runGlance, this.$context, this.$id, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.glance.appwidget.AppWidgetUtilsKt.runGlance.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return this.$this_runGlance.provideGlance(this.$context, this.$id, this) == object1 ? object1 : L.INSTANCE;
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
                        return kotlinx.coroutines.j.withContext(appWidgetUtilsKt$runGlance$1$receiver$10, appWidgetUtilsKt$runGlance$1$10, this) == object1 ? object1 : L.INSTANCE;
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

    @SuppressLint({"PrimitiveInCollection"})
    public static final List sortedBySize(Collection collection0) {
        return s0.sortedWith(collection0, e.compareBy(new l[]{androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.1.INSTANCE, androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.2.INSTANCE}));

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000F\n\u0002\b\u0003\u0010\u0005\u001A\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lg0/q;", "it", "", "invoke-EaSLcWc", "(J)Ljava/lang/Comparable;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.1 extends Lambda implements l {
            public static final androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.1 INSTANCE;

            static {
                androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.1.INSTANCE = new androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.1();
            }

            public androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-EaSLcWc(((q)object0).unbox-impl());
            }

            public final Comparable invoke-EaSLcWc(long v) {
                return (float)(q.getHeight-D9Ej5fM(v) * q.getWidth-D9Ej5fM(v));
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000F\n\u0002\b\u0003\u0010\u0005\u001A\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lg0/q;", "it", "", "invoke-EaSLcWc", "(J)Ljava/lang/Comparable;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.2 extends Lambda implements l {
            public static final androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.2 INSTANCE;

            static {
                androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.2.INSTANCE = new androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.2();
            }

            public androidx.glance.appwidget.AppWidgetUtilsKt.sortedBySize.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-EaSLcWc(((q)object0).unbox-impl());
            }

            public final Comparable invoke-EaSLcWc(long v) {
                return q.getWidth-D9Ej5fM(v);
            }
        }

    }

    public static final ArrayList toArrayList(Collection collection0) {
        return new ArrayList(collection0);
    }

    public static final String toSessionKey(f f0) {
        return AppWidgetUtilsKt.createUniqueRemoteUiName(f0.getAppWidgetId());
    }

    public static final SizeF toSizeF-EaSLcWc(long v) {
        return new SizeF(q.getWidth-D9Ej5fM(v), q.getHeight-D9Ej5fM(v));
    }
}

