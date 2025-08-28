package androidx.glance.appwidget;

import O7.a;
import U7.p;
import android.content.Context;
import androidx.glance.appwidget.protobuf.S0;
import androidx.glance.n;
import androidx.glance.state.GlanceState;
import b1.h;
import b1.i;
import b1.k;
import b1.l;
import b1.o;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;

public final class LayoutConfiguration {
    public static final int $stable;
    public static final LayoutConfiguration.Companion Companion;
    public final Context a;
    public final Map b;
    public int c;
    public final int d;
    public final Set e;
    public final Set f;

    static {
        LayoutConfiguration.Companion = new LayoutConfiguration.Companion(null);
        LayoutConfiguration.$stable = 8;
    }

    public LayoutConfiguration(Context context0, Map map0, int v, int v1, Set set0, int v2) {
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        if((v2 & 0x20) != 0) {
            set0 = new LinkedHashSet();
        }
        super();
        this.a = context0;
        this.b = map0;
        this.c = v;
        this.d = v1;
        this.e = linkedHashSet0;
        this.f = set0;
    }

    public final int addLayout(n n0) {
        int v1;
        int v;
        Integer integer0;
        o o0 = WidgetLayoutKt.createNode(this.a, n0);
        __monitor_enter(this);
        try {
            integer0 = (Integer)this.b.get(o0);
            if(integer0 == null) {
                v = this.c;
                while(this.f.contains(v)) {
                    v = (v + 1) % LayoutSelectionKt.getTopLevelLayoutsCount();
                    if(v == this.c) {
                        throw new IllegalArgumentException("Cannot assign a valid layout index to the new layout: no free index left.");
                    }
                    if(false) {
                        break;
                    }
                }
                this.c = (v + 1) % LayoutSelectionKt.getTopLevelLayoutsCount();
                this.e.add(v);
                this.f.add(v);
                this.b.put(o0, v);
                goto label_14;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_14:
        __monitor_exit(this);
        return v;
        try {
        label_16:
            v1 = integer0.intValue();
            this.e.add(v1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return v1;
    }

    public final Object save(d d0) {
        androidx.glance.appwidget.LayoutConfiguration.save.2 layoutConfiguration$save$20 = new p(null) {
            Object L$0;
            int label;

            {
                LayoutConfiguration.this = layoutConfiguration0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.LayoutConfiguration.save.2(LayoutConfiguration.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(i i0, d d0) {
                return ((androidx.glance.appwidget.LayoutConfiguration.save.2)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                S0 s00 = ((i)this.L$0).toBuilder();
                LayoutConfiguration layoutConfiguration0 = LayoutConfiguration.this;
                ((h)s00).setNextIndex(((h)s00).getNextIndex());
                ((h)s00).clearLayout();
                for(Object object1: layoutConfiguration0.b.entrySet()) {
                    o o0 = (o)((Map.Entry)object1).getKey();
                    int v = ((Number)((Map.Entry)object1).getValue()).intValue();
                    if(layoutConfiguration0.e.contains(a.boxInt(v))) {
                        k k0 = l.newBuilder();
                        k0.setLayout(o0);
                        k0.setLayoutIndex(v);
                        ((h)s00).addLayout(k0);
                    }
                }
                return ((h)s00).build();
            }
        };
        Object object0 = GlanceState.INSTANCE.updateValue(this.a, LayoutStateDefinition.INSTANCE, WidgetLayoutKt.access$layoutDatastoreKey(this.d), layoutConfiguration$save$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

