package g9;

import A9.a;
import Ib.j1;
import Ld.b;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.function.Supplier;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.apply.ApplyListAdapter.Type;
import net.daum.android.cafe.activity.cafe.apply.ApplyListFragment;
import net.daum.android.cafe.model.apply.ApplyHistory;

public final class o extends b {
    public List b;
    public int c;
    public final Context d;
    public q9.b e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final ApplyListFragment i;

    public o(Context context0, ApplyListFragment applyListFragment0) {
        super();
        this.h = false;
        this.d = context0;
        this.i = applyListFragment0;
    }

    public void addData(List list0) {
        this.b.addAll(list0);
        this.notifyDataSetChanged();
    }

    @Override  // Ld.b
    public final void bindHolder(Object object0, int v) {
        if(((Supplier)object0) instanceof m) {
            ((m)(((Supplier)object0))).render(((ApplyHistory)this.b.get(v)));
            return;
        }
        if(((Supplier)object0) instanceof l) {
            ((l)(((Supplier)object0))).render(this.c);
            return;
        }
        if(((Supplier)object0).get() instanceof Gd.b) {
            Gd.b b0 = (Gd.b)((Supplier)object0).get();
            if(this.f) {
                if(this.g) {
                    b0.showErrorView();
                    b0.setOnclickListener(new a(22, this, b0));
                    return;
                }
                this.e.loadNextPage();
                b0.showLoadingBar();
                return;
            }
            b0.showDefaultMessage("끝");
        }
    }

    @Override  // Ld.b
    public final Object createHolder(ViewGroup viewGroup0, int v) {
        switch(k.a[ApplyListAdapter.Type.getType(v).ordinal()]) {
            case 1: {
                return new l(LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_apply_list_head, viewGroup0, false));
            }
            case 2: {
                return new m(this, j1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false));
            }
            default: {
                View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(V0.default_search_list_footer, viewGroup0, false);
                view0.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                Object object0 = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
                object0.a = view0;
                return object0;
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        int v = 0;
        if(this.b != null && !this.b.isEmpty()) {
            int v1 = this.b.size();
            if(this.b.size() > 0 && this.f) {
                v = 1;
            }
            return v + v1;
        }
        return 0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        if(v == 0) {
            return ApplyListAdapter.Type.ApplyHeader.ordinal();
        }
        return v >= this.b.size() ? ApplyListAdapter.Type.MoreLoading.ordinal() : ApplyListAdapter.Type.ApplyItem.ordinal();
    }

    @Override  // Ld.b
    public final View getView(ViewGroup viewGroup0, int v, Object object0) {
        return (View)((Supplier)object0).get();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onAttachedToRecyclerView(RecyclerView recyclerView0) {
        super.onAttachedToRecyclerView(recyclerView0);
    }

    public void setData(List list0) {
        this.b = list0;
        list0.add(0, new ApplyHistory());
        this.notifyDataSetChanged();
    }

    public void setHasMore(boolean z) {
        this.f = z;
    }

    public void setMoreItemRetryMode(boolean z) {
        this.g = z;
    }

    public void setMoreListener(q9.b b0) {
        this.e = b0;
    }
}

