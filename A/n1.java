package a;

import U7.l;
import a2.b;
import b.s;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class n1 extends Lambda implements l {
    public final b a;
    public final l b;

    public n1(b b0, l l0) {
        this.a = b0;
        this.b = l0;
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((List)object0), "indexList");
        l l0 = this.b;
        b b0 = this.a;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(((List)object0), 10));
        for(Object object1: ((List)object0)) {
            arrayList0.add(((KDPhoto)l0.invoke(b0.f.get(((Number)object1).intValue()))));
        }
        this.a.j.invoke(arrayList0);
        this.a.k.invoke(s.d);
        return L.INSTANCE;
    }
}

