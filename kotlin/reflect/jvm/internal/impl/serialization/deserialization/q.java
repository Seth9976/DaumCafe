package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.f;
import kotlin.reflect.jvm.internal.impl.storage.E;
import m8.b;
import m8.g;
import m8.l;
import m8.o;

public final class q {
    public final n a;
    public final g b;
    public final m c;
    public final l d;
    public final m8.n e;
    public final b f;
    public final f g;
    public final TypeDeserializer h;
    public final MemberDeserializer i;

    public q(n n0, g g0, m m0, l l0, m8.n n1, b b0, f f0, TypeDeserializer typeDeserializer0, List list0) {
        A.checkNotNullParameter(n0, "components");
        String s1;
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(m0, "containingDeclaration");
        A.checkNotNullParameter(l0, "typeTable");
        A.checkNotNullParameter(n1, "versionRequirementTable");
        A.checkNotNullParameter(b0, "metadataVersion");
        A.checkNotNullParameter(list0, "typeParameters");
        super();
        this.a = n0;
        this.b = g0;
        this.c = m0;
        this.d = l0;
        this.e = n1;
        this.f = b0;
        this.g = f0;
        String s = "Deserializer for \"" + m0.getName() + '\"';
        if(f0 == null) {
            s1 = "[container not found]";
        }
        else {
            s1 = f0.getPresentableString();
            if(s1 == null) {
                s1 = "[container not found]";
            }
        }
        this.h = new TypeDeserializer(this, typeDeserializer0, list0, s, s1);
        this.i = new MemberDeserializer(this);
    }

    public final q childContext(m m0, List list0, g g0, l l0, m8.n n0, b b0) {
        A.checkNotNullParameter(m0, "descriptor");
        A.checkNotNullParameter(list0, "typeParameterProtos");
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(l0, "typeTable");
        A.checkNotNullParameter(n0, "versionRequirementTable");
        A.checkNotNullParameter(b0, "metadataVersion");
        return o.isVersionRequirementTableWrittenCorrectly(b0) ? new q(this.a, g0, m0, l0, n0, b0, this.g, this.h, list0) : new q(this.a, g0, m0, l0, this.e, b0, this.g, this.h, list0);
    }

    public static q childContext$default(q q0, m m0, List list0, g g0, l l0, m8.n n0, b b0, int v, Object object0) {
        if((v & 4) != 0) {
            g0 = q0.b;
        }
        if((v & 8) != 0) {
            l0 = q0.d;
        }
        if((v & 16) != 0) {
            n0 = q0.e;
        }
        if((v & 0x20) != 0) {
            b0 = q0.f;
        }
        return q0.childContext(m0, list0, g0, l0, n0, b0);
    }

    public final n getComponents() {
        return this.a;
    }

    public final f getContainerSource() {
        return this.g;
    }

    public final m getContainingDeclaration() {
        return this.c;
    }

    public final MemberDeserializer getMemberDeserializer() {
        return this.i;
    }

    public final g getNameResolver() {
        return this.b;
    }

    public final E getStorageManager() {
        return this.a.getStorageManager();
    }

    public final TypeDeserializer getTypeDeserializer() {
        return this.h;
    }

    public final l getTypeTable() {
        return this.d;
    }

    public final m8.n getVersionRequirementTable() {
        return this.e;
    }
}

