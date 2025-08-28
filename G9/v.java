package g9;

import Ld.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.function.Supplier;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.apply.ApplyListGalleryView;
import net.daum.android.cafe.model.apply.ApplyImage;

public final class v extends b {
    public ArrayList b;
    public final ApplyListGalleryView c;

    public v(ApplyListGalleryView applyListGalleryView0, ArrayList arrayList0) {
        this.c = applyListGalleryView0;
        super();
        this.b = arrayList0;
    }

    @Override  // Ld.b
    public final void bindHolder(Object object0, int v) {
        int v1 = this.b.size();
        ((u)(((Supplier)object0))).render(((ApplyImage)this.b.get(v)), v, v + 1 == v1);
    }

    @Override  // Ld.b
    public final Object createHolder(ViewGroup viewGroup0, int v) {
        return new u(this, LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_apply_head_image_full_item, viewGroup0, false));
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b.isEmpty() ? 1000 : this.b.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return 0;
    }

    @Override  // Ld.b
    public final View getView(ViewGroup viewGroup0, int v, Object object0) {
        return (View)((Supplier)object0).get();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onAttachedToRecyclerView(RecyclerView recyclerView0) {
        super.onAttachedToRecyclerView(recyclerView0);
    }

    public void setData(ArrayList arrayList0) {
        this.b = arrayList0;
        this.notifyDataSetChanged();
    }
}

