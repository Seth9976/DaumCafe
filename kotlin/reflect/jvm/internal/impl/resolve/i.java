package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Comparator;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.l;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;

public final class i implements Comparator {
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static int a(m m0) {
        if(f.isEnumEntry(m0)) {
            return 8;
        }
        if(m0 instanceof l) {
            return 7;
        }
        if(m0 instanceof h0) {
            return ((h0)m0).getExtensionReceiverParameter() == null ? 6 : 5;
        }
        if(m0 instanceof L) {
            return ((L)m0).getExtensionReceiverParameter() == null ? 4 : 3;
        }
        if(m0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f) {
            return 2;
        }
        return m0 instanceof u0 ? 1 : 0;
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((m)object0), ((m)object1));
    }

    public int compare(m m0, m m1) {
        Integer integer0;
        int v = i.a(m1) - i.a(m0);
        if(v != 0) {
            integer0 = v;
            return integer0 == null ? 0 : ((int)integer0);
        }
        if(f.isEnumEntry(m0) && f.isEnumEntry(m1)) {
            return 0;
        }
        int v1 = m0.getName().compareTo(m1.getName());
        integer0 = v1 == 0 ? null : v1;
        return integer0 == null ? 0 : ((int)integer0);
    }
}

