package gd;

import androidx.recyclerview.widget.K;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.Item;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.New;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect;

public final class a extends K {
    public static final int $stable;
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Landroidx/recyclerview/widget/K;-><init>()V
        a.$stable = 8;
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areContentsTheSame(Object object0, Object object1) {
        return this.areContentsTheSame(((OcafeProfileSelect)object0), ((OcafeProfileSelect)object1));
    }

    public boolean areContentsTheSame(OcafeProfileSelect ocafeProfileSelect0, OcafeProfileSelect ocafeProfileSelect1) {
        A.checkNotNullParameter(ocafeProfileSelect0, "oldItem");
        A.checkNotNullParameter(ocafeProfileSelect1, "newItem");
        return A.areEqual(ocafeProfileSelect0, ocafeProfileSelect1);
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areItemsTheSame(Object object0, Object object1) {
        return this.areItemsTheSame(((OcafeProfileSelect)object0), ((OcafeProfileSelect)object1));
    }

    public boolean areItemsTheSame(OcafeProfileSelect ocafeProfileSelect0, OcafeProfileSelect ocafeProfileSelect1) {
        A.checkNotNullParameter(ocafeProfileSelect0, "oldItem");
        A.checkNotNullParameter(ocafeProfileSelect1, "newItem");
        return !(ocafeProfileSelect0 instanceof Item) || !(ocafeProfileSelect1 instanceof Item) ? ocafeProfileSelect0 instanceof New && ocafeProfileSelect1 instanceof New : A.areEqual(((Item)ocafeProfileSelect0).getProfileId(), ((Item)ocafeProfileSelect1).getProfileId());
    }
}

