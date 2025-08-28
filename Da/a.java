package da;

import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import ea.c;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.image.ImageViewerItem;

public final class a extends Q0 {
    public static final int $stable = 8;
    public final List b;
    public final b c;

    public a(List list0, b b0) {
        A.checkNotNullParameter(list0, "galleryItemList");
        A.checkNotNullParameter(b0, "photoViewPagerListener");
        super();
        this.b = list0;
        this.c = b0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((c)z10), v);
    }

    public void onBindViewHolder(c c0, int v) {
        A.checkNotNullParameter(c0, "holder");
        c0.clearThenBind(((ImageViewerItem)this.b.get(v)));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public c onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return c.Companion.create(viewGroup0, this.c);
    }
}

