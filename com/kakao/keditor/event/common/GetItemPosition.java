package com.kakao.keditor.event.common;

import U7.l;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.event.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ\u001C\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\u0014\b\u0002\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001A\u0010\u0018\u001A\u00020\u00172\b\u0010\u0016\u001A\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001A\u001A\u0004\b\u001B\u0010\u000BR#\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001C\u001A\u0004\b\u001D\u0010\r¨\u0006\u001E"}, d2 = {"Lcom/kakao/keditor/event/common/GetItemPosition;", "Lcom/kakao/keditor/event/Event;", "Lcom/kakao/keditor/KeditorItem;", "item", "Lkotlin/Function1;", "", "Lkotlin/L;", "block", "<init>", "(Lcom/kakao/keditor/KeditorItem;LU7/l;)V", "component1", "()Lcom/kakao/keditor/KeditorItem;", "component2", "()LU7/l;", "copy", "(Lcom/kakao/keditor/KeditorItem;LU7/l;)Lcom/kakao/keditor/event/common/GetItemPosition;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/keditor/KeditorItem;", "getItem", "LU7/l;", "getBlock", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GetItemPosition implements Event {
    private final l block;
    private final KeditorItem item;

    public GetItemPosition(KeditorItem keditorItem0, l l0) {
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(l0, "block");
        super();
        this.item = keditorItem0;
        this.block = l0;
    }

    public final KeditorItem component1() {
        return this.item;
    }

    public final l component2() {
        return this.block;
    }

    public final GetItemPosition copy(KeditorItem keditorItem0, l l0) {
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(l0, "block");
        return new GetItemPosition(keditorItem0, l0);
    }

    public static GetItemPosition copy$default(GetItemPosition getItemPosition0, KeditorItem keditorItem0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            keditorItem0 = getItemPosition0.item;
        }
        if((v & 2) != 0) {
            l0 = getItemPosition0.block;
        }
        return getItemPosition0.copy(keditorItem0, l0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof GetItemPosition)) {
            return false;
        }
        return A.areEqual(this.item, ((GetItemPosition)object0).item) ? A.areEqual(this.block, ((GetItemPosition)object0).block) : false;
    }

    public final l getBlock() {
        return this.block;
    }

    public final KeditorItem getItem() {
        return this.item;
    }

    @Override
    public int hashCode() {
        return this.block.hashCode() + this.item.hashCode() * 0x1F;
    }

    @Override  // com.kakao.keditor.event.Event
    public l pendingEvent() {
        return null;
    }

    @Override
    public String toString() {
        return "GetItemPosition(item=" + this.item + ", block=" + this.block + ")";
    }
}

