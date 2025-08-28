package Ja;

import androidx.recyclerview.widget.K;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.profile.Follow;

public final class h extends K {
    public static final int $stable = 8;

    public h() {
        super();
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areContentsTheSame(Object object0, Object object1) {
        return this.areContentsTheSame(((Follow)object0), ((Follow)object1));
    }

    public boolean areContentsTheSame(Follow follow0, Follow follow1) {
        A.checkNotNullParameter(follow0, "oldItem");
        A.checkNotNullParameter(follow1, "newItem");
        return A.areEqual(follow0, follow1);
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areItemsTheSame(Object object0, Object object1) {
        return this.areItemsTheSame(((Follow)object0), ((Follow)object1));
    }

    public boolean areItemsTheSame(Follow follow0, Follow follow1) {
        A.checkNotNullParameter(follow0, "oldItem");
        A.checkNotNullParameter(follow1, "newItem");
        return A.areEqual(follow0.getUserid(), follow1.getUserid());
    }
}

