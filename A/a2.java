package a;

import U7.l;
import a2.p;
import com.kakao.kandinsky.b;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class a2 extends Lambda implements l {
    public final b a;

    public a2(b b0) {
        this.a = b0;
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((KDPhoto)object0), "it");
        p p0 = new p(((KDPhoto)object0));
        this.a.sendIntent(p0);
        return L.INSTANCE;
    }
}

