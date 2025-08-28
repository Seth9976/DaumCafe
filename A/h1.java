package a;

import U7.l;
import com.kakao.kandinsky.preview.PreviewAnimator;
import kotlin.L;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class h1 extends FunctionReferenceImpl implements l {
    public h1(Object object0) {
        super(1, object0, PreviewAnimator.class, "enable", "enable(Z)V", 0);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        ((PreviewAnimator)this.receiver).enable(((Boolean)object0).booleanValue());
        return L.INSTANCE;
    }
}

