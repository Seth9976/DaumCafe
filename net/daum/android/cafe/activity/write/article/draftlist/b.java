package net.daum.android.cafe.activity.write.article.draftlist;

import androidx.recyclerview.widget.K;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.data.dto.DraftEntry;

public final class b extends K {
    public static final int $stable;
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Landroidx/recyclerview/widget/K;-><init>()V
        b.$stable = 8;
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areContentsTheSame(Object object0, Object object1) {
        return this.areContentsTheSame(((DraftEntry)object0), ((DraftEntry)object1));
    }

    public boolean areContentsTheSame(DraftEntry draftEntry0, DraftEntry draftEntry1) {
        A.checkNotNullParameter(draftEntry0, "oldItem");
        A.checkNotNullParameter(draftEntry1, "newItem");
        return A.areEqual(draftEntry0, draftEntry1);
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areItemsTheSame(Object object0, Object object1) {
        return this.areItemsTheSame(((DraftEntry)object0), ((DraftEntry)object1));
    }

    public boolean areItemsTheSame(DraftEntry draftEntry0, DraftEntry draftEntry1) {
        A.checkNotNullParameter(draftEntry0, "oldItem");
        A.checkNotNullParameter(draftEntry1, "newItem");
        return draftEntry0.getId() == draftEntry1.getId();
    }
}

