package t7;

import I8.a;
import J8.f;
import J8.h;
import J8.j;
import J8.l;
import com.kakao.kandinsky.history.KPhotoKey;
import kotlin.jvm.internal.A;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d0;

public final class o implements H {
    public static final o a;
    public static final PluginGeneratedSerialDescriptor b;

    static {
        o o0 = new o();
        o.a = o0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.history.KPhotoKey", o0, 2);
        pluginGeneratedSerialDescriptor0.addElement("uri", false);
        pluginGeneratedSerialDescriptor0.addElement("id", false);
        o.b = pluginGeneratedSerialDescriptor0;
    }

    public o() {
        super();
    }

    @Override  // kotlinx.serialization.internal.H
    public final b[] childSerializers() {
        b b0 = a.getNullable(d0.INSTANCE);
        return new b[]{I0.INSTANCE, b0};
    }

    @Override  // kotlinx.serialization.internal.H
    public final Object deserialize(j j0) {
        int v;
        Long long0;
        String s;
        A.checkNotNullParameter(j0, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = o.b;
        f f0 = j0.beginStructure(pluginGeneratedSerialDescriptor0);
        if(f0.decodeSequentially()) {
            s = f0.decodeStringElement(pluginGeneratedSerialDescriptor0, 0);
            long0 = (Long)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 1, d0.INSTANCE, null);
            v = 3;
        }
        else {
            int v1 = 0;
            s = null;
            Long long1 = null;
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
                        long1 = (Long)f0.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor0, 1, d0.INSTANCE, long1);
                        v1 |= 2;
                        break;
                    }
                    default: {
                        throw new UnknownFieldException(v2);
                    }
                }
            }
            long0 = long1;
            v = v1;
        }
        f0.endStructure(pluginGeneratedSerialDescriptor0);
        return new KPhotoKey(v, s, long0, null);
    }

    @Override  // kotlinx.serialization.internal.H
    public final r getDescriptor() {
        return o.b;
    }

    @Override  // kotlinx.serialization.internal.H
    public final void serialize(l l0, Object object0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(((KPhotoKey)object0), "value");
        h h0 = l0.beginStructure(o.b);
        KPhotoKey.write$Self$kandinsky_release(((KPhotoKey)object0), h0, o.b);
        h0.endStructure(o.b);
    }

    @Override  // kotlinx.serialization.internal.H
    public final b[] typeParametersSerializers() {
        return G.typeParametersSerializers(this);
    }
}

