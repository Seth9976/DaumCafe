package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.A;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.descriptors.r;

public abstract class t0 {
    public static final void throwArrayMissingFieldException(int[] arr_v, int[] arr_v1, r r0) {
        A.checkNotNullParameter(arr_v, "seenArray");
        A.checkNotNullParameter(arr_v1, "goldenMaskArray");
        A.checkNotNullParameter(r0, "descriptor");
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < arr_v1.length; ++v) {
            int v1 = arr_v1[v] & ~arr_v[v];
            if(v1 != 0) {
                for(int v2 = 0; v2 < 0x20; ++v2) {
                    if((v1 & 1) != 0) {
                        arrayList0.add(r0.getElementName(v * 0x20 + v2));
                    }
                    v1 >>>= 1;
                }
            }
        }
        throw new MissingFieldException(arrayList0, r0.getSerialName());
    }

    public static final void throwMissingFieldException(int v, int v1, r r0) {
        A.checkNotNullParameter(r0, "descriptor");
        ArrayList arrayList0 = new ArrayList();
        int v2 = ~v & v1;
        for(int v3 = 0; v3 < 0x20; ++v3) {
            if((v2 & 1) != 0) {
                arrayList0.add(r0.getElementName(v3));
            }
            v2 >>>= 1;
        }
        throw new MissingFieldException(arrayList0, r0.getSerialName());
    }
}

