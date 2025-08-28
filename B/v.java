package b;

import U7.l;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class v extends Lambda implements l {
    public static final v a;

    static {
        v.a = new v();
    }

    public v() {
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((KDPhoto)object0), "it");
        return L.INSTANCE;
    }
}

