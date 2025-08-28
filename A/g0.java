package a;

import U7.l;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class g0 extends Lambda implements l {
    public static final g0 a;

    static {
        g0.a = new g0();
    }

    public g0() {
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((KDPhoto)object0), "it");
        return ((KDPhoto)object0).getOriginalUri();
    }
}

