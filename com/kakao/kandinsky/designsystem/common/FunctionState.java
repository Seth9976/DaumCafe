package com.kakao.kandinsky.designsystem.common;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001B\u0010\t\u001A\u00020\b2\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\t\u0010\u0006J\r\u0010\n\u001A\u00028\u0000¢\u0006\u0004\b\n\u0010\u000BR\u001C\u0010\u0004\u001A\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0004\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/kandinsky/designsystem/common/FunctionState;", "R", "", "Lkotlin/Function0;", "value", "<init>", "(LU7/a;)V", "onClick", "Lkotlin/L;", "update", "invoke", "()Ljava/lang/Object;", "LU7/a;", "designsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
final class FunctionState {
    private a value;

    public FunctionState(a a0) {
        A.checkNotNullParameter(a0, "value");
        super();
        this.value = a0;
    }

    public final Object invoke() {
        return this.value.invoke();
    }

    public final void update(a a0) {
        A.checkNotNullParameter(a0, "onClick");
        this.value = a0;
    }
}

