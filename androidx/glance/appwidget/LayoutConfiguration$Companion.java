package androidx.glance.appwidget;

import android.content.Context;
import android.util.Log;
import androidx.compose.animation.j0;
import androidx.datastore.core.CorruptionException;
import androidx.glance.state.GlanceState;
import b1.i;
import b1.l;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlin.t;

public final class LayoutConfiguration.Companion {
    public LayoutConfiguration.Companion(s s0) {
        super();
    }

    public final LayoutConfiguration create$glance_appwidget_release(Context context0, int v) {
        return new LayoutConfiguration(context0, new LinkedHashMap(), 0, v, null, 0x30);
    }

    public final LayoutConfiguration create$glance_appwidget_release(Context context0, int v, int v1, Collection collection0) {
        return new LayoutConfiguration(context0, new LinkedHashMap(), v1, v, s0.toMutableSet(collection0), 16);
    }

    public static LayoutConfiguration create$glance_appwidget_release$default(LayoutConfiguration.Companion layoutConfiguration$Companion0, Context context0, int v, int v1, Collection collection0, int v2, Object object0) {
        if((v2 & 8) != 0) {
            collection0 = h0.emptyList();
        }
        return layoutConfiguration$Companion0.create$glance_appwidget_release(context0, v, v1, collection0);
    }

    public final Object load$glance_appwidget_release(Context context0, int v, d d0) {
        i i0;
        androidx.glance.appwidget.LayoutConfiguration.Companion.load.1 layoutConfiguration$Companion$load$10;
        if(d0 instanceof androidx.glance.appwidget.LayoutConfiguration.Companion.load.1) {
            layoutConfiguration$Companion$load$10 = (androidx.glance.appwidget.LayoutConfiguration.Companion.load.1)d0;
            int v1 = layoutConfiguration$Companion$load$10.label;
            if((v1 & 0x80000000) == 0) {
                layoutConfiguration$Companion$load$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        LayoutConfiguration.Companion.this = layoutConfiguration$Companion0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return LayoutConfiguration.Companion.this.load$glance_appwidget_release(null, 0, this);
                    }
                };
            }
            else {
                layoutConfiguration$Companion$load$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            layoutConfiguration$Companion$load$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                int label;
                Object result;

                {
                    LayoutConfiguration.Companion.this = layoutConfiguration$Companion0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return LayoutConfiguration.Companion.this.load$glance_appwidget_release(null, 0, this);
                }
            };
        }
        Object object0 = layoutConfiguration$Companion$load$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(layoutConfiguration$Companion$load$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    layoutConfiguration$Companion$load$10.L$0 = context0;
                    layoutConfiguration$Companion$load$10.I$0 = v;
                    layoutConfiguration$Companion$load$10.label = 1;
                    object0 = GlanceState.INSTANCE.getValue(context0, LayoutStateDefinition.INSTANCE, WidgetLayoutKt.access$layoutDatastoreKey(v), layoutConfiguration$Companion$load$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    i0 = (i)object0;
                    goto label_32;
                }
                catch(CorruptionException corruptionException0) {
                    break;
                }
                catch(IOException iOException0) {
                    goto label_30;
                }
            }
            case 1: {
                v = layoutConfiguration$Companion$load$10.I$0;
                context0 = (Context)layoutConfiguration$Companion$load$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    i0 = (i)object0;
                    goto label_32;
                }
                catch(CorruptionException corruptionException0) {
                    break;
                }
                catch(IOException iOException0) {
                    goto label_30;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Log.e("GlanceAppWidget", "Set of layout structures for App Widget id " + v + " is corrupted", corruptionException0);
        i0 = i.getDefaultInstance();
        goto label_32;
    label_30:
        Log.e("GlanceAppWidget", "I/O error reading set of layout structures for App Widget id " + v, iOException0);
        i0 = i.getDefaultInstance();
    label_32:
        Iterable iterable0 = i0.getLayoutList();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(iterable0, 10, 16));
        for(Object object2: iterable0) {
            Pair pair0 = t.to(((l)object2).getLayout(), O7.a.boxInt(((l)object2).getLayoutIndex()));
            linkedHashMap0.put(pair0.getFirst(), pair0.getSecond());
        }
        Map map0 = G0.toMutableMap(linkedHashMap0);
        return new LayoutConfiguration(context0, map0, i0.getNextIndex(), v, s0.toMutableSet(map0.values()), 16);
    }
}

