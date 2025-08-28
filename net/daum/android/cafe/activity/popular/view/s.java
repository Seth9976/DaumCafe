package net.daum.android.cafe.activity.popular.view;

import java.util.function.Consumer;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;

public final class s implements Consumer {
    public final int b;
    public final CafeNewBaseFragment c;

    public s(CafeNewBaseFragment cafeNewBaseFragment0, int v) {
        this.b = v;
        this.c = cafeNewBaseFragment0;
        super();
    }

    @Override
    public final void accept(Object object0) {
        CafeNewBaseFragment cafeNewBaseFragment0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((Boolean)object0), "it");
            ((PopularMainFragment)cafeNewBaseFragment0).z.setEnabled(((Boolean)object0).booleanValue());
            return;
        }
        Exception exception0 = (Exception)object0;
        CafeBaseFragment.runSafely$default(((PopularListFragment)cafeNewBaseFragment0), 0L, new PopularListFragment.updateHeadBackgroundByCategory.1.1.1(((PopularListFragment)cafeNewBaseFragment0), null), 1, null);
    }
}

