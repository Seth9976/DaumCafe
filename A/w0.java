package a;

import U7.l;
import U7.p;
import a2.b;
import androidx.compose.foundation.layout.C;
import androidx.compose.runtime.o;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.preview.PreviewAnimator;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class w0 extends Lambda implements p {
    public final KandinskyActivity a;
    public final C b;
    public final b c;
    public final l d;
    public final PreviewAnimator e;
    public final int f;

    public w0(KandinskyActivity kandinskyActivity0, C c0, b b0, l l0, PreviewAnimator previewAnimator0, int v) {
        this.a = kandinskyActivity0;
        this.b = c0;
        this.c = b0;
        this.d = l0;
        this.e = previewAnimator0;
        this.f = v;
        super(2);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Number)object1).intValue();
        KandinskyActivity.a(this.a, this.b, this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
        return L.INSTANCE;
    }
}

