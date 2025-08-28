package com.kakao.keditor.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000F\u001A\u00020\f2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000E\u001A\u00020\fH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\r\u0010\u0012\u001A\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0012\u001A\u00020\f8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/keditor/widget/KeditorLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroid/view/View;", "child", "Landroid/graphics/Rect;", "rect", "", "immediate", "focusedChildVisible", "requestChildRectangleOnScreen", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z", "Lkotlin/L;", "onChangedFocus", "()V", "Z", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeditorLayoutManager extends LinearLayoutManager {
    private boolean onChangedFocus;

    public KeditorLayoutManager(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
    }

    public final void onChangedFocus() {
        this.onChangedFocus = true;
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView0, View view0, Rect rect0, boolean z, boolean z1) {
        A.checkNotNullParameter(recyclerView0, "parent");
        A.checkNotNullParameter(view0, "child");
        A.checkNotNullParameter(rect0, "rect");
        if(this.onChangedFocus) {
            this.onChangedFocus = false;
            return false;
        }
        return super.requestChildRectangleOnScreen(recyclerView0, view0, rect0, z, z1);
    }
}

