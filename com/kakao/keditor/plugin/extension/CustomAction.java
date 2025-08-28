package com.kakao.keditor.plugin.extension;

import B.e;
import U7.a;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ\u0010\u0010\f\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000BJ\u0016\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000EJ4\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000F\u0010\u0010J\u0010\u0010\u0012\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000BJ\u001A\u0010\u0017\u001A\u00020\u00162\b\u0010\u0015\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001A\u0004\b\u001A\u0010\u000BR\u0017\u0010\u0004\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001A\u0004\b\u001B\u0010\u000BR\u001D\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001C\u001A\u0004\b\u001D\u0010\u000E¨\u0006\u001E"}, d2 = {"Lcom/kakao/keditor/plugin/extension/CustomAction;", "", "", "actionIdRes", "actionNameRes", "Lkotlin/Function0;", "Lkotlin/L;", "action", "<init>", "(IILU7/a;)V", "component1", "()I", "component2", "component3", "()LU7/a;", "copy", "(IILU7/a;)Lcom/kakao/keditor/plugin/extension/CustomAction;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getActionIdRes", "getActionNameRes", "LU7/a;", "getAction", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CustomAction {
    private final a action;
    private final int actionIdRes;
    private final int actionNameRes;

    public CustomAction(int v, int v1, a a0) {
        A.checkNotNullParameter(a0, "action");
        super();
        this.actionIdRes = v;
        this.actionNameRes = v1;
        this.action = a0;
    }

    public final int component1() {
        return this.actionIdRes;
    }

    public final int component2() {
        return this.actionNameRes;
    }

    public final a component3() {
        return this.action;
    }

    public final CustomAction copy(int v, int v1, a a0) {
        A.checkNotNullParameter(a0, "action");
        return new CustomAction(v, v1, a0);
    }

    public static CustomAction copy$default(CustomAction customAction0, int v, int v1, a a0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = customAction0.actionIdRes;
        }
        if((v2 & 2) != 0) {
            v1 = customAction0.actionNameRes;
        }
        if((v2 & 4) != 0) {
            a0 = customAction0.action;
        }
        return customAction0.copy(v, v1, a0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CustomAction)) {
            return false;
        }
        if(this.actionIdRes != ((CustomAction)object0).actionIdRes) {
            return false;
        }
        return this.actionNameRes == ((CustomAction)object0).actionNameRes ? A.areEqual(this.action, ((CustomAction)object0).action) : false;
    }

    public final a getAction() {
        return this.action;
    }

    public final int getActionIdRes() {
        return this.actionIdRes;
    }

    public final int getActionNameRes() {
        return this.actionNameRes;
    }

    @Override
    public int hashCode() {
        return this.action.hashCode() + j0.c(this.actionNameRes, this.actionIdRes * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.t(this.actionIdRes, this.actionNameRes, "CustomAction(actionIdRes=", ", actionNameRes=", ", action=");
        stringBuilder0.append(this.action);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

