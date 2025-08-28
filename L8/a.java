package l8;

import Z7.q;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.A0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a {
    public a(s s0) {
        super();
    }

    public final b readFrom(InputStream inputStream0) {
        A.checkNotNullParameter(inputStream0, "stream");
        DataInputStream dataInputStream0 = new DataInputStream(inputStream0);
        q q0 = new q(1, dataInputStream0.readInt());
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(q0, 10));
        Iterator iterator0 = q0.iterator();
        while(iterator0.hasNext()) {
            ((A0)iterator0).nextInt();
            arrayList0.add(dataInputStream0.readInt());
        }
        int[] arr_v = s0.toIntArray(arrayList0);
        return new b(Arrays.copyOf(arr_v, arr_v.length));
    }
}

