package a;

import O.i;
import U7.l;
import androidx.compose.runtime.a2;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.preview.PreviewUiState;
import d.t;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class s extends Lambda implements l {
    public final KandinskyActivity a;
    public final a2 b;
    public final a2 c;

    public s(KandinskyActivity kandinskyActivity0, a2 a20, a2 a21) {
        this.a = kandinskyActivity0;
        this.b = a20;
        this.c = a21;
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        long v = ((i)object0).unbox-impl();
        if(((PreviewUiState)this.b.getValue()).getDisplayCropRect().contains-k-4lQ0M(v) && t.a[((b.s)this.c.getValue()).ordinal()] == 1) {
            this.a.b().getController().onClickEmptyArea-k-4lQ0M(v);
        }
        return L.INSTANCE;
    }
}

