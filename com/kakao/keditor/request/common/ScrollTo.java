package com.kakao.keditor.request.common;

import U7.a;
import androidx.compose.animation.j0;
import com.kakao.keditor.KeditorItem;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000B\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000EJ\u0018\u0010\u000F\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000F\u0010\u0010J6\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\u0010\b\u0002\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u001A\u0010\u0019\u001A\u00020\u00042\b\u0010\u0018\u001A\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001AR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001B\u001A\u0004\b\u001C\u0010\fR\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001D\u001A\u0004\b\u001E\u0010\u000ER\u001F\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001F\u001A\u0004\b \u0010\u0010R\"\u0010!\u001A\u00020\u00028\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b!\u0010\u001B\u001A\u0004\b\"\u0010\f\"\u0004\b#\u0010$R$\u0010&\u001A\u0004\u0018\u00010%8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b&\u0010\'\u001A\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/kakao/keditor/request/common/ScrollTo;", "Lcom/kakao/keditor/request/common/CommonRequest;", "", "position", "", "notScrollIfVisible", "Lkotlin/Function0;", "Lkotlin/L;", "doAfterScroll", "<init>", "(IZLU7/a;)V", "component1", "()I", "component2", "()Z", "component3", "()LU7/a;", "copy", "(IZLU7/a;)Lcom/kakao/keditor/request/common/ScrollTo;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getPosition", "Z", "getNotScrollIfVisible", "LU7/a;", "getDoAfterScroll", "focusedPosition", "getFocusedPosition", "setFocusedPosition", "(I)V", "Lcom/kakao/keditor/KeditorItem;", "focusedItem", "Lcom/kakao/keditor/KeditorItem;", "getFocusedItem", "()Lcom/kakao/keditor/KeditorItem;", "setFocusedItem", "(Lcom/kakao/keditor/KeditorItem;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ScrollTo implements CommonRequest {
    private final a doAfterScroll;
    private KeditorItem focusedItem;
    private int focusedPosition;
    private final boolean notScrollIfVisible;
    private final int position;

    public ScrollTo(int v, boolean z, a a0) {
        super();
        this.position = v;
        this.notScrollIfVisible = z;
        this.doAfterScroll = a0;
    }

    public ScrollTo(int v, boolean z, a a0, int v1, s s0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        if((v1 & 4) != 0) {
            a0 = null;
        }
        this(v, z, a0);
    }

    public final int component1() {
        return this.position;
    }

    public final boolean component2() {
        return this.notScrollIfVisible;
    }

    public final a component3() {
        return this.doAfterScroll;
    }

    public final ScrollTo copy(int v, boolean z, a a0) {
        return new ScrollTo(v, z, a0);
    }

    public static ScrollTo copy$default(ScrollTo scrollTo0, int v, boolean z, a a0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = scrollTo0.position;
        }
        if((v1 & 2) != 0) {
            z = scrollTo0.notScrollIfVisible;
        }
        if((v1 & 4) != 0) {
            a0 = scrollTo0.doAfterScroll;
        }
        return scrollTo0.copy(v, z, a0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ScrollTo)) {
            return false;
        }
        if(this.position != ((ScrollTo)object0).position) {
            return false;
        }
        return this.notScrollIfVisible == ((ScrollTo)object0).notScrollIfVisible ? A.areEqual(this.doAfterScroll, ((ScrollTo)object0).doAfterScroll) : false;
    }

    public final a getDoAfterScroll() {
        return this.doAfterScroll;
    }

    @Override  // com.kakao.keditor.request.FocusedRequest
    public KeditorItem getFocusedItem() {
        return this.focusedItem;
    }

    @Override  // com.kakao.keditor.request.FocusedRequest
    public int getFocusedPosition() {
        return this.focusedPosition;
    }

    public final boolean getNotScrollIfVisible() {
        return this.notScrollIfVisible;
    }

    public final int getPosition() {
        return this.position;
    }

    @Override
    public int hashCode() {
        int v = j0.f(this.position * 0x1F, 0x1F, this.notScrollIfVisible);
        return this.doAfterScroll == null ? v : v + this.doAfterScroll.hashCode();
    }

    @Override  // com.kakao.keditor.request.FocusedRequest
    public void setFocusedItem(KeditorItem keditorItem0) {
        this.focusedItem = keditorItem0;
    }

    @Override  // com.kakao.keditor.request.FocusedRequest
    public void setFocusedPosition(int v) {
        this.focusedPosition = v;
    }

    @Override
    public String toString() {
        return "ScrollTo(position=" + this.position + ", notScrollIfVisible=" + this.notScrollIfVisible + ", doAfterScroll=" + this.doAfterScroll + ")";
    }
}

