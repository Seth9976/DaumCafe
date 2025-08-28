package androidx.glance.appwidget;

import O7.d;
import U7.p;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.c;
import androidx.datastore.preferences.core.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "androidx.glance.appwidget.GlanceAppWidgetManager$addAllReceiversAndProvidersToPreferences$2", f = "GlanceAppWidgetManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/datastore/preferences/core/e;", "prefs", "<anonymous>", "(Landroidx/datastore/preferences/core/e;)Landroidx/datastore/preferences/core/e;"}, k = 3, mv = {1, 8, 0})
final class GlanceAppWidgetManager.addAllReceiversAndProvidersToPreferences.2 extends SuspendLambda implements p {
    final List $installedGlanceAppWidgetReceivers;
    Object L$0;
    int label;

    public GlanceAppWidgetManager.addAllReceiversAndProvidersToPreferences.2(List list0, kotlin.coroutines.d d0) {
        this.$installedGlanceAppWidgetReceivers = list0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new GlanceAppWidgetManager.addAllReceiversAndProvidersToPreferences.2(this.$installedGlanceAppWidgetReceivers, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(e e0, kotlin.coroutines.d d0) {
        return ((GlanceAppWidgetManager.addAllReceiversAndProvidersToPreferences.2)this.create(e0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((e)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        MutablePreferences mutablePreferences0 = ((e)this.L$0).toMutablePreferences();
        c c0 = GlanceAppWidgetManager.access$getProvidersKey$cp();
        Iterable iterable0 = this.$installedGlanceAppWidgetReceivers;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object1: iterable0) {
            arrayList0.add(((GlanceAppWidgetReceiver)object1).getClass().getName());
        }
        mutablePreferences0.set(c0, s0.toSet(arrayList0));
        for(Object object2: iterable0) {
            mutablePreferences0.set(Q.access$providerKey(GlanceAppWidgetManager.access$getCompanion$p(), Q.access$canonicalName(GlanceAppWidgetManager.access$getCompanion$p(), ((GlanceAppWidgetReceiver)object2))), Q.access$canonicalName(GlanceAppWidgetManager.access$getCompanion$p(), ((GlanceAppWidgetReceiver)object2).getGlanceAppWidget()));
        }
        return mutablePreferences0.toPreferences();
    }
}

