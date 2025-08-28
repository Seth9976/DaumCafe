package net.daum.android.cafe.activity.write.article;

import U7.v;
import kotlin.L;
import kotlin.jvm.internal.Ref.ObjectRef;
import wb.b;

public final class r implements v {
    public final Ref.ObjectRef b;
    public final CafeWriteArticleActivity c;

    public r(Ref.ObjectRef ref$ObjectRef0, CafeWriteArticleActivity cafeWriteArticleActivity0) {
        super();
        this.b = ref$ObjectRef0;
        this.c = cafeWriteArticleActivity0;
    }

    @Override  // U7.v
    public final Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        ((Integer)object0).intValue();
        ((Integer)object1).intValue();
        ((Integer)object2).intValue();
        int v = (int)(((Integer)object3));
        ((Integer)object4).intValue();
        ((Integer)object5).intValue();
        ((Integer)object6).intValue();
        int v1 = (int)(((Integer)object7));
        int v2 = v1 < v ? 1 : 0;
        if((v >= v1 ? 0 : 1) != v2 && v2 == 0) {
            b b0 = (b)this.b.element;
            if(b0 != null) {
                b0.dismiss();
            }
            this.c.o(false);
        }
        return L.INSTANCE;
    }
}

