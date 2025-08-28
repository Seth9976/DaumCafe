package net.daum.android.cafe.activity.myfeed.subscribe.widget;

import Md.b;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.E1;
import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.D;
import ta.j;
import ta.k;
import y1.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\f\u0010\u0010\u001A\u00020\u0007*\u00020\u0011H\u0002J\b\u0010\u0012\u001A\u00020\u0013H\u0002J\u000E\u0010\u0014\u001A\u00020\u00152\u0006\u0010\r\u001A\u00020\u0007R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\u0007X\u0082\u000E¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001A\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/widget/PopularPagerRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "itemDecoration", "Lnet/daum/android/cafe/widget/recycler/ItemDecoration/HorizontalSpaceItemDecoration;", "currentPagePosition", "itemCount", "getItemCount", "()I", "getSnapPosition", "Landroidx/recyclerview/widget/SnapHelper;", "isDisallowInterceptTouchEvent", "", "setItemDecorationCount", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularPagerRecyclerView extends RecyclerView {
    public static final int $stable = 8;
    public final b b;
    public int c;

    public PopularPagerRecyclerView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public PopularPagerRecyclerView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public PopularPagerRecyclerView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.c = -1;
        this.setLayoutManager(new LinearLayoutManager(context0, 0, false));
        b b0 = new b(D.dp2px(8));
        this.addItemDecoration(b0);
        this.b = b0;
        I0 i00 = new I0();
        i00.attachToRecyclerView(this);
        this.addOnScrollListener(new j(this, i00));
        this.addOnItemTouchListener(new k(this));
    }

    public PopularPagerRecyclerView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = a.recyclerViewStyle;
        }
        this(context0, attributeSet0, v);
    }

    public static final int access$getSnapPosition(PopularPagerRecyclerView popularPagerRecyclerView0, E1 e10) {
        f1 f10 = popularPagerRecyclerView0.getLayoutManager();
        if(f10 != null) {
            View view0 = e10.findSnapView(f10);
            return view0 == null ? -1 : f10.getPosition(view0);
        }
        return -1;
    }

    public static final boolean access$isDisallowInterceptTouchEvent(PopularPagerRecyclerView popularPagerRecyclerView0) {
        int v = popularPagerRecyclerView0.getItemCount();
        return popularPagerRecyclerView0.c != -1 && v > 0 && popularPagerRecyclerView0.c == v - 1;
    }

    private final int getItemCount() {
        Q0 q00 = this.getAdapter();
        return q00 == null ? 0 : q00.getItemCount();
    }

    public final void setItemDecorationCount(int v) {
        this.b.setItemCount(v);
    }
}

