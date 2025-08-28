package net.daum.android.cafe.activity.search.result;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001A\u00020\u0007H\u0016J\b\u0010\u000B\u001A\u00020\u0007H\u0016¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/ScrollLockLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "context", "Landroid/content/Context;", "orientation", "", "reverseLayout", "", "<init>", "(Landroid/content/Context;IZ)V", "canScrollVertically", "canScrollHorizontally", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ScrollLockLayoutManager extends LinearLayoutManager {
    public static final int $stable = 8;

    public ScrollLockLayoutManager(Context context0, int v, boolean z) {
        super(context0, v, z);
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public boolean canScrollHorizontally() {
        return false;
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public boolean canScrollVertically() {
        return false;
    }
}

