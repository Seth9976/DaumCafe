package net.daum.android.cafe.activity.myfeed.subscribe.widget;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000B\u001A\u00020\u0007H\u0016R\u001A\u0010\u0006\u001A\u00020\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/widget/LockableLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "isScrollEnabled", "", "()Z", "setScrollEnabled", "(Z)V", "canScrollVertically", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LockableLinearLayoutManager extends LinearLayoutManager {
    public static final int $stable = 8;
    public boolean a;

    public LockableLinearLayoutManager(Context context0) {
        super(context0);
        this.a = true;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public boolean canScrollVertically() {
        return this.a && super.canScrollVertically();
    }

    public final boolean isScrollEnabled() {
        return this.a;
    }

    public final void setScrollEnabled(boolean z) {
        this.a = z;
    }
}

