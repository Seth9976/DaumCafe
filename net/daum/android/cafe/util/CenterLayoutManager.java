package net.daum.android.cafe.util;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v1;

public class CenterLayoutManager extends LinearLayoutManager {
    public CenterLayoutManager(Context context0) {
        super(context0);
    }

    public CenterLayoutManager(Context context0, int v, boolean z) {
        super(context0, v, z);
    }

    public CenterLayoutManager(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView0, v1 v10, int v) {
        G g0 = new G(recyclerView0.getContext());  // 初始化器: Landroidx/recyclerview/widget/w0;-><init>(Landroid/content/Context;)V
        g0.setTargetPosition(v);
        this.startSmoothScroll(g0);
    }
}

