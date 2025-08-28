package a;

import U7.l;
import U7.p;
import a2.b;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class j1 extends Lambda implements p {
    public final KandinskyActivity a;
    public final l b;
    public final b c;

    public j1(KandinskyActivity kandinskyActivity0, l l0, b b0) {
        this.a = kandinskyActivity0;
        this.b = l0;
        this.c = b0;
        super(2);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        A.checkNotNullParameter(((KDPhoto)object0), "base");
        A.checkNotNullParameter(((String)object1), "selectState");
        this.a.k = (String)object1;
        i1 i10 = new i1(((KDPhoto)object0));
        KandinskyActivity.a(this.b, this.c, i10);
        return L.INSTANCE;
    }
}

