package ka;

import androidx.recyclerview.widget.K;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.bookmark.Bookmark;

public final class a extends K {
    public static final int $stable = 8;

    public a() {
        super();
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areContentsTheSame(Object object0, Object object1) {
        return this.areContentsTheSame(((Bookmark)object0), ((Bookmark)object1));
    }

    public boolean areContentsTheSame(Bookmark bookmark0, Bookmark bookmark1) {
        A.checkNotNullParameter(bookmark0, "oldItem");
        A.checkNotNullParameter(bookmark1, "newItem");
        return A.areEqual(bookmark0, bookmark1);
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areItemsTheSame(Object object0, Object object1) {
        return this.areItemsTheSame(((Bookmark)object0), ((Bookmark)object1));
    }

    public boolean areItemsTheSame(Bookmark bookmark0, Bookmark bookmark1) {
        A.checkNotNullParameter(bookmark0, "oldItem");
        A.checkNotNullParameter(bookmark1, "newItem");
        return A.areEqual(bookmark0.getId(), bookmark1.getId());
    }
}

