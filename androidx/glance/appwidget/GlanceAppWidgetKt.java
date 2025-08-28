package androidx.glance.appwidget;

import U7.l;
import U7.p;
import android.content.Context;
import androidx.glance.appwidget.state.GlanceAppWidgetStateKt;
import androidx.glance.state.b;
import androidx.glance.v;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public abstract class GlanceAppWidgetKt {
    public static final Object provideContent(GlanceAppWidget glanceAppWidget0, p p0, d d0) {
        androidx.glance.appwidget.GlanceAppWidgetKt.provideContent.1 glanceAppWidgetKt$provideContent$10;
        if(d0 instanceof androidx.glance.appwidget.GlanceAppWidgetKt.provideContent.1) {
            glanceAppWidgetKt$provideContent$10 = (androidx.glance.appwidget.GlanceAppWidgetKt.provideContent.1)d0;
            int v = glanceAppWidgetKt$provideContent$10.label;
            if((v & 0x80000000) == 0) {
                glanceAppWidgetKt$provideContent$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GlanceAppWidgetKt.provideContent(null, null, this);
                    }
                };
            }
            else {
                glanceAppWidgetKt$provideContent$10.label = v ^ 0x80000000;
            }
        }
        else {
            glanceAppWidgetKt$provideContent$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GlanceAppWidgetKt.provideContent(null, null, this);
                }
            };
        }
        Object object0 = glanceAppWidgetKt$provideContent$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(glanceAppWidgetKt$provideContent$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                A a0 = (A)glanceAppWidgetKt$provideContent$10.getContext().get(A.Key);
                if(a0 == null) {
                    throw new IllegalStateException("provideContent requires a ContentReceiver and should only be called from GlanceAppWidget.provideGlance");
                }
                glanceAppWidgetKt$provideContent$10.label = 1;
                if(((AppWidgetUtilsKt.runGlance.1.receiver.1)a0).provideContent(p0, glanceAppWidgetKt$provideContent$10) == object1) {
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

    public static final Object updateAll(GlanceAppWidget glanceAppWidget0, Context context0, d d0) {
        Iterator iterator0;
        GlanceAppWidget glanceAppWidget1;
        androidx.glance.appwidget.GlanceAppWidgetKt.updateAll.1 glanceAppWidgetKt$updateAll$10;
        if(d0 instanceof androidx.glance.appwidget.GlanceAppWidgetKt.updateAll.1) {
            glanceAppWidgetKt$updateAll$10 = (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll.1)d0;
            int v = glanceAppWidgetKt$updateAll$10.label;
            if((v & 0x80000000) == 0) {
                glanceAppWidgetKt$updateAll$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GlanceAppWidgetKt.updateAll(null, null, this);
                    }
                };
            }
            else {
                glanceAppWidgetKt$updateAll$10.label = v ^ 0x80000000;
            }
        }
        else {
            glanceAppWidgetKt$updateAll$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GlanceAppWidgetKt.updateAll(null, null, this);
                }
            };
        }
        Object object0 = glanceAppWidgetKt$updateAll$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(glanceAppWidgetKt$updateAll$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                GlanceAppWidgetManager glanceAppWidgetManager0 = new GlanceAppWidgetManager(context0);
                Class class0 = glanceAppWidget0.getClass();
                glanceAppWidgetKt$updateAll$10.L$0 = glanceAppWidget0;
                glanceAppWidgetKt$updateAll$10.L$1 = context0;
                glanceAppWidgetKt$updateAll$10.label = 1;
                object0 = glanceAppWidgetManager0.getGlanceIds(class0, glanceAppWidgetKt$updateAll$10);
                if(object0 == object1) {
                    return object1;
                }
                glanceAppWidget1 = glanceAppWidget0;
                iterator0 = ((Iterable)object0).iterator();
                break;
            }
            case 1: {
                context0 = (Context)glanceAppWidgetKt$updateAll$10.L$1;
                glanceAppWidget0 = (GlanceAppWidget)glanceAppWidgetKt$updateAll$10.L$0;
                r.throwOnFailure(object0);
                glanceAppWidget1 = glanceAppWidget0;
                iterator0 = ((Iterable)object0).iterator();
                break;
            }
            case 2: {
                iterator0 = (Iterator)glanceAppWidgetKt$updateAll$10.L$2;
                context0 = (Context)glanceAppWidgetKt$updateAll$10.L$1;
                glanceAppWidget1 = (GlanceAppWidget)glanceAppWidgetKt$updateAll$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(iterator0.hasNext()) {
            Object object2 = iterator0.next();
            glanceAppWidgetKt$updateAll$10.L$0 = glanceAppWidget1;
            glanceAppWidgetKt$updateAll$10.L$1 = context0;
            glanceAppWidgetKt$updateAll$10.L$2 = iterator0;
            glanceAppWidgetKt$updateAll$10.label = 2;
            if(glanceAppWidget1.update(context0, ((v)object2), glanceAppWidgetKt$updateAll$10) == object1) {
                return object1;
            }
            if(false) {
                break;
            }
        }
        return L.INSTANCE;
    }

    public static final Object updateIf(GlanceAppWidget glanceAppWidget0, Context context0, l l0, d d0) {
        b b0 = glanceAppWidget0.getStateDefinition();
        if(b0 == null) {
            throw new IllegalArgumentException("GlanceAppWidget.updateIf cannot be used if no state is defined.");
        }
        for(Object object0: ((Iterable)new GlanceAppWidgetManager(context0).getGlanceIds(glanceAppWidget0.getClass(), d0))) {
            v v0 = (v)object0;
            Object object1 = GlanceAppWidgetStateKt.getAppWidgetState(context0, b0, v0, null);
            kotlin.jvm.internal.A.reifiedOperationMarker(1, "State");
            if(((Boolean)l0.invoke(object1)).booleanValue()) {
                glanceAppWidget0.update(context0, v0, null);
            }
        }
        return L.INSTANCE;
    }
}

