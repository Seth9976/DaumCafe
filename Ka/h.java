package ka;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.V0;

public final class h extends Q0 {
    public static final int $stable = 8;
    public boolean b;

    public h() {
        super();
        this.setHasStableIds(true);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_my_bookmark_split_line, viewGroup0, false);
        A.checkNotNull(view0);
        return new g(view0);
    }

    public final void setAboveAdapterHasItem(boolean z) {
        this.b = z;
        this.notifyDataSetChanged();
    }
}

