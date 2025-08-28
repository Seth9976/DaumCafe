package com.kakao.keditor.delegate;

import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.event.EventFlow;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\'\u0010\n\u001A\u00020\t2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00028\u00002\u0006\u0010\b\u001A\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/keditor/delegate/OnItemFoundListener;", "Lcom/kakao/keditor/KeditorItem;", "T", "", "", "position", "item", "Lcom/kakao/keditor/event/EventFlow;", "eventFlow", "Lkotlin/L;", "onItemFound", "(ILcom/kakao/keditor/KeditorItem;Lcom/kakao/keditor/event/EventFlow;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface OnItemFoundListener {
    void onItemFound(int arg1, KeditorItem arg2, EventFlow arg3);
}

