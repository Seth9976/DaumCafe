package androidx.glance.appwidget.state;

import U7.p;
import android.content.Context;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.e;
import androidx.glance.appwidget.AppWidgetUtilsKt;
import androidx.glance.appwidget.GlanceAppWidget;
import androidx.glance.appwidget.f;
import androidx.glance.state.GlanceState;
import androidx.glance.state.PreferencesGlanceStateDefinition;
import androidx.glance.state.b;
import androidx.glance.v;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public abstract class GlanceAppWidgetStateKt {
    public static final Object getAppWidgetState(Context context0, b b0, v v0, d d0) {
        if(!(v0 instanceof f)) {
            throw new IllegalArgumentException("The glance ID is not the one of an App Widget");
        }
        return GlanceState.INSTANCE.getValue(context0, b0, AppWidgetUtilsKt.createUniqueRemoteUiName(((f)v0).getAppWidgetId()), d0);
    }

    public static final Object getAppWidgetState(GlanceAppWidget glanceAppWidget0, Context context0, v v0, d d0) {
        b b0 = glanceAppWidget0.getStateDefinition();
        if(b0 == null) {
            throw new IllegalStateException("No state defined in this provider");
        }
        return GlanceAppWidgetStateKt.getAppWidgetState(context0, b0, v0, d0);
    }

    public static final Object updateAppWidgetState(Context context0, b b0, v v0, p p0, d d0) {
        if(!(v0 instanceof f)) {
            throw new IllegalArgumentException("The glance ID is not the one of an App Widget");
        }
        return GlanceState.INSTANCE.updateValue(context0, b0, AppWidgetUtilsKt.createUniqueRemoteUiName(((f)v0).getAppWidgetId()), p0, d0);
    }

    public static final Object updateAppWidgetState(Context context0, v v0, p p0, d d0) {
        androidx.glance.appwidget.state.GlanceAppWidgetStateKt.updateAppWidgetState.4 glanceAppWidgetStateKt$updateAppWidgetState$40 = new p(p0, null) {
            final p $updateState;
            Object L$0;
            int label;

            {
                this.$updateState = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.state.GlanceAppWidgetStateKt.updateAppWidgetState.4(this.$updateState, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(e e0, d d0) {
                return ((androidx.glance.appwidget.state.GlanceAppWidgetStateKt.updateAppWidgetState.4)this.create(e0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((e)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        MutablePreferences mutablePreferences0 = ((e)this.L$0).toMutablePreferences();
                        this.L$0 = mutablePreferences0;
                        this.label = 1;
                        return this.$updateState.invoke(mutablePreferences0, this) == object1 ? object1 : mutablePreferences0;
                    }
                    case 1: {
                        Object object2 = (MutablePreferences)this.L$0;
                        r.throwOnFailure(object0);
                        return object2;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        Object object0 = GlanceAppWidgetStateKt.updateAppWidgetState(context0, PreferencesGlanceStateDefinition.INSTANCE, v0, glanceAppWidgetStateKt$updateAppWidgetState$40, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

