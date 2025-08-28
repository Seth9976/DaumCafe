package com.kakao.keditor.toolbar;

import androidx.lifecycle.D0;
import androidx.lifecycle.X;
import com.kakao.keditor.plugin.attrs.Alignment.Left;
import com.kakao.keditor.toolbar.category.ToolbarCategory.Idle;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001D\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001A\u0004\b\b\u0010\tR\u001D\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b\u000B\u0010\u0007\u001A\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/kakao/keditor/toolbar/KeditorToolbarViewModel;", "Landroidx/lifecycle/D0;", "<init>", "()V", "Landroidx/lifecycle/X;", "Lcom/kakao/keditor/toolbar/category/ToolbarCategory;", "toolbarCategory", "Landroidx/lifecycle/X;", "getToolbarCategory", "()Landroidx/lifecycle/X;", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "sort", "getSort", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeditorToolbarViewModel extends D0 {
    private final X sort;
    private final X toolbarCategory;

    public KeditorToolbarViewModel() {
        super();
        this.toolbarCategory = new X(Idle.INSTANCE);
        this.sort = new X(Left.INSTANCE);
    }

    public final X getSort() {
        return this.sort;
    }

    public final X getToolbarCategory() {
        return this.toolbarCategory;
    }
}

