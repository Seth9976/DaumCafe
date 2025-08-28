package com.kakao.keditor.plugin.itemspec;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorState;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0011\u001A\u00020\u00102\u0006\u0010\t\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u000EH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/ItemViewHandler;", "", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "Lcom/kakao/keditor/KeditorItem;", "item", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "Lkotlin/L;", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface ItemViewHandler {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static View onViewCreated$default(ItemViewHandler itemViewHandler0, ViewGroup viewGroup0, LayoutInflater layoutInflater0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onViewCreated");
            }
            if((v & 2) != 0) {
                layoutInflater0 = LayoutInflater.from(viewGroup0.getContext());
                A.checkNotNullExpressionValue(layoutInflater0, "from(...)");
            }
            return itemViewHandler0.onViewCreated(viewGroup0, layoutInflater0);
        }
    }

    void onItemBound(View arg1, KeditorItem arg2, int arg3, KeditorState arg4);

    View onViewCreated(ViewGroup arg1, LayoutInflater arg2);
}

