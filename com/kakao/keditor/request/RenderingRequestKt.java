package com.kakao.keditor.request;

import U7.l;
import com.kakao.keditor.KeditorItem;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A(\u0010\u0005\u001A\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001A\"\u0010\t\u001A\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u0007*\u00020\u0000H\u0086\b¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/keditor/request/FocusedRequest;", "Lkotlin/Function1;", "", "Lkotlin/L;", "block", "focused", "(Lcom/kakao/keditor/request/FocusedRequest;LU7/l;)V", "Lcom/kakao/keditor/KeditorItem;", "T", "item", "(Lcom/kakao/keditor/request/FocusedRequest;)Lcom/kakao/keditor/KeditorItem;", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class RenderingRequestKt {
    public static final void focused(FocusedRequest focusedRequest0, l l0) {
        A.checkNotNullParameter(focusedRequest0, "<this>");
        A.checkNotNullParameter(l0, "block");
        l0.invoke(focusedRequest0.getFocusedPosition());
    }

    public static final KeditorItem item(FocusedRequest focusedRequest0) {
        A.checkNotNullParameter(focusedRequest0, "<this>");
        KeditorItem keditorItem0 = focusedRequest0.getFocusedItem();
        A.reifiedOperationMarker(2, "T");
        return keditorItem0;
    }
}

