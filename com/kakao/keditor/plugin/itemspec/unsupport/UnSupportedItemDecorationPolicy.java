package com.kakao.keditor.plugin.itemspec.unsupport;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.v1;
import com.kakao.common.util.UnitConversionKt;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.internal.KeditorAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001A\u00020\f2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/unsupport/UnSupportedItemDecorationPolicy;", "Landroidx/recyclerview/widget/a1;", "<init>", "()V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/v1;", "state", "Lkotlin/L;", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/v1;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class UnSupportedItemDecorationPolicy extends a1 {
    public static final UnSupportedItemDecorationPolicy INSTANCE;

    static {
        UnSupportedItemDecorationPolicy.INSTANCE = new UnSupportedItemDecorationPolicy();
    }

    private UnSupportedItemDecorationPolicy() {
        super();
    }

    @Override  // androidx.recyclerview.widget.a1
    public void getItemOffsets(Rect rect0, View view0, RecyclerView recyclerView0, v1 v10) {
        A.checkNotNullParameter(rect0, "outRect");
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(v10, "state");
        super.getItemOffsets(rect0, view0, recyclerView0, v10);
        Q0 q00 = recyclerView0.getAdapter();
        KeditorAdapter keditorAdapter0 = q00 instanceof KeditorAdapter ? ((KeditorAdapter)q00) : null;
        if(keditorAdapter0 == null) {
            throw new Exception("Missing KeditorAdapter");
        }
        int v = keditorAdapter0.lastItemIndex();
        int v1 = keditorAdapter0.itemIndexAt(recyclerView0.getChildAdapterPosition(view0));
        if(v1 != -1 && v1 <= v) {
            rect0.left = 0;
            rect0.right = 0;
            if(((KeditorItem)keditorAdapter0.get(v1)) instanceof UnSupportedItem) {
                rect0.top = UnitConversionKt.dp2pxRoundDown(10.0f);
                rect0.bottom = UnitConversionKt.dp2pxRoundDown(10.0f);
            }
        }
    }
}

