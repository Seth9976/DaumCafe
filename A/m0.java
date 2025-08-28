package a;

import U7.a;
import android.graphics.Matrix;
import com.kakao.kandinsky.preview.PreviewAnimator;
import com.kakao.kandinsky.preview.PreviewGestureController;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class m0 extends Lambda implements a {
    public final PreviewGestureController a;
    public final PreviewAnimator b;

    public m0(PreviewGestureController previewGestureController0, PreviewAnimator previewAnimator0) {
        this.a = previewGestureController0;
        this.b = previewAnimator0;
        super(0);
    }

    @Override  // U7.a
    public final Object invoke() {
        this.a.resetGesture();
        Matrix matrix0 = this.a.getGestureMatrix();
        this.b.updateGestureMatrix(matrix0, true);
        return L.INSTANCE;
    }
}

