package r2;

import java.util.List;
import o2.f;
import o2.t;

public final class i implements o {
    public final b a;
    public final b b;

    public i(b b0, b b1) {
        super();
        this.a = b0;
        this.b = b1;
    }

    @Override  // r2.o
    public f createAnimation() {
        return new t(this.a.createAnimation(), this.b.createAnimation());
    }

    @Override  // r2.o
    public List getKeyframes() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    // 去混淆评级： 低(20)
    @Override  // r2.o
    public boolean isStatic() {
        return this.a.isStatic() && this.b.isStatic();
    }
}

