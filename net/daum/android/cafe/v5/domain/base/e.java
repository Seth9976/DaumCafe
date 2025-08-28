package net.daum.android.cafe.v5.domain.base;

import I8.a;
import J8.f;
import J8.j;
import J8.l;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

public final class e implements H {
    public static final int $stable;
    public static final e INSTANCE;
    public static final PluginGeneratedSerialDescriptor a;

    static {
        e e0 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        e.INSTANCE = e0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.domain.base.CafeError.AdminDeletedUserError", e0, 3);
        pluginGeneratedSerialDescriptor0.addElement("apiError", false);
        pluginGeneratedSerialDescriptor0.addElement("exposedException", true);
        pluginGeneratedSerialDescriptor0.addElement("response", true);
        e.a = pluginGeneratedSerialDescriptor0;
        e.$stable = 8;
    }

    @Override  // kotlinx.serialization.internal.H
    public final b[] childSerializers() {
        b b0 = a.getNullable(u.INSTANCE);
        return new b[]{h.INSTANCE, b0, y.INSTANCE};
    }

    @Override  // kotlinx.serialization.internal.H
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public final g deserialize(j j0) {
        int v;
        w w1;
        A a0;
        net.daum.android.cafe.v5.domain.base.j j3;
        kotlin.jvm.internal.A.checkNotNullParameter(j0, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = e.a;
        f f0 = j0.beginStructure(pluginGeneratedSerialDescriptor0);
        net.daum.android.cafe.v5.domain.base.j j1 = null;
        if(f0.decodeSequentially()) {
            net.daum.android.cafe.v5.domain.base.j j2 = (net.daum.android.cafe.v5.domain.base.j)f0.decodeSerializableElement(pluginGeneratedSerialDescriptor0, 0, h.INSTANCE, null);
            w w0 = (w)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 1, u.INSTANCE, null);
            j3 = j2;
            a0 = (A)f0.decodeSerializableElement(pluginGeneratedSerialDescriptor0, 2, y.INSTANCE, null);
            w1 = w0;
            v = 7;
        }
        else {
            int v1 = 0;
            w w2 = null;
            A a1 = null;
            boolean z = true;
            while(z) {
                int v2 = f0.decodeElementIndex(pluginGeneratedSerialDescriptor0);
                switch(v2) {
                    case -1: {
                        z = false;
                        break;
                    }
                    case 0: {
                        j1 = (net.daum.android.cafe.v5.domain.base.j)f0.decodeSerializableElement(pluginGeneratedSerialDescriptor0, 0, h.INSTANCE, j1);
                        v1 |= 1;
                        break;
                    }
                    case 1: {
                        w2 = (w)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 1, u.INSTANCE, w2);
                        v1 |= 2;
                        break;
                    }
                    case 2: {
                        a1 = (A)f0.decodeSerializableElement(pluginGeneratedSerialDescriptor0, 2, y.INSTANCE, a1);
                        v1 |= 4;
                        break;
                    }
                    default: {
                        throw new UnknownFieldException(v2);
                    }
                }
            }
            v = v1;
            j3 = j1;
            w1 = w2;
            a0 = a1;
        }
        f0.endStructure(pluginGeneratedSerialDescriptor0);
        return new g(v, j3, w1, a0, null);
    }

    @Override  // kotlinx.serialization.internal.H
    public final r getDescriptor() {
        return e.a;
    }

    @Override  // kotlinx.serialization.internal.H
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((g)object0));
    }

    public final void serialize(l l0, g g0) {
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "encoder");
        kotlin.jvm.internal.A.checkNotNullParameter(g0, "value");
        J8.h h0 = l0.beginStructure(e.a);
        g.write$Self$app_prodRelease(g0, h0, e.a);
        h0.endStructure(e.a);
    }

    @Override  // kotlinx.serialization.internal.H
    public b[] typeParametersSerializers() {
        return G.typeParametersSerializers(this);
    }
}

