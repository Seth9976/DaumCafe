package kotlin.reflect.jvm.internal;

import androidx.compose.ui.contentcapture.a;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.load.java.E;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.f;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k;
import m8.g;
import m8.j;
import m8.l;
import o8.d;
import o8.n;

public final class p extends r {
    public final h0 a;
    public final ProtoBuf.Property b;
    public final JvmProtoBuf.JvmPropertySignature c;
    public final g d;
    public final l e;
    public final String f;

    public p(h0 h00, ProtoBuf.Property protoBuf$Property0, JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature0, g g0, l l0) {
        A.checkNotNullParameter(h00, "descriptor");
        String s3;
        String s2;
        String s;
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        A.checkNotNullParameter(jvmProtoBuf$JvmPropertySignature0, "signature");
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(l0, "typeTable");
        super(null);
        this.a = h00;
        this.b = protoBuf$Property0;
        this.c = jvmProtoBuf$JvmPropertySignature0;
        this.d = g0;
        this.e = l0;
        if(jvmProtoBuf$JvmPropertySignature0.hasGetter()) {
            s = g0.getString(jvmProtoBuf$JvmPropertySignature0.getGetter().getName()) + g0.getString(jvmProtoBuf$JvmPropertySignature0.getGetter().getDesc());
        }
        else {
            d d0 = n.getJvmFieldSignature$default(n.INSTANCE, protoBuf$Property0, g0, l0, false, 8, null);
            if(d0 == null) {
                throw new KotlinReflectionInternalError("No field signature for property: " + h00);
            }
            String s1 = d0.component2();
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append(E.getterName(d0.component1()));
            m m0 = h00.getContainingDeclaration();
            A.checkNotNullExpressionValue(m0, "descriptor.containingDeclaration");
            if(A.areEqual(h00.getVisibility(), F.INTERNAL) && m0 instanceof DeserializedClassDescriptor) {
                A.checkNotNullExpressionValue(n8.n.classModuleName, "classModuleName");
                Integer integer0 = (Integer)j.getExtensionOrNull(((DeserializedClassDescriptor)m0).getClassProto(), n8.n.classModuleName);
                if(integer0 == null) {
                    s2 = "main";
                }
                else {
                    s2 = g0.getString(integer0.intValue());
                    if(s2 == null) {
                        s2 = "main";
                    }
                }
                s3 = "$" + kotlin.reflect.jvm.internal.impl.name.j.sanitizeAsJavaIdentifier(s2);
            }
            else if(!A.areEqual(h00.getVisibility(), F.PRIVATE) || !(m0 instanceof Z)) {
                s3 = "";
            }
            else {
                A.checkNotNull(h00, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
                f f0 = ((k)h00).getContainerSource();
                s3 = !(f0 instanceof kotlin.reflect.jvm.internal.impl.load.kotlin.A) || ((kotlin.reflect.jvm.internal.impl.load.kotlin.A)f0).getFacadeClassName() == null ? "" : "$" + ((kotlin.reflect.jvm.internal.impl.load.kotlin.A)f0).getSimpleName().asString();
            }
            s = a.s(stringBuilder0, s3, "()", s1);
        }
        this.f = s;
    }

    @Override  // kotlin.reflect.jvm.internal.r
    public String asString() {
        return this.f;
    }

    public final h0 getDescriptor() {
        return this.a;
    }

    public final g getNameResolver() {
        return this.d;
    }

    public final ProtoBuf.Property getProto() {
        return this.b;
    }

    public final JvmProtoBuf.JvmPropertySignature getSignature() {
        return this.c;
    }

    public final l getTypeTable() {
        return this.e;
    }
}

