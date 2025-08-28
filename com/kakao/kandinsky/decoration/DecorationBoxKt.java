package com.kakao.kandinsky.decoration;

import O.i;
import O.l;
import U7.a;
import U7.p;
import U7.q;
import U7.s;
import android.graphics.Matrix;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.kakao.kandinsky.designsystem.common.FunctionStateKt;
import com.kakao.kandinsky.designsystem.common.ModifierKt;
import com.kakao.kandinsky.designsystem.util.OffsetExtensionKt;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\u001An\u0010\u0012\u001A\u00020\u000E\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00028\u00002\u0006\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\b2\u0006\u0010\n\u001A\u00020\b2\f\u0010\f\u001A\b\u0012\u0004\u0012\u00028\u00000\u000B2\u0012\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000E0\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001Az\u0010\u0018\u001A\u00020\u000E\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00028\u00002\u0006\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\b2\u0006\u0010\n\u001A\u00020\b2\f\u0010\f\u001A\b\u0012\u0004\u0012\u00028\u00000\u000B2\u001E\u0010\u000F\u001A\u001A\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000E0\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006 ²\u0006\u0014\u0010\u001A\u001A\u00020\u0019\"\u0004\b\u0000\u0010\u00008\n@\nX\u008A\u008E\u0002²\u0006\u0014\u0010\u001B\u001A\u00020\u0019\"\u0004\b\u0000\u0010\u00008\n@\nX\u008A\u008E\u0002²\u0006\u0012\u0010\u001D\u001A\u00020\u001C\"\u0004\b\u0000\u0010\u00008\nX\u008A\u0084\u0002²\u0006\u0012\u0010\u001E\u001A\u00020\u001C\"\u0004\b\u0000\u0010\u00008\nX\u008A\u0084\u0002²\u0006\u0012\u0010\u001F\u001A\u00020\u0015\"\u0004\b\u0000\u0010\u00008\nX\u008A\u0084\u0002²\u0006\u0012\u0010\u0003\u001A\u00028\u0000\"\u0004\b\u0000\u0010\u00008\nX\u008A\u0084\u0002"}, d2 = {"T", "Lcom/kakao/kandinsky/decoration/DecorationStatus;", "status", "decoration", "LO/r;", "size", "LO/l;", "displayRect", "Landroid/graphics/Matrix;", "displayInvertMatrix", "decorationMatrix", "Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "decorationController", "Lkotlin/Function1;", "Lkotlin/L;", "content", "DecorationBox-vzil-yM", "(Lcom/kakao/kandinsky/decoration/DecorationStatus;Ljava/lang/Object;JLO/l;Landroid/graphics/Matrix;Landroid/graphics/Matrix;Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;LU7/q;Landroidx/compose/runtime/o;II)V", "DecorationBox", "Lkotlin/Function3;", "Landroidx/compose/ui/w;", "Lcom/kakao/kandinsky/decoration/DecorationRect;", "BasicDecorationBox-vzil-yM", "(Lcom/kakao/kandinsky/decoration/DecorationStatus;Ljava/lang/Object;JLO/l;Landroid/graphics/Matrix;Landroid/graphics/Matrix;Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;LU7/s;Landroidx/compose/runtime/o;II)V", "BasicDecorationBox", "LO/i;", "transitionOffset", "scaleAndRotateOffset", "", "isDragging", "isInDisplayRect", "decorationRect", "decoration_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class DecorationBoxKt {
    public static final void BasicDecorationBox-vzil-yM(DecorationStatus decorationStatus0, Object object0, long v, l l0, Matrix matrix0, Matrix matrix1, DecorationControllerInterface decorationControllerInterface0, s s0, o o0, int v1, int v2) {
        D0 d02;
        a2 a23;
        a2 a22;
        a2 a21;
        w w0;
        DecorationVisibility decorationVisibility0;
        int v6;
        D0 d01;
        DecorationStatus decorationStatus2;
        Matrix matrix3;
        D0 d00;
        int v3;
        Matrix matrix2;
        A.checkNotNullParameter(decorationStatus0, "status");
        A.checkNotNullParameter(matrix1, "decorationMatrix");
        A.checkNotNullParameter(decorationControllerInterface0, "decorationController");
        A.checkNotNullParameter(s0, "content");
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xEFF61E91);
        l l1 = (v2 & 8) == 0 ? l0 : l.Companion.getZero();
        if((v2 & 16) == 0) {
            matrix2 = matrix0;
            v3 = v1;
        }
        else {
            matrix2 = new Matrix();
            v3 = 0xFFFF1FFF & v1;
        }
        androidx.compose.runtime.s s1 = (androidx.compose.runtime.s)o1;
        s1.startReplaceGroup(0x96F03D82);
        Object object1 = s1.rememberedValue();
        n n0 = o.Companion;
        if(object1 == n0.getEmpty()) {
            object1 = S1.mutableStateOf$default(i.box-impl(i.Companion.getZero-F1C5BW0()), null, 2, null);
            s1.updateRememberedValue(object1);
        }
        s1.endReplaceGroup();
        s1.startReplaceGroup(0x96F03DCB);
        Object object2 = s1.rememberedValue();
        if(object2 == n0.getEmpty()) {
            object2 = S1.mutableStateOf$default(i.box-impl(i.Companion.getZero-F1C5BW0()), null, 2, null);
            s1.updateRememberedValue(object2);
        }
        s1.endReplaceGroup();
        s1.startReplaceGroup(0x96F03E14);
        DecorationStatus decorationStatus1 = DecorationStatus.Enabled;
        boolean z = true;
        if(decorationStatus0 == decorationStatus1 || decorationStatus0 == DecorationStatus.Selected) {
            s1.startReplaceGroup(0x96F03E83);
            Object object3 = s1.rememberedValue();
            if(object3 == n0.getEmpty()) {
                object3 = N1.derivedStateOf(new a(((D0)object1)) {
                    final D0 $transitionOffset$delegate;

                    {
                        this.$transitionOffset$delegate = d00;
                        super(0);
                    }

                    public final Boolean invoke() {
                        return Boolean.valueOf(!i.equals-impl0(DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$1(this.$transitionOffset$delegate), i.Companion.getZero-F1C5BW0()));
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                s1.updateRememberedValue(object3);
            }
            s1.endReplaceGroup();
            s1.startReplaceGroup(0x96F03EE6);
            int v4 = ((v1 & 0x380 ^ 0x180) <= 0x100 || !s1.changed(v)) && (v1 & 0x180) != 0x100 ? 0 : 1;
            int v5 = ((v1 & 0x1C00 ^ 0xC00) <= 0x800 || !s1.changed(l1)) && (v1 & 0xC00) != 0x800 ? 0 : 1;
            boolean z1 = s1.changed(matrix1);
            Object object4 = s1.rememberedValue();
            if((v4 | v5 | z1) != 0 || object4 == n0.getEmpty()) {
                d01 = (D0)object1;
                d00 = (D0)object2;
                decorationStatus2 = decorationStatus1;
                matrix3 = matrix2;
                v6 = v3;
                object4 = N1.derivedStateOf(new a(decorationControllerInterface0, v, l1, matrix1, d01) {
                    final DecorationControllerInterface $decorationController;
                    final Matrix $decorationMatrix;
                    final l $displayRect;
                    final long $size;
                    final D0 $transitionOffset$delegate;

                    {
                        this.$decorationController = decorationControllerInterface0;
                        this.$size = v;
                        this.$displayRect = l0;
                        this.$decorationMatrix = matrix0;
                        this.$transitionOffset$delegate = d00;
                        super(0);
                    }

                    public final Boolean invoke() {
                        long v = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$1(this.$transitionOffset$delegate);
                        return Boolean.valueOf(this.$decorationController.isInDisplayRect-v05aCt0(this.$size, this.$displayRect, this.$decorationMatrix, v));
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                s1.updateRememberedValue(object4);
            }
            else {
                d00 = (D0)object2;
                matrix3 = matrix2;
                decorationStatus2 = decorationStatus1;
                d01 = (D0)object1;
                v6 = v3;
            }
            s1.endReplaceGroup();
            if(DecorationBoxKt.BasicDecorationBox_vzil_yM$lambda$9(((a2)object4))) {
                decorationVisibility0 = DecorationVisibility.Visible;
                goto label_74;
            }
            if(DecorationBoxKt.BasicDecorationBox_vzil_yM$lambda$7(((a2)object3))) {
                decorationVisibility0 = DecorationVisibility.Dimmed;
                goto label_74;
            }
            decorationVisibility0 = DecorationVisibility.Gone;
        }
        else {
            decorationStatus2 = decorationStatus1;
            d01 = (D0)object1;
            d00 = (D0)object2;
            matrix3 = matrix2;
            v6 = v3;
            if(decorationStatus0 == DecorationStatus.OnlyView) {
                decorationVisibility0 = DecorationVisibility.Visible;
            }
            else if(decorationStatus0 == DecorationStatus.Disabled) {
                decorationVisibility0 = DecorationVisibility.Dimmed;
            }
            else {
                throw new NoWhenBranchMatchedException();
            }
        }
    label_74:
        s1.endReplaceGroup();
        EffectsKt.LaunchedEffect(decorationVisibility0, new p(decorationVisibility0, decorationControllerInterface0, object0, null) {
            final Object $decoration;
            final DecorationControllerInterface $decorationController;
            final DecorationVisibility $decorationVisibility;
            int label;

            {
                this.$decorationVisibility = decorationVisibility0;
                this.$decorationController = decorationControllerInterface0;
                this.$decoration = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.1(this.$decorationVisibility, this.$decorationController, this.$decoration, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(this.$decorationVisibility == DecorationVisibility.Gone) {
                    this.$decorationController.onOutOfImage(this.$decoration);
                }
                return L.INSTANCE;
            }
        }, s1, 0x40);
        if(decorationVisibility0 == DecorationVisibility.Gone) {
            u1 u10 = s1.endRestartGroup();
            if(u10 != null) {
                ((RecomposeScopeImpl)u10).updateScope(new p(decorationStatus0, object0, v, l1, matrix3, matrix1, decorationControllerInterface0, s0, v1, v2) {
                    final int $$changed;
                    final int $$default;
                    final s $content;
                    final Object $decoration;
                    final DecorationControllerInterface $decorationController;
                    final Matrix $decorationMatrix;
                    final Matrix $displayInvertMatrix;
                    final l $displayRect;
                    final long $size;
                    final DecorationStatus $status;

                    {
                        this.$status = decorationStatus0;
                        this.$decoration = object0;
                        this.$size = v;
                        this.$displayRect = l0;
                        this.$displayInvertMatrix = matrix0;
                        this.$decorationMatrix = matrix1;
                        this.$decorationController = decorationControllerInterface0;
                        this.$content = s0;
                        this.$$changed = v1;
                        this.$$default = v2;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((o)object0), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(o o0, int v) {
                        DecorationBoxKt.BasicDecorationBox-vzil-yM(this.$status, this.$decoration, this.$size, this.$displayRect, this.$displayInvertMatrix, this.$decorationMatrix, this.$decorationController, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                    }
                });
            }
            return;
        }
        s1.startReplaceGroup(0x96F0422D);
        boolean z2 = (v1 & 0x380 ^ 0x180) > 0x100 && s1.changed(v) || (v1 & 0x180) == 0x100;
        boolean z3 = s1.changed(matrix1);
        Object object5 = s1.rememberedValue();
        if((z2 | z3) != 0 || object5 == n0.getEmpty()) {
            object5 = N1.derivedStateOf(new a(v, matrix1, d01, d00) {
                final Matrix $decorationMatrix;
                final D0 $scaleAndRotateOffset$delegate;
                final long $size;
                final D0 $transitionOffset$delegate;

                {
                    this.$size = v;
                    this.$decorationMatrix = matrix0;
                    this.$transitionOffset$delegate = d00;
                    this.$scaleAndRotateOffset$delegate = d01;
                    super(0);
                }

                public final DecorationRect invoke() {
                    long v = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$1(this.$transitionOffset$delegate);
                    long v1 = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$4(this.$scaleAndRotateOffset$delegate);
                    return DecorationRectKt.calculateDecorationRect-XBZSM3c(this.$size, this.$decorationMatrix, v, v1);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            });
            s1.updateRememberedValue(object5);
        }
        s1.endReplaceGroup();
        a2 a20 = N1.rememberUpdatedState(object0, s1, v6 >> 3 & 14);
        s1.startReplaceGroup(0x96F0433E);
        if(decorationStatus0 == decorationStatus2 || decorationStatus0 == DecorationStatus.Selected) {
            t t0 = w.Companion;
            s1.startReplaceGroup(0x96F043B4);
            boolean z4 = (v1 & 0x380000 ^ 0x180000) > 0x100000 && s1.changed(decorationControllerInterface0) || (v1 & 0x180000) == 0x100000;
            boolean z5 = s1.changed(a20);
            int v7 = ((v1 & 14 ^ 6) <= 4 || !s1.changed(decorationStatus0)) && (v1 & 6) != 4 ? 0 : 1;
            Object object6 = s1.rememberedValue();
            if((z4 | z5 | v7) != 0 || object6 == n0.getEmpty()) {
                object6 = new p(decorationControllerInterface0, a20, decorationStatus0, null) {
                    final a2 $decoration$delegate;
                    final DecorationControllerInterface $decorationController;
                    final DecorationStatus $status;
                    private Object L$0;
                    int label;

                    {
                        this.$decorationController = decorationControllerInterface0;
                        this.$decoration$delegate = a20;
                        this.$status = decorationStatus0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.controllerModifier.1.1(this.$decorationController, this.$decoration$delegate, this.$status, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, d d0) {
                        return ((com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.controllerModifier.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                H h0 = (H)this.L$0;
                                com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.controllerModifier.1.1.1 decorationBoxKt$BasicDecorationBox$controllerModifier$1$1$10 = new q(this.$decoration$delegate, null) {
                                    final a2 $decoration$delegate;
                                    final DecorationControllerInterface $decorationController;
                                    int label;

                                    {
                                        this.$decorationController = decorationControllerInterface0;
                                        this.$decoration$delegate = a20;
                                        super(3, d0);
                                    }

                                    @Override  // U7.q
                                    public Object invoke(Object object0, Object object1, Object object2) {
                                        return this.invoke-d-4ec7I(((androidx.compose.foundation.gestures.H)object0), ((i)object1).unbox-impl(), ((d)object2));
                                    }

                                    public final Object invoke-d-4ec7I(androidx.compose.foundation.gestures.H h0, long v, d d0) {
                                        return new com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.controllerModifier.1.1.1(this.$decorationController, this.$decoration$delegate, d0).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        Object object1 = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$12(this.$decoration$delegate);
                                        this.$decorationController.onPress(object1);
                                        return L.INSTANCE;
                                    }
                                };
                                com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.controllerModifier.1.1.2 decorationBoxKt$BasicDecorationBox$controllerModifier$1$1$20 = new U7.l(this.$decorationController, this.$decoration$delegate) {
                                    final a2 $decoration$delegate;
                                    final DecorationControllerInterface $decorationController;
                                    final DecorationStatus $status;

                                    {
                                        this.$status = decorationStatus0;
                                        this.$decorationController = decorationControllerInterface0;
                                        this.$decoration$delegate = a20;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-k-4lQ0M(long v) {
                                        if(this.$status == DecorationStatus.Selected) {
                                            Object object0 = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$12(this.$decoration$delegate);
                                            this.$decorationController.onTap(object0);
                                        }
                                    }
                                };
                                this.label = 1;
                                return TapGestureDetectorKt.detectTapGestures$default(h0, null, null, decorationBoxKt$BasicDecorationBox$controllerModifier$1$1$10, decorationBoxKt$BasicDecorationBox$controllerModifier$1$1$20, this, 3, null) == object1 ? object1 : L.INSTANCE;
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
                };
                s1.updateRememberedValue(object6);
            }
            s1.endReplaceGroup();
            w w1 = Q.pointerInput(t0, decorationStatus0, ((p)object6));
            Object[] arr_object = {O.r.box-impl(v), matrix1, matrix3};
            a21 = a20;
            a22 = (a2)object5;
            w0 = Q.pointerInput(w1, arr_object, new p(d01, decorationControllerInterface0, matrix3, a20, ((a2)object5), null) {
                final a2 $decoration$delegate;
                final DecorationControllerInterface $decorationController;
                final a2 $decorationRect$delegate;
                final Matrix $displayInvertMatrix;
                final D0 $transitionOffset$delegate;
                private Object L$0;
                int label;

                {
                    this.$transitionOffset$delegate = d00;
                    this.$decorationController = decorationControllerInterface0;
                    this.$displayInvertMatrix = matrix0;
                    this.$decoration$delegate = a20;
                    this.$decorationRect$delegate = a21;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.controllerModifier.2(this.$transitionOffset$delegate, this.$decorationController, this.$displayInvertMatrix, this.$decoration$delegate, this.$decorationRect$delegate, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                public final Object invoke(H h0, d d0) {
                    return ((com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.controllerModifier.2)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((H)object0), ((d)object1));
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            H h0 = (H)this.L$0;
                            com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.controllerModifier.2.1 decorationBoxKt$BasicDecorationBox$controllerModifier$2$10 = new U7.l() {
                                final D0 $transitionOffset$delegate;

                                {
                                    this.$transitionOffset$delegate = d00;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                                    return L.INSTANCE;
                                }

                                public final void invoke-k-4lQ0M(long v) {
                                    DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$2(this.$transitionOffset$delegate, i.Companion.getZero-F1C5BW0());
                                }
                            };
                            com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.controllerModifier.2.2 decorationBoxKt$BasicDecorationBox$controllerModifier$2$20 = new a(this.$displayInvertMatrix, this.$decoration$delegate, this.$transitionOffset$delegate) {
                                final a2 $decoration$delegate;
                                final DecorationControllerInterface $decorationController;
                                final Matrix $displayInvertMatrix;
                                final D0 $transitionOffset$delegate;

                                {
                                    this.$decorationController = decorationControllerInterface0;
                                    this.$displayInvertMatrix = matrix0;
                                    this.$decoration$delegate = a20;
                                    this.$transitionOffset$delegate = d00;
                                    super(0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    this.invoke();
                                    return L.INSTANCE;
                                }

                                public final void invoke() {
                                    Object object0 = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$12(this.$decoration$delegate);
                                    long v = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$1(this.$transitionOffset$delegate);
                                    long v1 = OffsetExtensionKt.mapVector-Uv8p0NA(this.$displayInvertMatrix, v);
                                    this.$decorationController.onDrag-Uv8p0NA(object0, v1);
                                    DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$2(this.$transitionOffset$delegate, i.Companion.getZero-F1C5BW0());
                                }
                            };
                            com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.controllerModifier.2.3 decorationBoxKt$BasicDecorationBox$controllerModifier$2$30 = new a(this.$displayInvertMatrix, this.$decoration$delegate, this.$transitionOffset$delegate) {
                                final a2 $decoration$delegate;
                                final DecorationControllerInterface $decorationController;
                                final Matrix $displayInvertMatrix;
                                final D0 $transitionOffset$delegate;

                                {
                                    this.$decorationController = decorationControllerInterface0;
                                    this.$displayInvertMatrix = matrix0;
                                    this.$decoration$delegate = a20;
                                    this.$transitionOffset$delegate = d00;
                                    super(0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    this.invoke();
                                    return L.INSTANCE;
                                }

                                public final void invoke() {
                                    Object object0 = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$12(this.$decoration$delegate);
                                    long v = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$1(this.$transitionOffset$delegate);
                                    long v1 = OffsetExtensionKt.mapVector-Uv8p0NA(this.$displayInvertMatrix, v);
                                    this.$decorationController.onDrag-Uv8p0NA(object0, v1);
                                    DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$2(this.$transitionOffset$delegate, i.Companion.getZero-F1C5BW0());
                                }
                            };
                            com.kakao.kandinsky.decoration.DecorationBoxKt.BasicDecorationBox.controllerModifier.2.4 decorationBoxKt$BasicDecorationBox$controllerModifier$2$40 = new p(this.$decorationRect$delegate) {
                                final a2 $decorationRect$delegate;
                                final D0 $transitionOffset$delegate;

                                {
                                    this.$transitionOffset$delegate = d00;
                                    this.$decorationRect$delegate = a20;
                                    super(2);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    this.invoke-Uv8p0NA(((y)object0), ((i)object1).unbox-impl());
                                    return L.INSTANCE;
                                }

                                public final void invoke-Uv8p0NA(y y0, long v) {
                                    A.checkNotNullParameter(y0, "<anonymous parameter 0>");
                                    long v1 = i.plus-MK-Hz9U(DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$1(this.$transitionOffset$delegate), OffsetExtensionKt.mapVector-Uv8p0NA(MatrixExtensionKt.buildMatrix$default(null, new U7.l() {
                                        final a2 $decorationRect$delegate;

                                        {
                                            this.$decorationRect$delegate = a20;
                                            super(1);
                                        }

                                        @Override  // U7.l
                                        public Object invoke(Object object0) {
                                            this.invoke(((Matrix)object0));
                                            return L.INSTANCE;
                                        }

                                        public final void invoke(Matrix matrix0) {
                                            A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                                            float f = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$11(this.$decorationRect$delegate).getRotate();
                                            float f1 = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$11(this.$decorationRect$delegate).getScale();
                                            long v = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$11(this.$decorationRect$delegate).getFlip-F1C5BW0();
                                            matrix0.postScale(i.getX-impl(v), i.getY-impl(v));
                                            matrix0.postRotate(f);
                                            matrix0.postScale(f1, f1);
                                        }
                                    }, 1, null), v));
                                    DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$2(this.$transitionOffset$delegate, v1);
                                }
                            };
                            this.label = 1;
                            return DragGestureDetectorKt.detectDragGestures(h0, decorationBoxKt$BasicDecorationBox$controllerModifier$2$10, decorationBoxKt$BasicDecorationBox$controllerModifier$2$20, decorationBoxKt$BasicDecorationBox$controllerModifier$2$30, decorationBoxKt$BasicDecorationBox$controllerModifier$2$40, this) == object1 ? object1 : L.INSTANCE;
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
            });
        }
        else {
            w0 = w.Companion;
            a21 = a20;
            a22 = (a2)object5;
        }
        s1.endReplaceGroup();
        s0.invoke(ModifierKt.enabled(w0, decorationVisibility0 == DecorationVisibility.Visible), O.r.box-impl(v), DecorationBoxKt.BasicDecorationBox_vzil_yM$lambda$11(a22), s1, ((int)(v6 >> 3 & 0x70 | v6 >> 12 & 0x1C00)));
        if(decorationStatus0 == DecorationStatus.Selected) {
            s1.startReplaceGroup(0x96F049C8);
            boolean z6 = s1.changed(a22);
            Object object7 = s1.rememberedValue();
            if(z6 || object7 == n0.getEmpty()) {
                object7 = new a(a22) {
                    final a2 $decorationRect$delegate;

                    {
                        this.$decorationRect$delegate = a20;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return i.box-impl(this.invoke-F1C5BW0());
                    }

                    public final long invoke-F1C5BW0() {
                        return i.minus-MK-Hz9U(DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$11(this.$decorationRect$delegate).getTransition-F1C5BW0(), DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$11(this.$decorationRect$delegate).getControlVector-F1C5BW0());
                    }
                };
                s1.updateRememberedValue(object7);
            }
            s1.endReplaceGroup();
            s1.startReplaceGroup(0x96F04A32);
            if(((v1 & 0x380000 ^ 0x180000) <= 0x100000 || !s1.changed(decorationControllerInterface0)) && (v1 & 0x180000) != 0x100000) {
                a23 = a21;
                z = false;
            }
            else {
                a23 = a21;
            }
            boolean z7 = s1.changed(a23);
            Object object8 = s1.rememberedValue();
            if((z | z7) != 0 || object8 == n0.getEmpty()) {
                object8 = new a(decorationControllerInterface0, a23) {
                    final a2 $decoration$delegate;
                    final DecorationControllerInterface $decorationController;

                    {
                        this.$decorationController = decorationControllerInterface0;
                        this.$decoration$delegate = a20;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        Object object0 = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$12(this.$decoration$delegate);
                        this.$decorationController.onDelete(object0);
                    }
                };
                s1.updateRememberedValue(object8);
            }
            s1.endReplaceGroup();
            ControlKt.DeleteControl(((a)object7), FunctionStateKt.skippableLambda(((a)object8), s1, 0), s1, 0);
            s1.startReplaceGroup(0x96F04AA4);
            boolean z8 = s1.changed(a22);
            Object object9 = s1.rememberedValue();
            if(z8 || object9 == n0.getEmpty()) {
                object9 = new a(a22) {
                    final a2 $decorationRect$delegate;

                    {
                        this.$decorationRect$delegate = a20;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return i.box-impl(this.invoke-F1C5BW0());
                    }

                    public final long invoke-F1C5BW0() {
                        return i.plus-MK-Hz9U(DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$11(this.$decorationRect$delegate).getTransition-F1C5BW0(), DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$11(this.$decorationRect$delegate).getControlVector-F1C5BW0());
                    }
                };
                s1.updateRememberedValue(object9);
            }
            s1.endReplaceGroup();
            s1.startReplaceGroup(0x96F04AFC);
            Object object10 = s1.rememberedValue();
            if(object10 == n0.getEmpty()) {
                d02 = d00;
                object10 = new a(d02) {
                    final D0 $scaleAndRotateOffset$delegate;

                    {
                        this.$scaleAndRotateOffset$delegate = d00;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$5(this.$scaleAndRotateOffset$delegate, i.Companion.getZero-F1C5BW0());
                    }
                };
                s1.updateRememberedValue(object10);
            }
            else {
                d02 = d00;
            }
            s1.endReplaceGroup();
            a a0 = FunctionStateKt.skippableLambda(new a(decorationControllerInterface0, v, a23, a22, matrix3, d02) {
                final a2 $decoration$delegate;
                final DecorationControllerInterface $decorationController;
                final a2 $decorationRect$delegate;
                final Matrix $displayInvertMatrix;
                final D0 $scaleAndRotateOffset$delegate;
                final long $size;

                {
                    this.$decorationController = decorationControllerInterface0;
                    this.$size = v;
                    this.$decoration$delegate = a20;
                    this.$decorationRect$delegate = a21;
                    this.$displayInvertMatrix = matrix0;
                    this.$scaleAndRotateOffset$delegate = d00;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    Object object0 = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$12(this.$decoration$delegate);
                    float f = DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$11(this.$decorationRect$delegate).getScale();
                    long v = O.r.times-7Ah8Wj8(this.$size, f);
                    Matrix matrix0 = MatrixExtensionKt.buildMatrix$default(null, new U7.l(this.$decorationRect$delegate) {
                        final a2 $decorationRect$delegate;
                        final Matrix $displayInvertMatrix;

                        {
                            this.$displayInvertMatrix = matrix0;
                            this.$decorationRect$delegate = a20;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Matrix)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(Matrix matrix0) {
                            A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                            matrix0.postScale(i.getX-impl(DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$11(this.$decorationRect$delegate).getFlip-F1C5BW0()), i.getY-impl(DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$11(this.$decorationRect$delegate).getFlip-F1C5BW0()));
                            matrix0.postRotate(DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$11(this.$decorationRect$delegate).getRotate());
                            matrix0.postConcat(this.$displayInvertMatrix);
                        }
                    }, 1, null);
                    this.$decorationController.onScaleAndRotate-12SF9DM(object0, v, matrix0);
                    DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$5(this.$scaleAndRotateOffset$delegate, i.Companion.getZero-F1C5BW0());
                }
            }, s1, 0);
            s1.startReplaceGroup(0x96F04D56);
            Object object11 = s1.rememberedValue();
            if(object11 == n0.getEmpty()) {
                object11 = new U7.l(d02) {
                    final D0 $scaleAndRotateOffset$delegate;

                    {
                        this.$scaleAndRotateOffset$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-k-4lQ0M(long v) {
                        long v1 = i.plus-MK-Hz9U(DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$4(this.$scaleAndRotateOffset$delegate), v);
                        DecorationBoxKt.access$BasicDecorationBox_vzil_yM$lambda$5(this.$scaleAndRotateOffset$delegate, v1);
                    }
                };
                s1.updateRememberedValue(object11);
            }
            s1.endReplaceGroup();
            ControlKt.RotateScaleControl(((a)object9), ((a)object10), a0, ((U7.l)object11), s1, 0xC30);
        }
        u1 u11 = s1.endRestartGroup();
        if(u11 != null) {
            ((RecomposeScopeImpl)u11).updateScope(new p(decorationStatus0, object0, v, l1, matrix3, matrix1, decorationControllerInterface0, s0, v1, v2) {
                final int $$changed;
                final int $$default;
                final s $content;
                final Object $decoration;
                final DecorationControllerInterface $decorationController;
                final Matrix $decorationMatrix;
                final Matrix $displayInvertMatrix;
                final l $displayRect;
                final long $size;
                final DecorationStatus $status;

                {
                    this.$status = decorationStatus0;
                    this.$decoration = object0;
                    this.$size = v;
                    this.$displayRect = l0;
                    this.$displayInvertMatrix = matrix0;
                    this.$decorationMatrix = matrix1;
                    this.$decorationController = decorationControllerInterface0;
                    this.$content = s0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DecorationBoxKt.BasicDecorationBox-vzil-yM(this.$status, this.$decoration, this.$size, this.$displayRect, this.$displayInvertMatrix, this.$decorationMatrix, this.$decorationController, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final long BasicDecorationBox_vzil_yM$lambda$1(D0 d00) {
        return ((i)d00.getValue()).unbox-impl();
    }

    private static final DecorationRect BasicDecorationBox_vzil_yM$lambda$11(a2 a20) {
        return (DecorationRect)a20.getValue();
    }

    private static final Object BasicDecorationBox_vzil_yM$lambda$12(a2 a20) {
        return a20.getValue();
    }

    private static final void BasicDecorationBox_vzil_yM$lambda$2(D0 d00, long v) {
        d00.setValue(i.box-impl(v));
    }

    private static final long BasicDecorationBox_vzil_yM$lambda$4(D0 d00) {
        return ((i)d00.getValue()).unbox-impl();
    }

    private static final void BasicDecorationBox_vzil_yM$lambda$5(D0 d00, long v) {
        d00.setValue(i.box-impl(v));
    }

    private static final boolean BasicDecorationBox_vzil_yM$lambda$7(a2 a20) {
        return ((Boolean)a20.getValue()).booleanValue();
    }

    private static final boolean BasicDecorationBox_vzil_yM$lambda$9(a2 a20) {
        return ((Boolean)a20.getValue()).booleanValue();
    }

    public static final void DecorationBox-vzil-yM(DecorationStatus decorationStatus0, Object object0, long v, l l0, Matrix matrix0, Matrix matrix1, DecorationControllerInterface decorationControllerInterface0, q q0, o o0, int v1, int v2) {
        Matrix matrix2;
        int v3;
        A.checkNotNullParameter(decorationStatus0, "status");
        A.checkNotNullParameter(matrix1, "decorationMatrix");
        A.checkNotNullParameter(decorationControllerInterface0, "decorationController");
        A.checkNotNullParameter(q0, "content");
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xA8B231DD);
        l l1 = (v2 & 8) == 0 ? l0 : l.Companion.getZero();
        if((v2 & 16) == 0) {
            matrix2 = matrix0;
            v3 = v1;
        }
        else {
            v3 = v1 & 0xFFFF1FFF;
            matrix2 = new Matrix();
        }
        DecorationBoxKt.BasicDecorationBox-vzil-yM(decorationStatus0, object0, v, l1, matrix2, matrix1, decorationControllerInterface0, b.rememberComposableLambda(478661830, true, new s(decorationStatus0, q0) {
            final q $content;
            final DecorationStatus $status;

            {
                this.$status = decorationStatus0;
                this.$content = q0;
                super(5);
            }

            @Override  // U7.s
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
                this.invoke-eZhPAX0(((w)object0), ((O.r)object1).unbox-impl(), ((DecorationRect)object2), ((o)object3), ((Number)object4).intValue());
                return L.INSTANCE;
            }

            public final void invoke-eZhPAX0(w w0, long v, DecorationRect decorationRect0, o o0, int v1) {
                A.checkNotNullParameter(w0, "modifier");
                A.checkNotNullParameter(decorationRect0, "decorationRect");
                int v2 = (v1 & 14) == 0 ? (((androidx.compose.runtime.s)o0).changed(w0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x70) == 0) {
                    v2 |= (((androidx.compose.runtime.s)o0).changed(v) ? 0x20 : 16);
                }
                if((v1 & 0x380) == 0) {
                    v2 |= (((androidx.compose.runtime.s)o0).changed(decorationRect0) ? 0x100 : 0x80);
                }
                boolean z = false;
                if((v2 & 5851) == 1170 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                    ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                    return;
                }
                boolean z1 = this.$status == DecorationStatus.Selected;
                ((androidx.compose.runtime.s)o0).startReplaceGroup(-1125307811);
                Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
                if((v2 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
                    object0 = new a() {
                        final DecorationRect $decorationRect;

                        {
                            this.$decorationRect = decorationRect0;
                            super(0);
                        }

                        public final Float invoke() {
                            return this.$decorationRect.getRotate();
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    };
                    ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
                }
                ((androidx.compose.runtime.s)o0).endReplaceGroup();
                ((androidx.compose.runtime.s)o0).startReplaceGroup(-1125307756);
                Object object1 = ((androidx.compose.runtime.s)o0).rememberedValue();
                if((v2 & 0x380) == 0x100 || object1 == o.Companion.getEmpty()) {
                    object1 = new a() {
                        final DecorationRect $decorationRect;

                        {
                            this.$decorationRect = decorationRect0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return i.box-impl(this.invoke-F1C5BW0());
                        }

                        public final long invoke-F1C5BW0() {
                            return i.times-tuRUvjQ(this.$decorationRect.getFlip-F1C5BW0(), this.$decorationRect.getScale());
                        }
                    };
                    ((androidx.compose.runtime.s)o0).updateRememberedValue(object1);
                }
                ((androidx.compose.runtime.s)o0).endReplaceGroup();
                ((androidx.compose.runtime.s)o0).startReplaceGroup(0xBCED2AE1);
                if((v2 & 0x380) == 0x100) {
                    z = true;
                }
                Object object2 = ((androidx.compose.runtime.s)o0).rememberedValue();
                if(z || object2 == o.Companion.getEmpty()) {
                    object2 = new a() {
                        final DecorationRect $decorationRect;

                        {
                            this.$decorationRect = decorationRect0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return i.box-impl(this.invoke-F1C5BW0());
                        }

                        public final long invoke-F1C5BW0() {
                            return this.$decorationRect.getTransition-F1C5BW0();
                        }
                    };
                    ((androidx.compose.runtime.s)o0).updateRememberedValue(object2);
                }
                ((androidx.compose.runtime.s)o0).endReplaceGroup();
                ControlKt.ContentMoveControl-dBrA5TM(w0, z1, v, ((a)object0), ((a)object1), ((a)object2), this.$content, ((androidx.compose.runtime.s)o0), v2 & 14 | v2 << 3 & 0x380, 0);
            }
        }, o1, 54), o1, v3 & 14 | 0xC48000 | (v3 >> 3 & 8) << 3 | v3 & 0x70 | v3 & 0x380 | v3 & 0x1C00 | 0x380000 & v3, 0);
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(decorationStatus0, object0, v, l1, matrix2, matrix1, decorationControllerInterface0, q0, v1, v2) {
                final int $$changed;
                final int $$default;
                final q $content;
                final Object $decoration;
                final DecorationControllerInterface $decorationController;
                final Matrix $decorationMatrix;
                final Matrix $displayInvertMatrix;
                final l $displayRect;
                final long $size;
                final DecorationStatus $status;

                {
                    this.$status = decorationStatus0;
                    this.$decoration = object0;
                    this.$size = v;
                    this.$displayRect = l0;
                    this.$displayInvertMatrix = matrix0;
                    this.$decorationMatrix = matrix1;
                    this.$decorationController = decorationControllerInterface0;
                    this.$content = q0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DecorationBoxKt.DecorationBox-vzil-yM(this.$status, this.$decoration, this.$size, this.$displayRect, this.$displayInvertMatrix, this.$decorationMatrix, this.$decorationController, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final long access$BasicDecorationBox_vzil_yM$lambda$1(D0 d00) {
        return DecorationBoxKt.BasicDecorationBox_vzil_yM$lambda$1(d00);
    }

    public static final DecorationRect access$BasicDecorationBox_vzil_yM$lambda$11(a2 a20) {
        return DecorationBoxKt.BasicDecorationBox_vzil_yM$lambda$11(a20);
    }

    public static final Object access$BasicDecorationBox_vzil_yM$lambda$12(a2 a20) {
        return DecorationBoxKt.BasicDecorationBox_vzil_yM$lambda$12(a20);
    }

    public static final void access$BasicDecorationBox_vzil_yM$lambda$2(D0 d00, long v) {
        DecorationBoxKt.BasicDecorationBox_vzil_yM$lambda$2(d00, v);
    }

    public static final long access$BasicDecorationBox_vzil_yM$lambda$4(D0 d00) {
        return DecorationBoxKt.BasicDecorationBox_vzil_yM$lambda$4(d00);
    }

    public static final void access$BasicDecorationBox_vzil_yM$lambda$5(D0 d00, long v) {
        DecorationBoxKt.BasicDecorationBox_vzil_yM$lambda$5(d00, v);
    }
}

