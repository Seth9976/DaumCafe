package gd;

import U7.a;
import U7.l;
import android.view.ViewGroup;
import androidx.recyclerview.widget.y0;
import androidx.recyclerview.widget.z1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.Item;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.New;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.adapter.OcafeProfileSelectAdapter.ViewType;

public final class j extends y0 {
    public static final int $stable = 8;
    public final l c;
    public final a d;

    public j(l l0, a a0) {
        A.checkNotNullParameter(l0, "onItemClick");
        A.checkNotNullParameter(a0, "onNewClick");
        super(gd.a.INSTANCE);
        this.c = l0;
        this.d = a0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        OcafeProfileSelect ocafeProfileSelect0 = (OcafeProfileSelect)this.a(v);
        if(ocafeProfileSelect0 instanceof New) {
            return OcafeProfileSelectAdapter.ViewType.NEW.ordinal();
        }
        if(!(ocafeProfileSelect0 instanceof Item)) {
            throw new NoWhenBranchMatchedException();
        }
        return ((Item)ocafeProfileSelect0).getStatus().isAdminDeleted() ? OcafeProfileSelectAdapter.ViewType.DISABLED.ordinal() : OcafeProfileSelectAdapter.ViewType.ITEM.ordinal();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        int v1 = this.getItemViewType(v);
        switch(i.$EnumSwitchMapping$0[OcafeProfileSelectAdapter.ViewType.Companion.get(v1).ordinal()]) {
            case 1: {
                Object object0 = this.a(v);
                A.checkNotNull(object0, "null cannot be cast to non-null type net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.Item");
                ((e)z10).bind(((Item)object0));
                return;
            }
            case 3: {
                Object object1 = this.a(v);
                A.checkNotNull(object1, "null cannot be cast to non-null type net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.Item");
                ((c)z10).bind(((Item)object1));
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(i.$EnumSwitchMapping$0[OcafeProfileSelectAdapter.ViewType.Companion.get(v).ordinal()]) {
            case 1: {
                return e.Companion.create(viewGroup0, this.c);
            }
            case 2: {
                return g.Companion.create(viewGroup0, this.d);
            }
            case 3: {
                return c.Companion.create(viewGroup0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

