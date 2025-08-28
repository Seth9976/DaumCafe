package net.daum.android.cafe.v5.domain.base;

import J8.f;
import J8.h;
import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

public final class u implements H {
    public static final int $stable;
    public static final u INSTANCE;
    public static final PluginGeneratedSerialDescriptor a;

    static {
        u u0 = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
        u.INSTANCE = u0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.domain.base.CafeError.ExposedException", u0, 2);
        pluginGeneratedSerialDescriptor0.addElement("message", false);
        pluginGeneratedSerialDescriptor0.addElement("stackTrace", false);
        u.a = pluginGeneratedSerialDescriptor0;
        u.$stable = 8;
    }

    @Override  // kotlinx.serialization.internal.H
    public final b[] childSerializers() {
        return new b[]{I0.INSTANCE, I0.INSTANCE};
    }

    @Override  // kotlinx.serialization.internal.H
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public final w deserialize(j j0) {
        int v;
        String s1;
        String s;
        A.checkNotNullParameter(j0, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = u.a;
        f f0 = j0.beginStructure(pluginGeneratedSerialDescriptor0);
        if(f0.decodeSequentially()) {
            s = f0.decodeStringElement(pluginGeneratedSerialDescriptor0, 0);
            s1 = f0.decodeStringElement(pluginGeneratedSerialDescriptor0, 1);
            v = 3;
        }
        else {
            int v1 = 0;
            s = null;
            String s2 = null;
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
                        s2 = f0.decodeStringElement(pluginGeneratedSerialDescriptor0, 1);
                        v1 |= 2;
                        break;
                    }
                    default: {
                        throw new UnknownFieldException(v2);
                    }
                }
            }
            s1 = s2;
            v = v1;
        }
        f0.endStructure(pluginGeneratedSerialDescriptor0);
        return new w(v, s, s1, null);
    }

    @Override  // kotlinx.serialization.internal.H
    public final r getDescriptor() {
        return u.a;
    }

    @Override  // kotlinx.serialization.internal.H
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((w)object0));
    }

    public final void serialize(l l0, w w0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(w0, "value");
        h h0 = l0.beginStructure(u.a);
        w.write$Self$app_prodRelease(w0, h0, u.a);
        h0.endStructure(u.a);
    }

    @Override  // kotlinx.serialization.internal.H
    public b[] typeParametersSerializers() {
        return G.typeParametersSerializers(this);
    }
}

