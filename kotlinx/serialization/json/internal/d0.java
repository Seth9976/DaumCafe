package kotlinx.serialization.json.internal;

import U7.a;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.B;
import kotlinx.serialization.descriptors.C;
import kotlinx.serialization.descriptors.b;
import kotlinx.serialization.descriptors.p;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.x;
import kotlinx.serialization.descriptors.y;
import kotlinx.serialization.descriptors.z;
import kotlinx.serialization.modules.f;

public abstract class d0 {
    public static final r carrierDescriptor(r r0, f f0) {
        A.checkNotNullParameter(r0, "<this>");
        A.checkNotNullParameter(f0, "module");
        if(A.areEqual(r0.getKind(), x.INSTANCE)) {
            r r1 = b.getContextualDescriptor(f0, r0);
            if(r1 != null) {
                r r2 = d0.carrierDescriptor(r1, f0);
                return r2 == null ? r0 : r2;
            }
            return r0;
        }
        return r0.isInline() ? d0.carrierDescriptor(r0.getElementDescriptor(0), f0) : r0;
    }

    public static final Object selectMapMode(kotlinx.serialization.json.b b0, r r0, a a0, a a1) {
        A.checkNotNullParameter(b0, "<this>");
        A.checkNotNullParameter(r0, "mapDescriptor");
        A.checkNotNullParameter(a0, "ifMap");
        A.checkNotNullParameter(a1, "ifList");
        r r1 = d0.carrierDescriptor(r0.getElementDescriptor(0), b0.getSerializersModule());
        z z0 = r1.getKind();
        if(!(z0 instanceof p) && !A.areEqual(z0, y.INSTANCE)) {
            if(!b0.getConfiguration().getAllowStructuredMapKeys()) {
                throw w.InvalidKeyKindException(r1);
            }
            return a1.invoke();
        }
        return a0.invoke();
    }

    public static final WriteMode switchMode(kotlinx.serialization.json.b b0, r r0) {
        A.checkNotNullParameter(b0, "<this>");
        A.checkNotNullParameter(r0, "desc");
        z z0 = r0.getKind();
        if(z0 instanceof kotlinx.serialization.descriptors.f) {
            return WriteMode.POLY_OBJ;
        }
        if(A.areEqual(z0, B.INSTANCE)) {
            return WriteMode.LIST;
        }
        if(A.areEqual(z0, C.INSTANCE)) {
            r r1 = d0.carrierDescriptor(r0.getElementDescriptor(0), b0.getSerializersModule());
            z z1 = r1.getKind();
            if(!(z1 instanceof p) && !A.areEqual(z1, y.INSTANCE)) {
                if(!b0.getConfiguration().getAllowStructuredMapKeys()) {
                    throw w.InvalidKeyKindException(r1);
                }
                return WriteMode.LIST;
            }
            return WriteMode.MAP;
        }
        return WriteMode.OBJ;
    }
}

