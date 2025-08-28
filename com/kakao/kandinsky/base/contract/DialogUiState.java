package com.kakao.kandinsky.base.contract;

import B.e;
import U7.a;
import androidx.compose.animation.j0;
import com.kakao.kandinsky.core.designsystem.R.string;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0003\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001A\u00020\u0002\u0012\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ\u0010\u0010\f\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000BJ\u0016\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000EJ4\u0010\u000F\u001A\u00020\u00002\b\b\u0003\u0010\u0003\u001A\u00020\u00022\b\b\u0003\u0010\u0004\u001A\u00020\u00022\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000F\u0010\u0010J\u0010\u0010\u0012\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000BJ\u001A\u0010\u0017\u001A\u00020\u00162\b\u0010\u0015\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001A\u0004\b\u001A\u0010\u000BR\u0017\u0010\u0004\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001A\u0004\b\u001B\u0010\u000BR\u001D\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001C\u001A\u0004\b\u001D\u0010\u000E¨\u0006\u001E"}, d2 = {"Lcom/kakao/kandinsky/base/contract/DialogUiState;", "", "", "titleResId", "messageResId", "Lkotlin/Function0;", "Lkotlin/L;", "onConfirm", "<init>", "(IILU7/a;)V", "component1", "()I", "component2", "component3", "()LU7/a;", "copy", "(IILU7/a;)Lcom/kakao/kandinsky/base/contract/DialogUiState;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getTitleResId", "getMessageResId", "LU7/a;", "getOnConfirm", "base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DialogUiState {
    public static final int $stable;
    private final int messageResId;
    private final a onConfirm;
    private final int titleResId;

    public DialogUiState() {
        this(0, 0, null, 7, null);
    }

    public DialogUiState(int v, int v1, a a0) {
        A.checkNotNullParameter(a0, "onConfirm");
        super();
        this.titleResId = v;
        this.messageResId = v1;
        this.onConfirm = a0;
    }

    public DialogUiState(int v, int v1, a a0, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = string.cancel_dialog_title;
        }
        if((v2 & 2) != 0) {
            v1 = string.cancel_dialog_message;
        }
        if((v2 & 4) != 0) {
            a0 = com.kakao.kandinsky.base.contract.DialogUiState.1.INSTANCE;
        }
        this(v, v1, a0);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.base.contract.DialogUiState.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.base.contract.DialogUiState.1 INSTANCE;

            static {
                com.kakao.kandinsky.base.contract.DialogUiState.1.INSTANCE = new com.kakao.kandinsky.base.contract.DialogUiState.1();
            }

            public com.kakao.kandinsky.base.contract.DialogUiState.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public final int component1() {
        return this.titleResId;
    }

    public final int component2() {
        return this.messageResId;
    }

    public final a component3() {
        return this.onConfirm;
    }

    public final DialogUiState copy(int v, int v1, a a0) {
        A.checkNotNullParameter(a0, "onConfirm");
        return new DialogUiState(v, v1, a0);
    }

    public static DialogUiState copy$default(DialogUiState dialogUiState0, int v, int v1, a a0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = dialogUiState0.titleResId;
        }
        if((v2 & 2) != 0) {
            v1 = dialogUiState0.messageResId;
        }
        if((v2 & 4) != 0) {
            a0 = dialogUiState0.onConfirm;
        }
        return dialogUiState0.copy(v, v1, a0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof DialogUiState)) {
            return false;
        }
        if(this.titleResId != ((DialogUiState)object0).titleResId) {
            return false;
        }
        return this.messageResId == ((DialogUiState)object0).messageResId ? A.areEqual(this.onConfirm, ((DialogUiState)object0).onConfirm) : false;
    }

    public final int getMessageResId() {
        return this.messageResId;
    }

    public final a getOnConfirm() {
        return this.onConfirm;
    }

    public final int getTitleResId() {
        return this.titleResId;
    }

    @Override
    public int hashCode() {
        return this.onConfirm.hashCode() + j0.c(this.messageResId, this.titleResId * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.t(this.titleResId, this.messageResId, "DialogUiState(titleResId=", ", messageResId=", ", onConfirm=");
        stringBuilder0.append(this.onConfirm);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

