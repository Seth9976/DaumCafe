package net.daum.android.cafe.external.tiara;

import I8.a;
import J8.f;
import J8.h;
import J8.j;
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

public final class k implements H {
    public static final int $stable;
    public static final k INSTANCE;
    public static final PluginGeneratedSerialDescriptor a;

    static {
        k k0 = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
        k.INSTANCE = k0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.external.tiara.TiaraEvent", k0, 8);
        pluginGeneratedSerialDescriptor0.addElement("actionType", false);
        pluginGeneratedSerialDescriptor0.addElement("section", true);
        pluginGeneratedSerialDescriptor0.addElement("sectionName", true);
        pluginGeneratedSerialDescriptor0.addElement("page", true);
        pluginGeneratedSerialDescriptor0.addElement("pageName", true);
        pluginGeneratedSerialDescriptor0.addElement("layer", true);
        pluginGeneratedSerialDescriptor0.addElement("layerName", true);
        pluginGeneratedSerialDescriptor0.addElement("customProps", true);
        k.a = pluginGeneratedSerialDescriptor0;
        k.$stable = 8;
    }

    @Override  // kotlinx.serialization.internal.H
    public final b[] childSerializers() {
        l[] arr_l = m.access$get$childSerializers$cp();
        b b0 = a.getNullable(I0.INSTANCE);
        b b1 = a.getNullable(I0.INSTANCE);
        b b2 = a.getNullable(I0.INSTANCE);
        b b3 = a.getNullable(I0.INSTANCE);
        b b4 = a.getNullable(I0.INSTANCE);
        b b5 = a.getNullable(I0.INSTANCE);
        b b6 = a.getNullable(((b)arr_l[7].getValue()));
        return new b[]{I0.INSTANCE, b0, b1, b2, b3, b4, b5, b6};
    }

    @Override  // kotlinx.serialization.internal.H
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public final m deserialize(j j0) {
        String s14;
        int v;
        String s13;
        String s12;
        String s11;
        String s10;
        String s9;
        String s8;
        Map map0;
        A.checkNotNullParameter(j0, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = k.a;
        f f0 = j0.beginStructure(pluginGeneratedSerialDescriptor0);
        l[] arr_l = m.access$get$childSerializers$cp();
        String s = null;
        if(f0.decodeSequentially()) {
            String s1 = f0.decodeStringElement(pluginGeneratedSerialDescriptor0, 0);
            String s2 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 1, I0.INSTANCE, null);
            String s3 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 2, I0.INSTANCE, null);
            String s4 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 3, I0.INSTANCE, null);
            String s5 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 4, I0.INSTANCE, null);
            String s6 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 5, I0.INSTANCE, null);
            String s7 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 6, I0.INSTANCE, null);
            map0 = (Map)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), null);
            s8 = s1;
            s9 = s7;
            s10 = s6;
            s11 = s4;
            s12 = s5;
            s13 = s3;
            v = 0xFF;
            s14 = s2;
        }
        else {
            int v1 = 0;
            Map map1 = null;
            String s15 = null;
            String s16 = null;
            String s17 = null;
            String s18 = null;
            String s19 = null;
            String s20 = null;
            boolean z = true;
            while(z) {
                int v2 = f0.decodeElementIndex(pluginGeneratedSerialDescriptor0);
                switch(v2) {
                    case -1: {
                        z = false;
                        break;
                    }
                    case 0: {
                        s = f0.decodeStringElement(pluginGeneratedSerialDescriptor0, 0);
                        v1 |= 1;
                        break;
                    }
                    case 1: {
                        s18 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 1, I0.INSTANCE, s18);
                        v1 |= 2;
                        break;
                    }
                    case 2: {
                        s19 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 2, I0.INSTANCE, s19);
                        v1 |= 4;
                        break;
                    }
                    case 3: {
                        s20 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 3, I0.INSTANCE, s20);
                        v1 |= 8;
                        break;
                    }
                    case 4: {
                        s17 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 4, I0.INSTANCE, s17);
                        v1 |= 16;
                        break;
                    }
                    case 5: {
                        s16 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 5, I0.INSTANCE, s16);
                        v1 |= 0x20;
                        break;
                    }
                    case 6: {
                        s15 = (String)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 6, I0.INSTANCE, s15);
                        v1 |= 0x40;
                        break;
                    }
                    case 7: {
                        map1 = (Map)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), map1);
                        v1 |= 0x80;
                        break;
                    }
                    default: {
                        throw new UnknownFieldException(v2);
                    }
                }
            }
            v = v1;
            map0 = map1;
            s9 = s15;
            s10 = s16;
            s12 = s17;
            s8 = s;
            s14 = s18;
            s13 = s19;
            s11 = s20;
        }
        f0.endStructure(pluginGeneratedSerialDescriptor0);
        return new m(v, s8, s14, s13, s11, s12, s10, s9, map0, null);
    }

    @Override  // kotlinx.serialization.internal.H
    public final r getDescriptor() {
        return k.a;
    }

    @Override  // kotlinx.serialization.internal.H
    public void serialize(J8.l l0, Object object0) {
        this.serialize(l0, ((m)object0));
    }

    public final void serialize(J8.l l0, m m0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(m0, "value");
        h h0 = l0.beginStructure(k.a);
        m.write$Self$app_prodRelease(m0, h0, k.a);
        h0.endStructure(k.a);
    }

    @Override  // kotlinx.serialization.internal.H
    public b[] typeParametersSerializers() {
        return G.typeParametersSerializers(this);
    }
}

