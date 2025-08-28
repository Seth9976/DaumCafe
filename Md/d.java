package Md;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.v1;
import net.daum.android.cafe.util.z0;

public final class d extends a1 {
    public final int a;
    public final int b;

    public d(int v, int v1) {
        super();
        this.a = z0.dp2px(v);
        this.b = z0.dp2px(v1);
    }

    @Override  // androidx.recyclerview.widget.a1
    public void getItemOffsets(Rect rect0, View view0, RecyclerView recyclerView0, v1 v10) {
        if(recyclerView0.getChildAdapterPosition(view0) == 0) {
            rect0.top = this.a;
            rect0.bottom = 0;
        }
        if(recyclerView0.getChildAdapterPosition(view0) == v10.getItemCount() - 1) {
            rect0.bottom = this.b;
            rect0.top = 0;
        }
    }
}

