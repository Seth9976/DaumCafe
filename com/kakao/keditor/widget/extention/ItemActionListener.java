package com.kakao.keditor.widget.extention;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001F\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\b\u001A\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000B\u001A\u00020\u00052\u0006\u0010\n\u001A\u00020\u0002H&¢\u0006\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/keditor/widget/extention/ItemActionListener;", "", "", "from", "to", "Lkotlin/L;", "onItemMoved", "(II)V", "onDragStart", "()V", "position", "onDragEnd", "(I)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface ItemActionListener {
    void onDragEnd(int arg1);

    void onDragStart();

    void onItemMoved(int arg1, int arg2);
}

