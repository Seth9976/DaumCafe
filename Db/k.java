package db;

import U7.p;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.setting.adapter.NightModeAdapter.ViewType;
import net.daum.android.cafe.model.NightMode;

public final class k extends Q0 {
    public static final int $stable;
    public static final d Companion;
    public final List b;
    public final p c;
    public int d;

    static {
        k.Companion = new d(null);
        k.$stable = 8;
    }

    public k(List list0, p p0) {
        A.checkNotNullParameter(list0, "nightModeList");
        A.checkNotNullParameter(p0, "onNightModeClick");
        super();
        this.b = list0;
        this.c = p0;
        this.d = -1;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b.size() + 1;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return v == 0 ? NightModeAdapter.ViewType.NIGHT_MODE_HEADER.ordinal() : NightModeAdapter.ViewType.NIGHT_MODE.ordinal();
    }

    public final int getNightModeUpperSize() [...] // Inlined contents

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        int v1 = this.getItemViewType(v);
        if(j.$EnumSwitchMapping$0[NightModeAdapter.ViewType.Companion.get(v1).ordinal()] == 2) {
            ((h)z10).bind(((NightMode)this.b.get(v - 1)));
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(j.$EnumSwitchMapping$0[NightModeAdapter.ViewType.Companion.get(v).ordinal()]) {
            case 1: {
                return f.Companion.create(viewGroup0);
            }
            case 2: {
                return h.Companion.create(viewGroup0, this.c);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void setSelectNightMode(int v) {
        int v1 = this.d;
        List list0 = this.b;
        if(v1 != -1) {
            ((NightMode)list0.get(v1 - 1)).setSelected(false);
            this.notifyItemChanged(this.d);
        }
        if(v != -1) {
            this.d = v;
            ((NightMode)list0.get(v - 1)).setSelected(true);
            this.notifyItemChanged(this.d);
        }
    }
}

