package net.daum.android.cafe.external.tiara;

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

public final class d implements H {
    public static final int $stable;
    public static final d INSTANCE;
    public static final PluginGeneratedSerialDescriptor a;

    static {
        d d0 = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        d.INSTANCE = d0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.external.tiara.InputTxt", d0, 2);
        pluginGeneratedSerialDescriptor0.addElement("title", false);
        pluginGeneratedSerialDescriptor0.addElement("body", false);
        d.a = pluginGeneratedSerialDescriptor0;
        d.$stable = 8;
    }

    @Override  // kotlinx.serialization.internal.H
    public final b[] childSerializers() {
        return new b[]{I0.INSTANCE, I0.INSTANCE};
    }

    @Override  // kotlinx.serialization.internal.H
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public final f deserialize(j j0) {
        int v;
        String s1;
        String s;
        A.checkNotNullParameter(j0, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = d.a;
        J8.f f0 = j0.beginStructure(pluginGeneratedSerialDescriptor0);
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
        return new f(v, s, s1, null);
    }

    @Override  // kotlinx.serialization.internal.H
    public final r getDescriptor() {
        return d.a;
    }

    @Override  // kotlinx.serialization.internal.H
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((f)object0));
    }

    public final void serialize(l l0, f f0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(f0, "value");
        h h0 = l0.beginStructure(d.a);
        f.write$Self$app_prodRelease(f0, h0, d.a);
        h0.endStructure(d.a);
    }

    @Override  // kotlinx.serialization.internal.H
    public b[] typeParametersSerializers() {
        return G.typeParametersSerializers(this);
    }
}

