package com.kakao.kandinsky.textedit.contract;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0081\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001A\u00028\u0000\u0012\u0014\b\u0002\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001A\u00028\u0000HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001C\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ6\u0010\r\u001A\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001A\u00028\u00002\u0014\b\u0002\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0010\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001A\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001A\u0010\u0017\u001A\u00020\u00162\b\u0010\u0015\u001A\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001A\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001A\u0004\b\u001A\u0010\nR#\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001B\u001A\u0004\b\u001C\u0010\f¨\u0006\u001D"}, d2 = {"Lcom/kakao/kandinsky/textedit/contract/InputState;", "T", "", "value", "Lkotlin/Function1;", "Lkotlin/L;", "onChange", "<init>", "(Ljava/lang/Object;LU7/l;)V", "component1", "()Ljava/lang/Object;", "component2", "()LU7/l;", "copy", "(Ljava/lang/Object;LU7/l;)Lcom/kakao/kandinsky/textedit/contract/InputState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "getValue", "LU7/l;", "getOnChange", "textedit_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class InputState {
    public static final int $stable;
    private final l onChange;
    private final Object value;

    public InputState(Object object0, l l0) {
        A.checkNotNullParameter(l0, "onChange");
        super();
        this.value = object0;
        this.onChange = l0;
    }

    public InputState(Object object0, l l0, int v, s s0) {
        if((v & 2) != 0) {
            l0 = com.kakao.kandinsky.textedit.contract.InputState.1.INSTANCE;
        }
        this(object0, l0);

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001A\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.textedit.contract.InputState.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.textedit.contract.InputState.1 INSTANCE;

            static {
                com.kakao.kandinsky.textedit.contract.InputState.1.INSTANCE = new com.kakao.kandinsky.textedit.contract.InputState.1();
            }

            public com.kakao.kandinsky.textedit.contract.InputState.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return L.INSTANCE;
            }

            public final void invoke(Object object0) {
            }
        }

    }

    public final Object component1() {
        return this.value;
    }

    public final l component2() {
        return this.onChange;
    }

    public final InputState copy(Object object0, l l0) {
        A.checkNotNullParameter(l0, "onChange");
        return new InputState(object0, l0);
    }

    public static InputState copy$default(InputState inputState0, Object object0, l l0, int v, Object object1) {
        if((v & 1) != 0) {
            object0 = inputState0.value;
        }
        if((v & 2) != 0) {
            l0 = inputState0.onChange;
        }
        return inputState0.copy(object0, l0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof InputState)) {
            return false;
        }
        return A.areEqual(this.value, ((InputState)object0).value) ? A.areEqual(this.onChange, ((InputState)object0).onChange) : false;
    }

    public final l getOnChange() {
        return this.onChange;
    }

    public final Object getValue() {
        return this.value;
    }

    @Override
    public int hashCode() {
        return this.value == null ? this.onChange.hashCode() : this.onChange.hashCode() + this.value.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "InputState(value=" + this.value + ", onChange=" + this.onChange + ")";
    }
}

