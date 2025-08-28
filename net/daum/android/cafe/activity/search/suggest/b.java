package net.daum.android.cafe.activity.search.suggest;

import Tb.l;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.extension.m;
import net.daum.android.cafe.model.RecentKeyword;
import wd.f;

public final class b extends Q0 {
    public static final int $stable = 8;
    public final f b;
    public final ArrayList c;

    public b(f f0) {
        A.checkNotNullParameter(f0, "itemClickListener");
        super();
        this.b = f0;
        this.c = new ArrayList();
    }

    public final RecentKeyword getItem(int v) {
        if(v >= 0) {
            return v >= this.c.size() ? null : ((RecentKeyword)this.c.get(v));
        }
        return null;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.c.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        RecentKeyword recentKeyword0 = (RecentKeyword)this.c.get(v);
        String s = m.getSEARCH_HISTORY_DATE_FORMAT().formatKST(l.toDate(recentKeyword0.getDate()));
        ((a)z10).getHistoryText().setText(recentKeyword0.getQuery());
        ((a)z10).getDateText().setText(s);
        j.applyAccessibilityInfo$default(((a)z10).getClearBtn(), G.getOrCreateKotlinClass(Button.class), null, recentKeyword0.getQuery(), null, null, null, 58, null);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_recent_keyword, viewGroup0, false);
        A.checkNotNull(view0);
        return new a(this, view0, this.b);
    }

    public final void removeItem(String s) {
        A.checkNotNullParameter(s, "query");
        ArrayList arrayList0 = this.c;
        int v = arrayList0.size();
        int v1;
        for(v1 = 0; true; ++v1) {
            if(v1 >= v) {
                v1 = -1;
                break;
            }
            if(A.areEqual(s, ((RecentKeyword)arrayList0.get(v1)).getQuery())) {
                arrayList0.remove(v1);
                break;
            }
        }
        if(v1 >= 0) {
            this.notifyItemRemoved(v1);
        }
    }

    public final void updateData(List list0) {
        A.checkNotNullParameter(list0, "searchHistories");
        this.c.clear();
        this.c.addAll(list0);
        this.notifyDataSetChanged();
    }
}

