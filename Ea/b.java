package ea;

import Ib.A1;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final c create(ViewGroup viewGroup0, da.b b0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(b0, "photoViewPagerListener");
        A1 a10 = A1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(a10, "inflate(...)");
        a10.pinchImageView.setPhotoViewPagerListener(b0);
        a10.pinchPhotoView.setPhotoViewPagerListener(b0);
        return new c(a10, null);
    }
}

