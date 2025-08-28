package kotlin.reflect.jvm.internal;

import U7.a;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.load.java.h;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import m8.g;
import m8.l;
import o8.d;
import o8.n;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002 \u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/lang/reflect/Field;", "V", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class KPropertyImpl._javaField.1 extends Lambda implements a {
    public KPropertyImpl._javaField.1(H h0) {
        H.this = h0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final Field invoke() {
        Class class0;
        h0 h00 = H.this.getDescriptor();
        r r0 = U.INSTANCE.mapPropertySignature(h00);
        if(r0 instanceof p) {
            h0 h01 = ((p)r0).getDescriptor();
            ProtoBuf.Property protoBuf$Property0 = ((p)r0).getProto();
            g g0 = ((p)r0).getNameResolver();
            l l0 = ((p)r0).getTypeTable();
            d d0 = n.getJvmFieldSignature$default(n.INSTANCE, protoBuf$Property0, g0, l0, false, 8, null);
            if(d0 != null) {
                H h0 = H.this;
                if(h.isPropertyWithBackingFieldInOuterClass(h01) || n.isMovedFromInterfaceCompanion(((p)r0).getProto())) {
                    class0 = h0.getContainer().getJClass().getEnclosingClass();
                }
                else {
                    m m0 = h01.getContainingDeclaration();
                    class0 = m0 instanceof f ? Z.toJavaClass(((f)m0)) : h0.getContainer().getJClass();
                }
                if(class0 != null) {
                    try {
                        return class0.getDeclaredField(d0.getName());
                    }
                    catch(NoSuchFieldException unused_ex) {
                    }
                }
            }
        }
        else {
            if(r0 instanceof kotlin.reflect.jvm.internal.n) {
                return ((kotlin.reflect.jvm.internal.n)r0).getField();
            }
            if(!(r0 instanceof o) && !(r0 instanceof q)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return null;
    }
}

