package net.daum.android.cafe.external.tiara;

import J8.h;
import J8.j;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.a;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

public final class v implements H {
    public static final int $stable;
    public static final v INSTANCE;
    public static final PluginGeneratedSerialDescriptor a;

    static {
        v v0 = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
        v.INSTANCE = v0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.external.tiara.ToSomePlaceInfo", v0, 2);
        pluginGeneratedSerialDescriptor0.addElement("rec_list", false);
        pluginGeneratedSerialDescriptor0.addElement("input_txt", false);
        v.a = pluginGeneratedSerialDescriptor0;
        v.$stable = 8;
    }

    @Override  // kotlinx.serialization.internal.H
    public final b[] childSerializers() {
        return new b[]{x.access$get$childSerializers$cp()[0].getValue(), d.INSTANCE};
    }

    @Override  // kotlinx.serialization.internal.H
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public final x deserialize(j j0) {
        int v;
        f f1;
        List list0;
        A.checkNotNullParameter(j0, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = v.a;
        J8.f f0 = j0.beginStructure(pluginGeneratedSerialDescriptor0);
        l[] arr_l = x.access$get$childSerializers$cp();
        if(f0.decodeSequentially()) {
            list0 = (List)f0.decodeSerializableElement(pluginGeneratedSerialDescriptor0, 0, ((a)arr_l[0].getValue()), null);
            f1 = (f)f0.decodeSerializableElement(pluginGeneratedSerialDescriptor0, 1, d.INSTANCE, null);
            v = 3;
        }
        else {
            int v1 = 0;
            List list1 = null;
            f f2 = null;
            boolean z = true;
            while(z) {
                int v2 = f0.decodeElementIndex(pluginGeneratedSerialDescriptor0);
                switch(v2) {
                    case -1: {
                        z = false;
                        break;
                    }
                    case 0: {
                        list1 = (List)f0.decodeSerializableElement(pluginGeneratedSerialDescriptor0, 0, ((a)arr_l[0].getValue()), list1);
                        v1 |= 1;
                        break;
                    }
                    case 1: {
                        f2 = (f)f0.decodeSerializableElement(pluginGeneratedSerialDescriptor0, 1, d.INSTANCE, f2);
                        v1 |= 2;
                        break;
                    }
                    default: {
                        throw new UnknownFieldException(v2);
                    }
                }
            }
            list0 = list1;
            f1 = f2;
            v = v1;
        }
        f0.endStructure(pluginGeneratedSerialDescriptor0);
        return new x(v, list0, f1, null);
    }

    @Override  // kotlinx.serialization.internal.H
    public final r getDescriptor() {
        return v.a;
    }

    @Override  // kotlinx.serialization.internal.H
    public void serialize(J8.l l0, Object object0) {
        this.serialize(l0, ((x)object0));
    }

    public final void serialize(J8.l l0, x x0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(x0, "value");
        h h0 = l0.beginStructure(v.a);
        x.write$Self$app_prodRelease(x0, h0, v.a);
        h0.endStructure(v.a);
    }

    @Override  // kotlinx.serialization.internal.H
    public b[] typeParametersSerializers() {
        return G.typeParametersSerializers(this);
    }
}

