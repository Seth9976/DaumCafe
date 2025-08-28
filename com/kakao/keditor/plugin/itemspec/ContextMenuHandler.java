package com.kakao.keditor.plugin.itemspec;

import android.content.Context;
import android.view.View;
import androidx.databinding.W;
import com.kakao.keditor.KeditorItem;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000B\u001A\u00020\u00042\b\u0010\b\u001A\u0004\u0018\u00010\u00072\b\u0010\n\u001A\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u00020\rH&¢\u0006\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/ContextMenuHandler;", "", "Landroid/content/Context;", "context", "Lkotlin/L;", "createContextMenu", "(Landroid/content/Context;)V", "Lcom/kakao/keditor/KeditorItem;", "item", "Landroid/view/View;", "view", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface ContextMenuHandler {
    void bind(KeditorItem arg1, View arg2);

    void createContextMenu(Context arg1);

    W getContextMenuBinding();
}

