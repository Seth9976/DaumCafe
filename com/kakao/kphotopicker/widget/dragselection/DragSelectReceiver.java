package com.kakao.kphotopicker.widget.dragselection;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H\'¢\u0006\u0004\b\u0003\u0010\u0004J\u001F\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000B\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0002H\'¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\r\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0002H\'¢\u0006\u0004\b\r\u0010\f¨\u0006\u000E"}, d2 = {"Lcom/kakao/kphotopicker/widget/dragselection/DragSelectReceiver;", "", "", "getItemCount", "()I", "index", "", "selected", "Lkotlin/L;", "setSelected", "(IZ)V", "isSelected", "(I)Z", "isIndexSelectable", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface DragSelectReceiver {
    int getItemCount();

    boolean isIndexSelectable(int arg1);

    boolean isSelected(int arg1);

    void setSelected(int arg1, boolean arg2);
}

