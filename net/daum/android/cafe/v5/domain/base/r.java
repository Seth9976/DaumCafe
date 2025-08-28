package net.daum.android.cafe.v5.domain.base;

import I8.a;
import J8.f;
import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

public final class r implements H {
    public static final int $stable;
    public static final r INSTANCE;
    public static final PluginGeneratedSerialDescriptor a;

    static {
        r r0 = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
        r.INSTANCE = r0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.domain.base.CafeError.DefaultError", r0, 2);
        pluginGeneratedSerialDescriptor0.addElement("apiError", true);
        pluginGeneratedSerialDescriptor0.addElement("exposedException", true);
        r.a = pluginGeneratedSerialDescriptor0;
        r.$stable = 8;
    }

    @Override  // kotlinx.serialization.internal.H
    public final b[] childSerializers() {
        b b0 = a.getNullable(u.INSTANCE);
        return new b[]{h.INSTANCE, b0};
    }

    @Override  // kotlinx.serialization.internal.H
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public final t deserialize(j j0) {
        int v;
        w w0;
        net.daum.android.cafe.v5.domain.base.j j1;
        A.checkNotNullParameter(j0, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = r.a;
        f f0 = j0.beginStructure(pluginGeneratedSerialDescriptor0);
        if(f0.decodeSequentially()) {
            j1 = (net.daum.android.cafe.v5.domain.base.j)f0.decodeSerializableElement(pluginGeneratedSerialDescriptor0, 0, h.INSTANCE, null);
            w0 = (w)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 1, u.INSTANCE, null);
            v = 3;
        }
        else {
            int v1 = 0;
            j1 = null;
            w w1 = null;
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
                        w1 = (w)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 1, u.INSTANCE, w1);
                        v1 |= 2;
                        break;
                    }
                    default: {
                        throw new UnknownFieldException(v2);
                    }
                }
            }
            w0 = w1;
            v = v1;
        }
        f0.endStructure(pluginGeneratedSerialDescriptor0);
        return new t(v, j1, w0, null);
    }

    @Override  // kotlinx.serialization.internal.H
    public final kotlinx.serialization.descriptors.r getDescriptor() {
        return r.a;
    }

    @Override  // kotlinx.serialization.internal.H
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((t)object0));
    }

    public final void serialize(l l0, t t0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(t0, "value");
        J8.h h0 = l0.beginStructure(r.a);
        t.write$Self$app_prodRelease(t0, h0, r.a);
        h0.endStructure(r.a);
    }

    @Override  // kotlinx.serialization.internal.H
    public b[] typeParametersSerializers() {
        return G.typeParametersSerializers(this);
    }
}

