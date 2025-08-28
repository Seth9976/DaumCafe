package net.daum.android.cafe.v5.domain.base;

import I8.a;
import J8.f;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;

public final class h implements H {
    public static final int $stable;
    public static final h INSTANCE;
    public static final PluginGeneratedSerialDescriptor a;

    static {
        h h0 = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        h.INSTANCE = h0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.domain.base.CafeError.ApiError", h0, 3);
        pluginGeneratedSerialDescriptor0.addElement("code", false);
        pluginGeneratedSerialDescriptor0.addElement("message", false);
        pluginGeneratedSerialDescriptor0.addElement("messageParam", true);
        h.a = pluginGeneratedSerialDescriptor0;
        h.$stable = 8;
    }

    @Override  // kotlinx.serialization.internal.H
    public final b[] childSerializers() {
        l[] arr_l = j.access$get$childSerializers$cp();
        return new b[]{a.getNullable(S.INSTANCE), a.getNullable(I0.INSTANCE), a.getNullable(((b)arr_l[2].getValue()))};
    }

    @Override  // kotlinx.serialization.internal.H
    public Object deserialize(J8.j j0) {
        return this.deserialize(j0);
    }

    public final j deserialize(J8.j j0) {
        String s1;
        int v;
        Integer integer2;
        Map map0;
        A.checkNotNullParameter(j0, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = h.a;
        f f0 = j0.beginStructure(pluginGeneratedSerialDescriptor0);
        l[] arr_l = j.access$get$childSerializers$cp();
        Integer integer0 = null;
        if(f0.decodeSequentially()) {
            Integer integer1 = (Integer)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 0, S.INSTANCE, null);
            String s = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 1, I0.INSTANCE, null);
            map0 = (Map)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
            integer2 = integer1;
            v = 7;
            s1 = s;
        }
        else {
            int v1 = 0;
            String s2 = null;
            Map map1 = null;
            boolean z = true;
            while(z) {
                int v2 = f0.decodeElementIndex(pluginGeneratedSerialDescriptor0);
                switch(v2) {
                    case -1: {
                        z = false;
                        break;
                    }
                    case 0: {
                        integer0 = (Integer)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 0, S.INSTANCE, integer0);
                        v1 |= 1;
                        break;
                    }
                    case 1: {
                        s2 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 1, I0.INSTANCE, s2);
                        v1 |= 2;
                        break;
                    }
                    case 2: {
                        map1 = (Map)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), map1);
                        v1 |= 4;
                        break;
                    }
                    default: {
                        throw new UnknownFieldException(v2);
                    }
                }
            }
            v = v1;
            integer2 = integer0;
            s1 = s2;
            map0 = map1;
        }
        f0.endStructure(pluginGeneratedSerialDescriptor0);
        return new j(v, integer2, s1, map0, null);
    }

    @Override  // kotlinx.serialization.internal.H
    public final r getDescriptor() {
        return h.a;
    }

    @Override  // kotlinx.serialization.internal.H
    public void serialize(J8.l l0, Object object0) {
        this.serialize(l0, ((j)object0));
    }

    public final void serialize(J8.l l0, j j0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(j0, "value");
        J8.h h0 = l0.beginStructure(h.a);
        j.write$Self$app_prodRelease(j0, h0, h.a);
        h0.endStructure(h.a);
    }

    @Override  // kotlinx.serialization.internal.H
    public b[] typeParametersSerializers() {
        return G.typeParametersSerializers(this);
    }
}

