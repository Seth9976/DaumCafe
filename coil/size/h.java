package coil.size;

import android.view.View;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;

public final class h implements ViewSizeResolver {
    public final View b;
    public final boolean c;

    public h(View view0, boolean z) {
        super();
        this.b = view0;
        this.c = z;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof h && A.areEqual(this.getView(), ((h)object0).getView()) && this.getSubtractPadding() == ((h)object0).getSubtractPadding();
    }

    @Override  // coil.size.ViewSizeResolver
    public boolean getSubtractPadding() {
        return this.c;
    }

    @Override  // coil.size.ViewSizeResolver
    public View getView() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.getSubtractPadding()) + this.getView().hashCode() * 0x1F;
    }

    @Override  // coil.size.ViewSizeResolver
    public Object size(d d0) {
        return ViewSizeResolver.super.size(d0);
    }
}

