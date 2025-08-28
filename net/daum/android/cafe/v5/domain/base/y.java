package net.daum.android.cafe.v5.domain.base;

import I8.a;
import J8.f;
import J8.h;
import J8.j;
import java.util.List;
import kotlin.l;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import net.daum.android.cafe.v5.data.model.OcafeProfileDTO..serializer;
import net.daum.android.cafe.v5.data.model.OcafeProfileDTO;

public final class y implements H {
    public static final int $stable;
    public static final y INSTANCE;
    public static final PluginGeneratedSerialDescriptor a;

    static {
        y y0 = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
        y.INSTANCE = y0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.domain.base.CafeError.ResponseParam", y0, 3);
        pluginGeneratedSerialDescriptor0.addElement("blackImages", true);
        pluginGeneratedSerialDescriptor0.addElement("redirectUrl", true);
        pluginGeneratedSerialDescriptor0.addElement("profile", true);
        y.a = pluginGeneratedSerialDescriptor0;
        y.$stable = 8;
    }

    @Override  // kotlinx.serialization.internal.H
    public final b[] childSerializers() {
        return new b[]{A.d[0].getValue(), I0.INSTANCE, a.getNullable(.serializer.INSTANCE)};
    }

    @Override  // kotlinx.serialization.internal.H
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public final A deserialize(j j0) {
        int v;
        OcafeProfileDTO ocafeProfileDTO0;
        String s;
        List list1;
        kotlin.jvm.internal.A.checkNotNullParameter(j0, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = y.a;
        f f0 = j0.beginStructure(pluginGeneratedSerialDescriptor0);
        l[] arr_l = A.d;
        List list0 = null;
        if(f0.decodeSequentially()) {
            list1 = (List)f0.decodeSerializableElement(pluginGeneratedSerialDescriptor0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
            s = f0.decodeStringElement(pluginGeneratedSerialDescriptor0, 1);
            ocafeProfileDTO0 = (OcafeProfileDTO)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 2, .serializer.INSTANCE, null);
            v = 7;
        }
        else {
            int v1 = 0;
            String s1 = null;
            OcafeProfileDTO ocafeProfileDTO1 = null;
            boolean z = true;
            while(z) {
                int v2 = f0.decodeElementIndex(pluginGeneratedSerialDescriptor0);
                switch(v2) {
                    case -1: {
                        z = false;
                        break;
                    }
                    case 0: {
                        list0 = (List)f0.decodeSerializableElement(pluginGeneratedSerialDescriptor0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list0);
                        v1 |= 1;
                        break;
                    }
                    case 1: {
                        s1 = f0.decodeStringElement(pluginGeneratedSerialDescriptor0, 1);
                        v1 |= 2;
                        break;
                    }
                    case 2: {
                        ocafeProfileDTO1 = (OcafeProfileDTO)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 2, .serializer.INSTANCE, ocafeProfileDTO1);
                        v1 |= 4;
                        break;
                    }
                    default: {
                        throw new UnknownFieldException(v2);
                    }
                }
            }
            v = v1;
            list1 = list0;
            s = s1;
            ocafeProfileDTO0 = ocafeProfileDTO1;
        }
        f0.endStructure(pluginGeneratedSerialDescriptor0);
        return new A(v, list1, s, ocafeProfileDTO0, null);
    }

    @Override  // kotlinx.serialization.internal.H
    public final r getDescriptor() {
        return y.a;
    }

    @Override  // kotlinx.serialization.internal.H
    public void serialize(J8.l l0, Object object0) {
        this.serialize(l0, ((A)object0));
    }

    public final void serialize(J8.l l0, A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "encoder");
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "value");
        h h0 = l0.beginStructure(y.a);
        A.write$Self$app_prodRelease(a0, h0, y.a);
        h0.endStructure(y.a);
    }

    @Override  // kotlinx.serialization.internal.H
    public b[] typeParametersSerializers() {
        return G.typeParametersSerializers(this);
    }
}

