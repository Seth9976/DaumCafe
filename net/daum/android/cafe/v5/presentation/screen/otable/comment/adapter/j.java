package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import androidx.recyclerview.widget.K;
import kotlin.jvm.internal.A;

public final class j extends K {
    public static final int $stable;
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j();  // 初始化器: Landroidx/recyclerview/widget/K;-><init>()V
        j.$stable = 8;
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areContentsTheSame(Object object0, Object object1) {
        return this.areContentsTheSame(((w)object0), ((w)object1));
    }

    public boolean areContentsTheSame(w w0, w w1) {
        A.checkNotNullParameter(w0, "oldItem");
        A.checkNotNullParameter(w1, "newItem");
        return !(w0 instanceof r) || !(w1 instanceof r) ? A.areEqual(w0, w1) : A.areEqual(((r)w0).getComment(), ((r)w1).getComment());
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areItemsTheSame(Object object0, Object object1) {
        return this.areItemsTheSame(((w)object0), ((w)object1));
    }

    public boolean areItemsTheSame(w w0, w w1) {
        A.checkNotNullParameter(w0, "oldItem");
        A.checkNotNullParameter(w1, "newItem");
        if(A.areEqual(w0.getClass(), w1.getClass())) {
            if(w0 instanceof r) {
                return A.areEqual(((r)w0).getComment().getCommentId(), ((r)w1).getComment().getCommentId());
            }
            if(w0 instanceof l) {
                return ((l)w0).getResId() == ((l)w1).getResId();
            }
            return w0 instanceof o ? A.areEqual(((o)w0).getProfileId(), ((o)w1).getProfileId()) : !(w0 instanceof m) || ((m)w0).getResId() == ((m)w1).getResId();
        }
        return false;
    }
}

