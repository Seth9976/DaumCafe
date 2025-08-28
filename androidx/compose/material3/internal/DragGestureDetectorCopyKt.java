package androidx.compose.material3.internal;

import O.i;
import U7.p;
import androidx.compose.ui.input.pointer.M;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.x;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.platform.F1;
import java.util.List;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.r;

public abstract class DragGestureDetectorCopyKt {
    public static final float a;

    static {
        DragGestureDetectorCopyKt.a = 0.006944f;
    }

    public static final Object awaitHorizontalPointerSlopOrCancellation-gDDlDlE(c c0, long v, int v1, p p0, d d0) {
        Object object7;
        Object object5;
        float f4;
        Ref.LongRef ref$LongRef2;
        Ref.LongRef ref$LongRef1;
        c c1;
        float f1;
        p p1;
        float f;
        androidx.compose.material3.internal.DragGestureDetectorCopyKt.awaitHorizontalPointerSlopOrCancellation.1 dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10;
        if(d0 instanceof androidx.compose.material3.internal.DragGestureDetectorCopyKt.awaitHorizontalPointerSlopOrCancellation.1) {
            dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10 = (androidx.compose.material3.internal.DragGestureDetectorCopyKt.awaitHorizontalPointerSlopOrCancellation.1)d0;
            int v2 = dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.label;
            if((v2 & 0x80000000) == 0) {
                dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10 = new ContinuationImpl(d0) {
                    float F$0;
                    float F$1;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DragGestureDetectorCopyKt.awaitHorizontalPointerSlopOrCancellation-gDDlDlE(null, 0L, 0, null, this);
                    }
                };
            }
            else {
                dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10 = new ContinuationImpl(d0) {
                float F$0;
                float F$1;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DragGestureDetectorCopyKt.awaitHorizontalPointerSlopOrCancellation-gDDlDlE(null, 0L, 0, null, this);
                }
            };
        }
        Object object0 = dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                List list0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent().getChanges();
                int v3 = list0.size();
                for(int v4 = 0; true; ++v4) {
                    Object object2 = null;
                    if(v4 >= v3) {
                        break;
                    }
                    Object object3 = list0.get(v4);
                    if(x.equals-impl0(((y)object3).getId-J3iCeTQ(), v)) {
                        object2 = object3;
                        break;
                    }
                }
                if(((y)object2) != null && ((y)object2).getPressed()) {
                    f = DragGestureDetectorCopyKt.pointerSlop-E8SPZFQ(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getViewConfiguration(), v1);
                    Ref.LongRef ref$LongRef0 = new Ref.LongRef();
                    ref$LongRef0.element = v;
                    p1 = p0;
                    f1 = 0.0f;
                    c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                    ref$LongRef1 = ref$LongRef0;
                    goto label_59;
                }
                break;
            }
            case 1: {
                float f2 = dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.F$1;
                float f3 = dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.F$0;
                ref$LongRef2 = (Ref.LongRef)dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$2;
                c1 = (c)dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$1;
                p p2 = (p)dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                f4 = f3;
                f1 = f2;
                p1 = p2;
                goto label_72;
            }
            case 2: {
                float f5 = dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.F$1;
                float f6 = dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.F$0;
                y y0 = (y)dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$3;
                Ref.LongRef ref$LongRef3 = (Ref.LongRef)dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$2;
                c c2 = (c)dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$1;
                p p3 = (p)dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                ref$LongRef1 = ref$LongRef3;
                float f7 = f6;
                f1 = f5;
                p1 = p3;
                while(true) {
                    if(y0.isConsumed()) {
                        break alab1;
                    }
                    f = f7;
                    c1 = c2;
                label_59:
                    dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$0 = p1;
                    dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$1 = c1;
                    dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$2 = ref$LongRef1;
                    dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$3 = null;
                    dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.F$0 = f;
                    dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.F$1 = f1;
                    dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.label = 1;
                    Object object4 = c.awaitPointerEvent$default(c1, null, dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10, 1, null);
                    if(object4 == object1) {
                        return object1;
                    }
                    f4 = f;
                    ref$LongRef2 = ref$LongRef1;
                    object0 = object4;
                label_72:
                    f7 = f4;
                    List list1 = ((m)object0).getChanges();
                    int v5 = list1.size();
                    int v6 = 0;
                    while(true) {
                        object5 = null;
                        if(v6 < v5) {
                            Object object6 = list1.get(v6);
                            if(x.equals-impl0(((y)object6).getId-J3iCeTQ(), ref$LongRef2.element)) {
                                object5 = object6;
                            }
                            else {
                                ++v6;
                                continue;
                            }
                        }
                        break;
                    }
                    A.checkNotNull(object5);
                    if(!((y)object5).isConsumed()) {
                        if(n.changedToUpIgnoreConsumed(((y)object5))) {
                            List list2 = ((m)object0).getChanges();
                            int v7 = list2.size();
                            int v8 = 0;
                            while(true) {
                                object7 = null;
                                if(v8 < v7) {
                                    Object object8 = list2.get(v8);
                                    if(((y)object8).getPressed()) {
                                        object7 = object8;
                                    }
                                    else {
                                        ++v8;
                                        continue;
                                    }
                                }
                                break;
                            }
                            if(((y)object7) != null) {
                                ref$LongRef2.element = ((y)object7).getId-J3iCeTQ();
                                ref$LongRef1 = ref$LongRef2;
                                f = f7;
                                goto label_59;
                            }
                        }
                        else {
                            f1 += i.getX-impl(((y)object5).getPosition-F1C5BW0()) - i.getX-impl(((y)object5).getPreviousPosition-F1C5BW0());
                            if(Math.abs(f1) < f7) {
                                dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$0 = p1;
                                dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$1 = c1;
                                dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$2 = ref$LongRef2;
                                dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.L$3 = (y)object5;
                                dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.F$0 = f7;
                                dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.F$1 = f1;
                                dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10.label = 2;
                                c2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1;
                                if(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).awaitPointerEvent(PointerEventPass.Final, dragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$10) == object1) {
                                    return object1;
                                }
                                ref$LongRef1 = ref$LongRef2;
                                y0 = (y)object5;
                                continue;
                            }
                            else {
                                p1.invoke(((y)object5), O7.a.boxFloat(f1 - Math.signum(f1) * f7));
                                if(!((y)object5).isConsumed()) {
                                    ref$LongRef1 = ref$LongRef2;
                                    f = f7;
                                    f1 = 0.0f;
                                    goto label_59;
                                }
                                return (y)object5;
                            }
                        }
                    }
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return null;
    }

    // 去混淆评级： 低(20)
    public static final float pointerSlop-E8SPZFQ(F1 f10, int v) {
        return M.equals-impl0(v, M.Companion.getMouse-T8wyACA()) ? f10.getTouchSlop() * DragGestureDetectorCopyKt.a : f10.getTouchSlop();
    }
}

