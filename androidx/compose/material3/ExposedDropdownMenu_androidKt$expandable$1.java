package androidx.compose.material3;

import O7.d;
import U7.a;
import U7.p;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$1", f = "ExposedDropdownMenu.android.kt", i = {}, l = {0x592}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/H;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/H;)V"}, k = 3, mv = {1, 8, 0})
final class ExposedDropdownMenu_androidKt.expandable.1 extends SuspendLambda implements p {
    final String $anchorType;
    final a $onExpandedChange;
    private Object L$0;
    int label;

    public ExposedDropdownMenu_androidKt.expandable.1(String s, a a0, kotlin.coroutines.d d0) {
        this.$anchorType = s;
        this.$onExpandedChange = a0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new ExposedDropdownMenu_androidKt.expandable.1(this.$anchorType, this.$onExpandedChange, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(H h0, kotlin.coroutines.d d0) {
        return ((ExposedDropdownMenu_androidKt.expandable.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                H h0 = (H)this.L$0;
                androidx.compose.material3.ExposedDropdownMenu_androidKt.expandable.1.1 exposedDropdownMenu_androidKt$expandable$1$10 = new p(this.$onExpandedChange, null) {
                    final String $anchorType;
                    final a $onExpandedChange;
                    private Object L$0;
                    int label;

                    {
                        this.$anchorType = s;
                        this.$onExpandedChange = a0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.material3.ExposedDropdownMenu_androidKt.expandable.1.1(this.$anchorType, this.$onExpandedChange, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(c c0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.material3.ExposedDropdownMenu_androidKt.expandable.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        c c0;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                c0 = (c)this.L$0;
                                this.L$0 = c0;
                                this.label = 1;
                                object0 = TapGestureDetectorKt.awaitFirstDown$default(c0, false, PointerEventPass.Initial, this, 1, null);
                                if(object0 == object1) {
                                    return object1;
                                }
                                goto label_12;
                            }
                            case 1: {
                                c0 = (c)this.L$0;
                                r.throwOnFailure(object0);
                            label_12:
                                String s = Y0.Companion.getSecondaryEditable-Mg6Rgbw();
                                if(Y0.equals-impl0(this.$anchorType, s)) {
                                    ((y)object0).consume();
                                }
                                this.L$0 = null;
                                this.label = 2;
                                object0 = TapGestureDetectorKt.waitForUpOrCancellation(c0, PointerEventPass.Initial, this);
                                if(object0 == object1) {
                                    return object1;
                                }
                                goto label_21;
                            }
                            case 2: {
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        r.throwOnFailure(object0);
                    label_21:
                        if(((y)object0) != null) {
                            this.$onExpandedChange.invoke();
                        }
                        return L.INSTANCE;
                    }
                };
                this.label = 1;
                return ForEachGestureKt.awaitEachGesture(h0, exposedDropdownMenu_androidKt$expandable$1$10, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

