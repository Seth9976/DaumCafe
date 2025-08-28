package com.kakao.keditor.event.common;

import U7.l;
import com.kakao.keditor.event.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ,\u0010\u000B\u001A\u00020\u00002\u001A\b\u0002\u0010\u0006\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001A\u0010\u0016\u001A\u00020\u00152\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R)\u0010\u0006\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001A\u0004\b\u0019\u0010\n¨\u0006\u001A"}, d2 = {"Lcom/kakao/keditor/event/common/GetItems;", "Lcom/kakao/keditor/event/Event;", "Lkotlin/Function1;", "", "Lcom/kakao/keditor/KeditorItem;", "Lkotlin/L;", "block", "<init>", "(LU7/l;)V", "component1", "()LU7/l;", "copy", "(LU7/l;)Lcom/kakao/keditor/event/common/GetItems;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LU7/l;", "getBlock", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GetItems implements Event {
    private final l block;

    public GetItems(l l0) {
        A.checkNotNullParameter(l0, "block");
        super();
        this.block = l0;
    }

    public final l component1() {
        return this.block;
    }

    public final GetItems copy(l l0) {
        A.checkNotNullParameter(l0, "block");
        return new GetItems(l0);
    }

    public static GetItems copy$default(GetItems getItems0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = getItems0.block;
        }
        return getItems0.copy(l0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof GetItems ? A.areEqual(this.block, ((GetItems)object0).block) : false;
    }

    public final l getBlock() {
        return this.block;
    }

    @Override
    public int hashCode() {
        return this.block.hashCode();
    }

    @Override  // com.kakao.keditor.event.Event
    public l pendingEvent() {
        return null;
    }

    @Override
    public String toString() {
        return "GetItems(block=" + this.block + ")";
    }
}

