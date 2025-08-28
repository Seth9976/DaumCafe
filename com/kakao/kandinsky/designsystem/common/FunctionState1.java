package com.kakao.kandinsky.designsystem.common;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u001B\u0012\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001A\u00020\t2\u0012\u0010\b\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\n\u0010\u0007J\u0015\u0010\f\u001A\u00028\u00012\u0006\u0010\u000B\u001A\u00028\u0000¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0005\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/designsystem/common/FunctionState1;", "P", "R", "", "Lkotlin/Function1;", "value", "<init>", "(LU7/l;)V", "onClick", "Lkotlin/L;", "update", "p", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;", "LU7/l;", "designsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
final class FunctionState1 {
    private l value;

    public FunctionState1(l l0) {
        A.checkNotNullParameter(l0, "value");
        super();
        this.value = l0;
    }

    public final Object invoke(Object object0) {
        return this.value.invoke(object0);
    }

    public final void update(l l0) {
        A.checkNotNullParameter(l0, "onClick");
        this.value = l0;
    }
}

