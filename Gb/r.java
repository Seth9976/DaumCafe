package gb;

import Ib.x1;
import Ib.z3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.activity.select.fragment.adapter.viewholder.HolderType;
import net.daum.android.cafe.model.HotplyBoard;

public final class r extends Q0 {
    public final int b;
    public final g c;
    public List d;
    public Context e;
    public RecyclerView f;

    public r(g g0) {
        super();
        this.b = 1;
        this.d = new ArrayList();
        this.c = g0;
    }

    public List getData() {
        return this.d;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.d.size() + this.b;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return v == 0 ? HolderType.Header.getViewType() : HolderType.CafeItem.getViewType();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onAttachedToRecyclerView(RecyclerView recyclerView0) {
        super.onAttachedToRecyclerView(recyclerView0);
        this.e = recyclerView0.getContext();
        this.f = recyclerView0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        int v1 = this.getItemViewType(v);
        switch(n.a[HolderType.Companion.byViewType(v1).ordinal()]) {
            case 1: {
                ((o)z10).render();
                return;
            }
            case 2: {
                ((q)z10).render((this.d.size() == 0 ? null : ((HotplyBoard)this.d.get(v - 1))));
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return n.a[HolderType.Companion.byViewType(v).ordinal()] != 1 ? new q(this, x1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false)) : new o(this, z3.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onDetachedFromRecyclerView(RecyclerView recyclerView0) {
        super.onDetachedFromRecyclerView(recyclerView0);
    }

    public void setHotplyBoards(List list0) {
        int v1;
        boolean z;
        if(list0.size() == this.d.size() + 1) {
            z = true;
            int v = 1;
            while(true) {
                if(v >= list0.size()) {
                    goto label_8;
                }
                if(!((HotplyBoard)list0.get(v)).getFldid().equals(((HotplyBoard)this.d.get(v - 1)).getFldid())) {
                    break;
                }
                ++v;
            }
        }
        z = false;
    label_8:
        if(list0.size() == this.d.size() - 1) {
            v1 = 0;
            while(v1 < list0.size()) {
                if(!((HotplyBoard)list0.get(v1)).getFldid().equals(((HotplyBoard)this.d.get(v1)).getFldid())) {
                    goto label_17;
                }
                ++v1;
            }
            v1 = list0.size();
        }
        else {
            v1 = -1;
        }
    label_17:
        this.d = list0;
        int v2 = this.b;
        if(z) {
            RecyclerView recyclerView0 = this.f;
            if(recyclerView0 != null) {
                recyclerView0.post(new m(this, 0));
            }
            this.notifyItemChanged(0);
            this.notifyItemInserted(v2);
            return;
        }
        if(v1 >= 0 && list0.size() > 0) {
            this.notifyItemRemoved(v1 + v2);
            this.notifyItemChanged(0);
            return;
        }
        this.notifyDataSetChanged();
    }
}

