package z9;

import androidx.recyclerview.widget.K;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.MenuItem;

public final class a extends K {
    public static final int $stable = 8;

    public a() {
        super();
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areContentsTheSame(Object object0, Object object1) {
        return this.areContentsTheSame(((MenuItem)object0), ((MenuItem)object1));
    }

    public boolean areContentsTheSame(MenuItem menuItem0, MenuItem menuItem1) {
        A.checkNotNullParameter(menuItem0, "oldItem");
        A.checkNotNullParameter(menuItem1, "newItem");
        return A.areEqual(menuItem0, menuItem1);
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areItemsTheSame(Object object0, Object object1) {
        return this.areItemsTheSame(((MenuItem)object0), ((MenuItem)object1));
    }

    public boolean areItemsTheSame(MenuItem menuItem0, MenuItem menuItem1) {
        A.checkNotNullParameter(menuItem0, "oldItem");
        A.checkNotNullParameter(menuItem1, "newItem");
        return menuItem0.getType() == menuItem1.getType() && A.areEqual(menuItem0.getFldid(), menuItem1.getFldid());
    }
}

