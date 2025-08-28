package com.kakao.kandinsky.designsystem.common;

import U7.p;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u0004B!\u0012\u0018\u0010\u0006\u001A\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\'\u0010\u000B\u001A\u00020\n2\u0018\u0010\t\u001A\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005¢\u0006\u0004\b\u000B\u0010\bJ\u001D\u0010\u000E\u001A\u00028\u00022\u0006\u0010\f\u001A\u00028\u00002\u0006\u0010\r\u001A\u00028\u0001¢\u0006\u0004\b\u000E\u0010\u000FR(\u0010\u0006\u001A\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00058\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/designsystem/common/FunctionState2;", "P1", "P2", "R", "", "Lkotlin/Function2;", "value", "<init>", "(LU7/p;)V", "onClick", "Lkotlin/L;", "update", "p1", "p2", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "LU7/p;", "designsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
final class FunctionState2 {
    private p value;

    public FunctionState2(p p0) {
        A.checkNotNullParameter(p0, "value");
        super();
        this.value = p0;
    }

    public final Object invoke(Object object0, Object object1) {
        return this.value.invoke(object0, object1);
    }

    public final void update(p p0) {
        A.checkNotNullParameter(p0, "onClick");
        this.value = p0;
    }
}

