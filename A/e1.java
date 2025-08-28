package a;

import U7.p;
import com.kakao.kandinsky.preview.PreviewAnimator;
import kotlin.L;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class e1 extends Lambda implements p {
    public final V a;
    public final PreviewAnimator b;

    public e1(V v0, PreviewAnimator previewAnimator0) {
        this.a = v0;
        this.b = previewAnimator0;
        super(2);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        d1 d10 = new d1(this.b, ((Number)object0).intValue(), ((Number)object1).intValue(), null);
        l.launch$default(this.a, null, null, d10, 3, null);
        return L.INSTANCE;
    }
}

