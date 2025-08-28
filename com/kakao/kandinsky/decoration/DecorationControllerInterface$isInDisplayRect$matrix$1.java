package com.kakao.kandinsky.decoration;

import O.i;
import U7.l;
import android.graphics.Matrix;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Landroid/graphics/Matrix;", "Lkotlin/L;", "invoke", "(Landroid/graphics/Matrix;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DecorationControllerInterface.isInDisplayRect.matrix.1 extends Lambda implements l {
    final long $draggingOffset;

    public DecorationControllerInterface.isInDisplayRect.matrix.1(long v) {
        this.$draggingOffset = v;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Matrix)object0));
        return L.INSTANCE;
    }

    public final void invoke(Matrix matrix0) {
        A.checkNotNullParameter(matrix0, "$this$buildMatrix");
        matrix0.postTranslate(i.getX-impl(this.$draggingOffset), i.getY-impl(this.$draggingOffset));
    }
}

