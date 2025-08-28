package androidx.glance.appwidget;

import U7.a;
import U7.p;
import X7.f;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.datastore.core.i;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.PreferencesKt;
import androidx.datastore.preferences.core.c;
import androidx.datastore.preferences.core.e;
import androidx.datastore.preferences.core.g;
import androidx.glance.v;
import g0.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.T0;
import kotlin.collections.U0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlin.t;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public final class GlanceAppWidgetManager {
    public static final int $stable;
    public final Context a;
    public final AppWidgetManager b;
    public final l c;
    public static final Q d;
    public static final f e;
    public static i f;
    public static final c g;

    static {
        GlanceAppWidgetManager.d = new Q(null);
        GlanceAppWidgetManager.$stable = 8;
        GlanceAppWidgetManager.e = PreferenceDataStoreDelegateKt.preferencesDataStore$default("GlanceAppWidgetManager", null, null, null, 14, null);
        GlanceAppWidgetManager.g = g.stringSetKey("list::Providers");
    }

    public GlanceAppWidgetManager(Context context0) {
        super();
        this.a = context0;
        this.b = AppWidgetManager.getInstance(context0);
        this.c = n.lazy(new a() {
            {
                GlanceAppWidgetManager.this = glanceAppWidgetManager0;
                super(0);
            }

            public final i invoke() {
                return GlanceAppWidgetManager.access$getOrCreateDataStore(GlanceAppWidgetManager.this);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public final Object a(d d0) {
        Iterable iterable0 = this.b.getInstalledProviders();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(A.areEqual(((AppWidgetProviderInfo)object0).provider.getPackageName(), this.a.getPackageName())) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList();
        for(Object object1: arrayList0) {
            GlanceAppWidgetReceiver glanceAppWidgetReceiver0 = Q.access$maybeGlanceAppWidgetReceiver(GlanceAppWidgetManager.d, ((AppWidgetProviderInfo)object1));
            if(glanceAppWidgetReceiver0 != null) {
                arrayList1.add(glanceAppWidgetReceiver0);
            }
        }
        return this.b().updateData(new GlanceAppWidgetManager.addAllReceiversAndProvidersToPreferences.2(arrayList1, null), d0);
    }

    public static final Object access$addAllReceiversAndProvidersToPreferences(GlanceAppWidgetManager glanceAppWidgetManager0, d d0) {
        return glanceAppWidgetManager0.a(d0);
    }

    public static final i access$getOrCreateDataStore(GlanceAppWidgetManager glanceAppWidgetManager0) {
        i i0;
        glanceAppWidgetManager0.getClass();
        Q q0 = GlanceAppWidgetManager.d;
        __monitor_enter(q0);
        try {
            i0 = GlanceAppWidgetManager.f;
            if(i0 == null) {
                i0 = Q.access$getAppManagerDataStore(q0, glanceAppWidgetManager0.a);
                GlanceAppWidgetManager.f = i0;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(q0);
            throw throwable0;
        }
        __monitor_exit(q0);
        return i0;
    }

    public static final Object access$getState(GlanceAppWidgetManager glanceAppWidgetManager0, d d0) {
        return glanceAppWidgetManager0.c(d0);
    }

    public final i b() {
        return (i)this.c.getValue();
    }

    public final Object c(d d0) {
        GlanceAppWidgetManager glanceAppWidgetManager2;
        e e0;
        GlanceAppWidgetManager glanceAppWidgetManager1;
        GlanceAppWidgetManager glanceAppWidgetManager0;
        GlanceAppWidgetManager.getState.1 glanceAppWidgetManager$getState$10;
        if(d0 instanceof GlanceAppWidgetManager.getState.1) {
            glanceAppWidgetManager$getState$10 = (GlanceAppWidgetManager.getState.1)d0;
            int v = glanceAppWidgetManager$getState$10.label;
            if((v & 0x80000000) == 0) {
                glanceAppWidgetManager$getState$10 = new GlanceAppWidgetManager.getState.1(this, d0);
            }
            else {
                glanceAppWidgetManager$getState$10.label = v ^ 0x80000000;
            }
        }
        else {
            glanceAppWidgetManager$getState$10 = new GlanceAppWidgetManager.getState.1(this, d0);
        }
        Object object0 = glanceAppWidgetManager$getState$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        c c0 = GlanceAppWidgetManager.g;
        switch(glanceAppWidgetManager$getState$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = this.b().getData();
                glanceAppWidgetManager$getState$10.L$0 = this;
                glanceAppWidgetManager$getState$10.L$1 = this;
                glanceAppWidgetManager$getState$10.label = 1;
                object0 = j.first(h0, glanceAppWidgetManager$getState$10);
                if(object0 == object1) {
                    return object1;
                }
                glanceAppWidgetManager0 = this;
                glanceAppWidgetManager1 = glanceAppWidgetManager0;
                goto label_28;
            }
            case 1: {
                glanceAppWidgetManager0 = (GlanceAppWidgetManager)glanceAppWidgetManager$getState$10.L$1;
                glanceAppWidgetManager1 = (GlanceAppWidgetManager)glanceAppWidgetManager$getState$10.L$0;
                r.throwOnFailure(object0);
            label_28:
                if(((e)object0).get(c0) == null) {
                    object0 = null;
                }
                e0 = (e)object0;
                if(e0 == null) {
                    glanceAppWidgetManager$getState$10.L$0 = glanceAppWidgetManager0;
                    glanceAppWidgetManager$getState$10.L$1 = null;
                    glanceAppWidgetManager$getState$10.label = 2;
                    object0 = glanceAppWidgetManager1.a(glanceAppWidgetManager$getState$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    glanceAppWidgetManager2 = glanceAppWidgetManager0;
                    goto label_42;
                }
                goto label_44;
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        glanceAppWidgetManager2 = (GlanceAppWidgetManager)glanceAppWidgetManager$getState$10.L$0;
        r.throwOnFailure(object0);
    label_42:
        e0 = (e)object0;
        glanceAppWidgetManager0 = glanceAppWidgetManager2;
    label_44:
        String s = glanceAppWidgetManager0.a.getPackageName();
        Set set0 = (Set)e0.get(c0);
        if(set0 == null) {
            return new S(null, null, 3, null);
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object2: set0) {
            ComponentName componentName0 = new ComponentName(s, ((String)object2));
            String s1 = (String)e0.get(Q.access$providerKey(GlanceAppWidgetManager.d, ((String)object2)));
            Pair pair0 = s1 == null ? null : t.to(componentName0, s1);
            if(pair0 != null) {
                arrayList0.add(pair0);
            }
        }
        return new S(G0.toMap(arrayList0));
    }

    public final Object cleanReceivers$glance_appwidget_release(d d0) {
        String s = this.a.getPackageName();
        Iterable iterable0 = this.b.getInstalledProviders();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(A.areEqual(((AppWidgetProviderInfo)object0).provider.getPackageName(), s)) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            arrayList1.add(((AppWidgetProviderInfo)object1).provider.getClassName());
        }
        Set set0 = s0.toSet(arrayList1);
        Object object2 = this.b().updateData(new p(null) {
            final Set $receivers;
            Object L$0;
            int label;

            {
                this.$receivers = set0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.GlanceAppWidgetManager.cleanReceivers.2(this.$receivers, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(e e0, d d0) {
                return ((androidx.glance.appwidget.GlanceAppWidgetManager.cleanReceivers.2)this.create(e0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((e)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Object object1 = (e)this.L$0;
                Set set0 = (Set)((e)object1).get(GlanceAppWidgetManager.g);
                if(set0 == null) {
                    return object1;
                }
                Set set1 = this.$receivers;
                ArrayList arrayList0 = new ArrayList();
                for(Object object2: set0) {
                    if(!set1.contains(((String)object2))) {
                        arrayList0.add(object2);
                    }
                }
                if(arrayList0.isEmpty()) {
                    return object1;
                }
                MutablePreferences mutablePreferences0 = ((e)object1).toMutablePreferences();
                mutablePreferences0.set(GlanceAppWidgetManager.g, U0.minus(set0, arrayList0));
                for(Object object3: arrayList0) {
                    mutablePreferences0.remove(Q.access$providerKey(GlanceAppWidgetManager.d, ((String)object3)));
                }
                return mutablePreferences0.toPreferences();
            }
        }, d0);
        return object2 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object2 : L.INSTANCE;
    }

    public final Object clearDataStore$glance_appwidget_release(d d0) {
        Object object0 = PreferencesKt.edit(this.b(), new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.GlanceAppWidgetManager.clearDataStore.2(d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                return ((androidx.glance.appwidget.GlanceAppWidgetManager.clearDataStore.2)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((MutablePreferences)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                ((MutablePreferences)this.L$0).clear();
                return L.INSTANCE;
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final int getAppWidgetId(v v0) {
        if(!(v0 instanceof androidx.glance.appwidget.f)) {
            throw new IllegalArgumentException("This method only accepts App Widget Glance Id");
        }
        return ((androidx.glance.appwidget.f)v0).getAppWidgetId();
    }

    public final Object getAppWidgetSizes(v v0, d d0) {
        if(!(v0 instanceof androidx.glance.appwidget.f)) {
            throw new IllegalArgumentException("This method only accepts App Widget Glance Id");
        }
        return AppWidgetUtilsKt.extractAllSizes(this.b.getAppWidgetOptions(((androidx.glance.appwidget.f)v0).getAppWidgetId()), androidx.glance.appwidget.GlanceAppWidgetManager.getAppWidgetSizes.3.INSTANCE);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lg0/q;", "invoke-MYxV2XQ", "()J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.GlanceAppWidgetManager.getAppWidgetSizes.3 extends Lambda implements a {
            public static final androidx.glance.appwidget.GlanceAppWidgetManager.getAppWidgetSizes.3 INSTANCE;

            static {
                androidx.glance.appwidget.GlanceAppWidgetManager.getAppWidgetSizes.3.INSTANCE = new androidx.glance.appwidget.GlanceAppWidgetManager.getAppWidgetSizes.3();
            }

            public androidx.glance.appwidget.GlanceAppWidgetManager.getAppWidgetSizes.3() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return q.box-impl(this.invoke-MYxV2XQ());
            }

            public final long invoke-MYxV2XQ() {
                return q.Companion.getZero-MYxV2XQ();
            }
        }

    }

    public final v getGlanceIdBy(int v) {
        if(this.b.getAppWidgetInfo(v) == null) {
            throw new IllegalArgumentException("Invalid AppWidget ID.");
        }
        return new androidx.glance.appwidget.f(v);
    }

    public final v getGlanceIdBy(Intent intent0) {
        Bundle bundle0 = intent0.getExtras();
        int v = bundle0 == null ? 0 : bundle0.getInt("appWidgetId", 0);
        return v == 0 ? null : new androidx.glance.appwidget.f(v);
    }

    public final Object getGlanceIds(Class class0, d d0) {
        GlanceAppWidgetManager glanceAppWidgetManager0;
        androidx.glance.appwidget.GlanceAppWidgetManager.getGlanceIds.1 glanceAppWidgetManager$getGlanceIds$10;
        if(d0 instanceof androidx.glance.appwidget.GlanceAppWidgetManager.getGlanceIds.1) {
            glanceAppWidgetManager$getGlanceIds$10 = (androidx.glance.appwidget.GlanceAppWidgetManager.getGlanceIds.1)d0;
            int v = glanceAppWidgetManager$getGlanceIds$10.label;
            if((v & 0x80000000) == 0) {
                glanceAppWidgetManager$getGlanceIds$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        GlanceAppWidgetManager.this = glanceAppWidgetManager0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GlanceAppWidgetManager.this.getGlanceIds(null, this);
                    }
                };
            }
            else {
                glanceAppWidgetManager$getGlanceIds$10.label = v ^ 0x80000000;
            }
        }
        else {
            glanceAppWidgetManager$getGlanceIds$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    GlanceAppWidgetManager.this = glanceAppWidgetManager0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GlanceAppWidgetManager.this.getGlanceIds(null, this);
                }
            };
        }
        Object object0 = glanceAppWidgetManager$getGlanceIds$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(glanceAppWidgetManager$getGlanceIds$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                glanceAppWidgetManager$getGlanceIds$10.L$0 = this;
                glanceAppWidgetManager$getGlanceIds$10.L$1 = class0;
                glanceAppWidgetManager$getGlanceIds$10.label = 1;
                object0 = this.c(glanceAppWidgetManager$getGlanceIds$10);
                if(object0 == object1) {
                    return object1;
                }
                glanceAppWidgetManager0 = this;
                break;
            }
            case 1: {
                class0 = (Class)glanceAppWidgetManager$getGlanceIds$10.L$1;
                glanceAppWidgetManager0 = (GlanceAppWidgetManager)glanceAppWidgetManager$getGlanceIds$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        String s = class0.getCanonicalName();
        if(s == null) {
            throw new IllegalArgumentException("no canonical provider name");
        }
        List list0 = (List)((S)object0).getProviderNameToReceivers().get(s);
        if(list0 == null) {
            return h0.emptyList();
        }
        Object object2 = new ArrayList();
        for(Object object3: list0) {
            int[] arr_v = glanceAppWidgetManager0.b.getAppWidgetIds(((ComponentName)object3));
            ArrayList arrayList0 = new ArrayList(arr_v.length);
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                arrayList0.add(new androidx.glance.appwidget.f(arr_v[v1]));
            }
            n0.addAll(((Collection)object2), arrayList0);
        }
        return object2;
    }

    public final Object listKnownReceivers$glance_appwidget_release(d d0) {
        androidx.glance.appwidget.GlanceAppWidgetManager.listKnownReceivers.1 glanceAppWidgetManager$listKnownReceivers$10;
        if(d0 instanceof androidx.glance.appwidget.GlanceAppWidgetManager.listKnownReceivers.1) {
            glanceAppWidgetManager$listKnownReceivers$10 = (androidx.glance.appwidget.GlanceAppWidgetManager.listKnownReceivers.1)d0;
            int v = glanceAppWidgetManager$listKnownReceivers$10.label;
            if((v & 0x80000000) == 0) {
                glanceAppWidgetManager$listKnownReceivers$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        GlanceAppWidgetManager.this = glanceAppWidgetManager0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GlanceAppWidgetManager.this.listKnownReceivers$glance_appwidget_release(this);
                    }
                };
            }
            else {
                glanceAppWidgetManager$listKnownReceivers$10.label = v ^ 0x80000000;
            }
        }
        else {
            glanceAppWidgetManager$listKnownReceivers$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    GlanceAppWidgetManager.this = glanceAppWidgetManager0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GlanceAppWidgetManager.this.listKnownReceivers$glance_appwidget_release(this);
                }
            };
        }
        Object object0 = glanceAppWidgetManager$listKnownReceivers$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(glanceAppWidgetManager$listKnownReceivers$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = this.b().getData();
                glanceAppWidgetManager$listKnownReceivers$10.label = 1;
                object0 = j.firstOrNull(h0, glanceAppWidgetManager$listKnownReceivers$10);
                if(object0 == object1) {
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
        return ((e)object0) != null ? ((Set)((e)object0).get(GlanceAppWidgetManager.g)) : null;
    }

    public final Object requestPinGlanceAppWidget(Class class0, GlanceAppWidget glanceAppWidget0, Object object0, PendingIntent pendingIntent0, d d0) {
        Bundle bundle2;
        ComponentName componentName1;
        GlanceAppWidgetManager glanceAppWidgetManager0;
        Bundle bundle0;
        androidx.glance.appwidget.GlanceAppWidgetManager.requestPinGlanceAppWidget.1 glanceAppWidgetManager$requestPinGlanceAppWidget$10;
        if(d0 instanceof androidx.glance.appwidget.GlanceAppWidgetManager.requestPinGlanceAppWidget.1) {
            glanceAppWidgetManager$requestPinGlanceAppWidget$10 = (androidx.glance.appwidget.GlanceAppWidgetManager.requestPinGlanceAppWidget.1)d0;
            int v = glanceAppWidgetManager$requestPinGlanceAppWidget$10.label;
            if((v & 0x80000000) == 0) {
                glanceAppWidgetManager$requestPinGlanceAppWidget$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        GlanceAppWidgetManager.this = glanceAppWidgetManager0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GlanceAppWidgetManager.this.requestPinGlanceAppWidget(null, null, null, null, this);
                    }
                };
            }
            else {
                glanceAppWidgetManager$requestPinGlanceAppWidget$10.label = v ^ 0x80000000;
            }
        }
        else {
            glanceAppWidgetManager$requestPinGlanceAppWidget$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    GlanceAppWidgetManager.this = glanceAppWidgetManager0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GlanceAppWidgetManager.this.requestPinGlanceAppWidget(null, null, null, null, this);
                }
            };
        }
        Object object1 = glanceAppWidgetManager$requestPinGlanceAppWidget$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(glanceAppWidgetManager$requestPinGlanceAppWidget$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                AppWidgetManager appWidgetManager0 = this.b;
                if(P.INSTANCE.isRequestPinAppWidgetSupported(appWidgetManager0)) {
                    Context context0 = this.a;
                    ComponentName componentName0 = new ComponentName(context0.getPackageName(), class0.getName());
                    bundle0 = new Bundle();
                    if(glanceAppWidget0 != null) {
                        for(Object object3: appWidgetManager0.getInstalledProviders()) {
                            AppWidgetProviderInfo appWidgetProviderInfo0 = (AppWidgetProviderInfo)object3;
                            if(!A.areEqual(appWidgetProviderInfo0.provider, componentName0)) {
                                continue;
                            }
                            androidx.glance.appwidget.f f0 = new androidx.glance.appwidget.f(0);
                            Bundle bundle1 = Bundle.EMPTY;
                            q q0 = q.box-impl(AppWidgetUtilsKt.getMinSize(appWidgetProviderInfo0, context0.getResources().getDisplayMetrics()));
                            glanceAppWidgetManager$requestPinGlanceAppWidget$10.L$0 = this;
                            glanceAppWidgetManager$requestPinGlanceAppWidget$10.L$1 = pendingIntent0;
                            glanceAppWidgetManager$requestPinGlanceAppWidget$10.L$2 = componentName0;
                            glanceAppWidgetManager$requestPinGlanceAppWidget$10.L$3 = bundle0;
                            glanceAppWidgetManager$requestPinGlanceAppWidget$10.L$4 = bundle0;
                            glanceAppWidgetManager$requestPinGlanceAppWidget$10.label = 1;
                            Object object4 = AppWidgetComposerKt.compose-DR8WL-M(glanceAppWidget0, this.a, f0, bundle1, q0, object0, glanceAppWidgetManager$requestPinGlanceAppWidget$10);
                            if(object4 == object2) {
                                return object2;
                            }
                            glanceAppWidgetManager0 = this;
                            componentName1 = componentName0;
                            object1 = object4;
                            bundle2 = bundle0;
                            break alab1;
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    return O7.a.boxBoolean(P.INSTANCE.requestPinAppWidget(this.b, componentName0, bundle0, pendingIntent0));
                }
                return O7.a.boxBoolean(false);
            }
            case 1: {
                bundle0 = (Bundle)glanceAppWidgetManager$requestPinGlanceAppWidget$10.L$4;
                bundle2 = (Bundle)glanceAppWidgetManager$requestPinGlanceAppWidget$10.L$3;
                componentName1 = (ComponentName)glanceAppWidgetManager$requestPinGlanceAppWidget$10.L$2;
                pendingIntent0 = (PendingIntent)glanceAppWidgetManager$requestPinGlanceAppWidget$10.L$1;
                glanceAppWidgetManager0 = (GlanceAppWidgetManager)glanceAppWidgetManager$requestPinGlanceAppWidget$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        bundle0.putParcelable("appWidgetPreview", ((RemoteViews)object1));
        return O7.a.boxBoolean(P.INSTANCE.requestPinAppWidget(glanceAppWidgetManager0.b, componentName1, bundle2, pendingIntent0));
    }

    public static Object requestPinGlanceAppWidget$default(GlanceAppWidgetManager glanceAppWidgetManager0, Class class0, GlanceAppWidget glanceAppWidget0, Object object0, PendingIntent pendingIntent0, d d0, int v, Object object1) {
        GlanceAppWidget glanceAppWidget1 = (v & 2) == 0 ? glanceAppWidget0 : null;
        Object object2 = (v & 4) == 0 ? object0 : null;
        return (v & 8) == 0 ? glanceAppWidgetManager0.requestPinGlanceAppWidget(class0, glanceAppWidget1, object2, pendingIntent0, d0) : glanceAppWidgetManager0.requestPinGlanceAppWidget(class0, glanceAppWidget1, object2, null, d0);
    }

    public final Object updateReceiver$glance_appwidget_release(GlanceAppWidgetReceiver glanceAppWidgetReceiver0, GlanceAppWidget glanceAppWidget0, d d0) {
        String s = Q.access$canonicalName(GlanceAppWidgetManager.d, glanceAppWidgetReceiver0);
        String s1 = Q.access$canonicalName(GlanceAppWidgetManager.d, glanceAppWidget0);
        Object object0 = this.b().updateData(new p(s1, null) {
            final String $providerName;
            final String $receiverName;
            Object L$0;
            int label;

            {
                this.$receiverName = s;
                this.$providerName = s1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.GlanceAppWidgetManager.updateReceiver.2(this.$receiverName, this.$providerName, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(e e0, d d0) {
                return ((androidx.glance.appwidget.GlanceAppWidgetManager.updateReceiver.2)this.create(e0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((e)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                e e0 = (e)this.L$0;
                MutablePreferences mutablePreferences0 = e0.toMutablePreferences();
                String s = this.$receiverName;
                String s1 = this.$providerName;
                c c0 = GlanceAppWidgetManager.g;
                Set set0 = (Set)e0.get(GlanceAppWidgetManager.g);
                if(set0 == null) {
                    set0 = T0.emptySet();
                }
                mutablePreferences0.set(c0, U0.plus(set0, s));
                mutablePreferences0.set(Q.access$providerKey(GlanceAppWidgetManager.d, s), s1);
                return mutablePreferences0.toPreferences();
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

