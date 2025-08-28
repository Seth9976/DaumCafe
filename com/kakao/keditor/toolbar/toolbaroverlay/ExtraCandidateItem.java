package com.kakao.keditor.toolbar.toolbaroverlay;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ*\u0010\r\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0010\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001A\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001A\u0010\u0017\u001A\u00020\u00162\b\u0010\u0015\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001A\u0004\b\u001A\u0010\nR\u001D\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001B\u001A\u0004\b\u001C\u0010\f¨\u0006\u001D"}, d2 = {"Lcom/kakao/keditor/toolbar/toolbaroverlay/ExtraCandidateItem;", "", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "menu", "Lkotlin/Function0;", "Lkotlin/L;", "onClickAction", "<init>", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;LU7/a;)V", "component1", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "component2", "()LU7/a;", "copy", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;LU7/a;)Lcom/kakao/keditor/toolbar/toolbaroverlay/ExtraCandidateItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "getMenu", "LU7/a;", "getOnClickAction", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ExtraCandidateItem {
    private final ToolbarOverlayMenuItem menu;
    private final a onClickAction;

    public ExtraCandidateItem(ToolbarOverlayMenuItem toolbarOverlayMenuItem0, a a0) {
        A.checkNotNullParameter(toolbarOverlayMenuItem0, "menu");
        A.checkNotNullParameter(a0, "onClickAction");
        super();
        this.menu = toolbarOverlayMenuItem0;
        this.onClickAction = a0;
    }

    public final ToolbarOverlayMenuItem component1() {
        return this.menu;
    }

    public final a component2() {
        return this.onClickAction;
    }

    public final ExtraCandidateItem copy(ToolbarOverlayMenuItem toolbarOverlayMenuItem0, a a0) {
        A.checkNotNullParameter(toolbarOverlayMenuItem0, "menu");
        A.checkNotNullParameter(a0, "onClickAction");
        return new ExtraCandidateItem(toolbarOverlayMenuItem0, a0);
    }

    public static ExtraCandidateItem copy$default(ExtraCandidateItem extraCandidateItem0, ToolbarOverlayMenuItem toolbarOverlayMenuItem0, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            toolbarOverlayMenuItem0 = extraCandidateItem0.menu;
        }
        if((v & 2) != 0) {
            a0 = extraCandidateItem0.onClickAction;
        }
        return extraCandidateItem0.copy(toolbarOverlayMenuItem0, a0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ExtraCandidateItem)) {
            return false;
        }
        return A.areEqual(this.menu, ((ExtraCandidateItem)object0).menu) ? A.areEqual(this.onClickAction, ((ExtraCandidateItem)object0).onClickAction) : false;
    }

    public final ToolbarOverlayMenuItem getMenu() {
        return this.menu;
    }

    public final a getOnClickAction() {
        return this.onClickAction;
    }

    @Override
    public int hashCode() {
        return this.onClickAction.hashCode() + this.menu.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ExtraCandidateItem(menu=" + this.menu + ", onClickAction=" + this.onClickAction + ")";
    }
}

