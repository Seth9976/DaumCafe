package com.kakao.kandinsky.preview;

import android.graphics.Matrix;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001A\u00020\u0003HÆ\u0003J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\u000B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/kakao/kandinsky/preview/AnimationMatrix;", "", "from", "Landroid/graphics/Matrix;", "to", "(Landroid/graphics/Matrix;Landroid/graphics/Matrix;)V", "getFrom", "()Landroid/graphics/Matrix;", "getTo", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "preview_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class AnimationMatrix {
    public static final int $stable;
    private final Matrix from;
    private final Matrix to;

    public AnimationMatrix() {
        this(null, null, 3, null);
    }

    public AnimationMatrix(Matrix matrix0, Matrix matrix1) {
        A.checkNotNullParameter(matrix0, "from");
        A.checkNotNullParameter(matrix1, "to");
        super();
        this.from = matrix0;
        this.to = matrix1;
    }

    public AnimationMatrix(Matrix matrix0, Matrix matrix1, int v, s s0) {
        if((v & 1) != 0) {
            matrix0 = new Matrix();
        }
        if((v & 2) != 0) {
            matrix1 = new Matrix();
        }
        this(matrix0, matrix1);
    }

    public final Matrix component1() {
        return this.from;
    }

    public final Matrix component2() {
        return this.to;
    }

    public final AnimationMatrix copy(Matrix matrix0, Matrix matrix1) {
        A.checkNotNullParameter(matrix0, "from");
        A.checkNotNullParameter(matrix1, "to");
        return new AnimationMatrix(matrix0, matrix1);
    }

    public static AnimationMatrix copy$default(AnimationMatrix animationMatrix0, Matrix matrix0, Matrix matrix1, int v, Object object0) {
        if((v & 1) != 0) {
            matrix0 = animationMatrix0.from;
        }
        if((v & 2) != 0) {
            matrix1 = animationMatrix0.to;
        }
        return animationMatrix0.copy(matrix0, matrix1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AnimationMatrix)) {
            return false;
        }
        return A.areEqual(this.from, ((AnimationMatrix)object0).from) ? A.areEqual(this.to, ((AnimationMatrix)object0).to) : false;
    }

    public final Matrix getFrom() {
        return this.from;
    }

    public final Matrix getTo() {
        return this.to;
    }

    @Override
    public int hashCode() {
        return this.to.hashCode() + this.from.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "AnimationMatrix(from=" + this.from + ", to=" + this.to + ")";
    }
}

