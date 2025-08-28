package ed;

import androidx.recyclerview.widget.K;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class a extends K {
    public static final int $stable;
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Landroidx/recyclerview/widget/K;-><init>()V
        a.$stable = 8;
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areContentsTheSame(Object object0, Object object1) {
        return this.areContentsTheSame(((OcafeProfile)object0), ((OcafeProfile)object1));
    }

    public boolean areContentsTheSame(OcafeProfile ocafeProfile0, OcafeProfile ocafeProfile1) {
        A.checkNotNullParameter(ocafeProfile0, "oldItem");
        A.checkNotNullParameter(ocafeProfile1, "newItem");
        return A.areEqual(ocafeProfile0, ocafeProfile1);
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areItemsTheSame(Object object0, Object object1) {
        return this.areItemsTheSame(((OcafeProfile)object0), ((OcafeProfile)object1));
    }

    public boolean areItemsTheSame(OcafeProfile ocafeProfile0, OcafeProfile ocafeProfile1) {
        A.checkNotNullParameter(ocafeProfile0, "oldItem");
        A.checkNotNullParameter(ocafeProfile1, "newItem");
        return A.areEqual(ocafeProfile0.getProfileId(), ocafeProfile1.getProfileId());
    }
}

