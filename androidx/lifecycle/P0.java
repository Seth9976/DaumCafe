package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class p0 {
    public p0(s s0) {
        super();
    }

    public final r0 createHandle(Bundle bundle0, Bundle bundle1) {
        if(bundle0 == null) {
            if(bundle1 == null) {
                return new r0();
            }
            HashMap hashMap0 = new HashMap();
            for(Object object0: bundle1.keySet()) {
                A.checkNotNullExpressionValue(((String)object0), "key");
                hashMap0.put(((String)object0), bundle1.get(((String)object0)));
            }
            return new r0(hashMap0);
        }
        ClassLoader classLoader0 = r0.class.getClassLoader();
        A.checkNotNull(classLoader0);
        bundle0.setClassLoader(classLoader0);
        ArrayList arrayList0 = bundle0.getParcelableArrayList("keys");
        ArrayList arrayList1 = bundle0.getParcelableArrayList("values");
        if(arrayList0 == null || arrayList1 == null || arrayList0.size() != arrayList1.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object1 = arrayList0.get(v1);
            A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap0.put(((String)object1), arrayList1.get(v1));
        }
        return new r0(linkedHashMap0);
    }

    public final boolean validateValue(Object object0) {
        if(object0 == null) {
            return true;
        }
        Class[] arr_class = r0.access$getACCEPTABLE_CLASSES$cp();
        for(int v = 0; v < arr_class.length; ++v) {
            Class class0 = arr_class[v];
            A.checkNotNull(class0);
            if(class0.isInstance(object0)) {
                return true;
            }
        }
        return false;
    }
}

