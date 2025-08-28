package com.kakao.kandinsky.designsystem.common;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.reflect.h;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001A#\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004\u001A5\u0010\u0003\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\u0006\"\u0004\b\u0000\u0010\u00052\u0012\u0010\u0002\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\u0006H\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0007\u001AG\u0010\u0003\u001A\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00010\n\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\t2\u0018\u0010\u0002\u001A\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00010\nH\u0007\u00A2\u0006\u0004\b\u0003\u0010\u000B\u001A)\u0010\r\u001A\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0007\u00A2\u0006\u0004\b\r\u0010\u0004\u001A;\u0010\r\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\f2\u0012\u0010\u0002\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0007\u00A2\u0006\u0004\b\r\u0010\u0007\u001AM\u0010\r\u001A\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\n\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\t\"\u0004\b\u0002\u0010\f2\u0018\u0010\u0002\u001A\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\nH\u0007\u00A2\u0006\u0004\b\r\u0010\u000B\u00A8\u0006\u0012\u00B2\u0006\u0012\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00010\u000E8\nX\u008A\u0084\u0002\u00B2\u0006\u001E\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\u0010\"\u0004\b\u0000\u0010\u00058\nX\u008A\u0084\u0002\u00B2\u0006*\u0010\u000F\u001A\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00010\u0011\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\t8\nX\u008A\u0084\u0002\u00B2\u0006\u0018\u0010\u000F\u001A\b\u0012\u0004\u0012\u00028\u00000\u000E\"\u0004\b\u0000\u0010\f8\nX\u008A\u0084\u0002\u00B2\u0006$\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\f8\nX\u008A\u0084\u0002\u00B2\u00060\u0010\u000F\u001A\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0011\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\t\"\u0004\b\u0002\u0010\f8\nX\u008A\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "Lkotlin/L;", "newValue", "skippableLambda", "(LU7/a;Landroidx/compose/runtime/o;I)LU7/a;", "P", "Lkotlin/Function1;", "(LU7/l;Landroidx/compose/runtime/o;I)LU7/l;", "P1", "P2", "Lkotlin/Function2;", "(LU7/p;Landroidx/compose/runtime/o;I)LU7/p;", "R", "skippableReturnLambda", "Lcom/kakao/kandinsky/designsystem/common/FunctionState;", "event", "Lcom/kakao/kandinsky/designsystem/common/FunctionState1;", "Lcom/kakao/kandinsky/designsystem/common/FunctionState2;", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class FunctionStateKt {
    public static final a skippableLambda(a a0, o o0, int v) {
        A.checkNotNullParameter(a0, "newValue");
        ((s)o0).startReplaceGroup(0xB2DC8269);
        ((s)o0).startReplaceGroup(-2007345089);
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = S1.mutableStateOf$default(new FunctionState(a0), null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        ((FunctionState)((D0)object0).getValue()).update(a0);
        FunctionState functionState0 = FunctionStateKt.skippableLambda$lambda$2(((D0)object0));
        ((s)o0).startReplaceGroup(-2007344980);
        boolean z = ((s)o0).changed(functionState0);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == n0.getEmpty()) {
            object1 = new a(functionState0) {
                {
                    super(0, object0, FunctionState.class, "invoke", "invoke()Ljava/lang/Object;", 0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    ((FunctionState)this.receiver).invoke();
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        ((s)o0).endReplaceGroup();
        ((s)o0).endReplaceGroup();
        return (a)(((h)object1));
    }

    public static final l skippableLambda(l l0, o o0, int v) {
        A.checkNotNullParameter(l0, "newValue");
        ((s)o0).startReplaceGroup(0x8F6C7CAB);
        ((s)o0).startReplaceGroup(-2007344872);
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = S1.mutableStateOf$default(new FunctionState1(l0), null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        ((FunctionState1)((D0)object0).getValue()).update(l0);
        FunctionState1 functionState10 = FunctionStateKt.skippableLambda$lambda$6(((D0)object0));
        ((s)o0).startReplaceGroup(-2007344762);
        boolean z = ((s)o0).changed(functionState10);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == n0.getEmpty()) {
            object1 = new l(functionState10) {
                {
                    super(1, object0, FunctionState1.class, "invoke", "invoke(Ljava/lang/Object;)Ljava/lang/Object;", 0);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(object0);
                    return L.INSTANCE;
                }

                public final void invoke(Object object0) {
                    ((FunctionState1)this.receiver).invoke(object0);
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        ((s)o0).endReplaceGroup();
        ((s)o0).endReplaceGroup();
        return (l)(((h)object1));
    }

    public static final p skippableLambda(p p0, o o0, int v) {
        A.checkNotNullParameter(p0, "newValue");
        ((s)o0).startReplaceGroup(0x6BFC76ED);
        ((s)o0).startReplaceGroup(-2007344638);
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = S1.mutableStateOf$default(new FunctionState2(p0), null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        ((FunctionState2)((D0)object0).getValue()).update(p0);
        FunctionState2 functionState20 = FunctionStateKt.skippableLambda$lambda$10(((D0)object0));
        ((s)o0).startReplaceGroup(-2007344528);
        boolean z = ((s)o0).changed(functionState20);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == n0.getEmpty()) {
            object1 = new p(functionState20) {
                {
                    super(2, object0, FunctionState2.class, "invoke", "invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(object0, object1);
                    return L.INSTANCE;
                }

                public final void invoke(Object object0, Object object1) {
                    ((FunctionState2)this.receiver).invoke(object0, object1);
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        ((s)o0).endReplaceGroup();
        ((s)o0).endReplaceGroup();
        return (p)(((h)object1));
    }

    private static final FunctionState2 skippableLambda$lambda$10(D0 d00) {
        return (FunctionState2)d00.getValue();
    }

    private static final FunctionState skippableLambda$lambda$2(D0 d00) {
        return (FunctionState)d00.getValue();
    }

    private static final FunctionState1 skippableLambda$lambda$6(D0 d00) {
        return (FunctionState1)d00.getValue();
    }

    public static final a skippableReturnLambda(a a0, o o0, int v) {
        A.checkNotNullParameter(a0, "newValue");
        ((s)o0).startReplaceGroup(0x857F59F9);
        ((s)o0).startReplaceGroup(-247273014);
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = S1.mutableStateOf$default(new FunctionState(a0), null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        ((FunctionState)((D0)object0).getValue()).update(a0);
        FunctionState functionState0 = FunctionStateKt.skippableReturnLambda$lambda$14(((D0)object0));
        ((s)o0).startReplaceGroup(-247272905);
        boolean z = ((s)o0).changed(functionState0);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == n0.getEmpty()) {
            object1 = new a(functionState0) {
                {
                    super(0, object0, FunctionState.class, "invoke", "invoke()Ljava/lang/Object;", 0);
                }

                @Override  // U7.a
                public final Object invoke() {
                    return ((FunctionState)this.receiver).invoke();
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        ((s)o0).endReplaceGroup();
        ((s)o0).endReplaceGroup();
        return (a)(((h)object1));
    }

    public static final l skippableReturnLambda(l l0, o o0, int v) {
        A.checkNotNullParameter(l0, "newValue");
        ((s)o0).startReplaceGroup(0x620F543B);
        ((s)o0).startReplaceGroup(0xF142EAA6);
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = S1.mutableStateOf$default(new FunctionState1(l0), null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        ((FunctionState1)((D0)object0).getValue()).update(l0);
        FunctionState1 functionState10 = FunctionStateKt.skippableReturnLambda$lambda$18(((D0)object0));
        ((s)o0).startReplaceGroup(0xF142EB14);
        boolean z = ((s)o0).changed(functionState10);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == n0.getEmpty()) {
            object1 = new l(functionState10) {
                {
                    super(1, object0, FunctionState1.class, "invoke", "invoke(Ljava/lang/Object;)Ljava/lang/Object;", 0);
                }

                @Override  // U7.l
                public final Object invoke(Object object0) {
                    return ((FunctionState1)this.receiver).invoke(object0);
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        ((s)o0).endReplaceGroup();
        ((s)o0).endReplaceGroup();
        return (l)(((h)object1));
    }

    public static final p skippableReturnLambda(p p0, o o0, int v) {
        A.checkNotNullParameter(p0, "newValue");
        ((s)o0).startReplaceGroup(1050627709);
        ((s)o0).startReplaceGroup(0xF142EB93);
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = S1.mutableStateOf$default(new FunctionState2(p0), null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        ((FunctionState2)((D0)object0).getValue()).update(p0);
        FunctionState2 functionState20 = FunctionStateKt.skippableReturnLambda$lambda$22(((D0)object0));
        ((s)o0).startReplaceGroup(0xF142EC01);
        boolean z = ((s)o0).changed(functionState20);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == n0.getEmpty()) {
            object1 = new p(functionState20) {
                {
                    super(2, object0, FunctionState2.class, "invoke", "invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
                }

                @Override  // U7.p
                public final Object invoke(Object object0, Object object1) {
                    return ((FunctionState2)this.receiver).invoke(object0, object1);
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        ((s)o0).endReplaceGroup();
        ((s)o0).endReplaceGroup();
        return (p)(((h)object1));
    }

    private static final FunctionState skippableReturnLambda$lambda$14(D0 d00) {
        return (FunctionState)d00.getValue();
    }

    private static final FunctionState1 skippableReturnLambda$lambda$18(D0 d00) {
        return (FunctionState1)d00.getValue();
    }

    private static final FunctionState2 skippableReturnLambda$lambda$22(D0 d00) {
        return (FunctionState2)d00.getValue();
    }
}

