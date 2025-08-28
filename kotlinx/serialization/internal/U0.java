package kotlinx.serialization.internal;

import U7.l;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.w;
import kotlinx.serialization.descriptors.z;

public abstract class u0 {
    public static final boolean equalsImpl(r r0, Object object0, l l0) {
        A.checkNotNullParameter(r0, "<this>");
        A.checkNotNullParameter(l0, "typeParamsAreEqual");
        if(r0 == object0) {
            return true;
        }
        A.reifiedOperationMarker(3, "SD");
        if(!(object0 instanceof r)) {
            return false;
        }
        if(!A.areEqual(r0.getSerialName(), ((r)object0).getSerialName())) {
            return false;
        }
        if(!((Boolean)l0.invoke(object0)).booleanValue()) {
            return false;
        }
        if(r0.getElementsCount() != ((r)object0).getElementsCount()) {
            return false;
        }
        int v = r0.getElementsCount();
        for(int v1 = 0; v1 < v; ++v1) {
            if(!A.areEqual(r0.getElementDescriptor(v1).getSerialName(), ((r)object0).getElementDescriptor(v1).getSerialName())) {
                return false;
            }
            if(!A.areEqual(r0.getElementDescriptor(v1).getKind(), ((r)object0).getElementDescriptor(v1).getKind())) {
                return false;
            }
        }
        return true;
    }

    public static final int hashCodeImpl(r r0, r[] arr_r) {
        A.checkNotNullParameter(r0, "<this>");
        A.checkNotNullParameter(arr_r, "typeParams");
        int v = r0.getSerialName().hashCode();
        int v1 = Arrays.hashCode(arr_r);
        Iterable iterable0 = w.getElementDescriptors(r0);
        Iterator iterator0 = iterable0.iterator();
        int v2 = 1;
        int v3;
        for(v3 = 1; true; v3 = v3 * 0x1F + v4) {
            int v4 = 0;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            String s = ((r)object0).getSerialName();
            if(s != null) {
                v4 = s.hashCode();
            }
        }
        for(Object object1: iterable0) {
            z z0 = ((r)object1).getKind();
            v2 = v2 * 0x1F + (z0 == null ? 0 : z0.hashCode());
        }
        return ((v * 0x1F + v1) * 0x1F + v3) * 0x1F + v2;
    }
}

