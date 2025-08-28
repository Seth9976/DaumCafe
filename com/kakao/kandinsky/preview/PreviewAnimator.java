package com.kakao.kandinsky.preview;

import O.i;
import O.l;
import O.r;
import U7.a;
import U7.q;
import Z7.A;
import Z7.B;
import Z7.h;
import android.annotation.SuppressLint;
import android.graphics.Matrix;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.l0;
import androidx.compose.animation.core.u0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import com.kakao.kandinsky.designsystem.common.ModifierKt;
import com.kakao.kandinsky.designsystem.util.MatrixTransformKt;
import com.kakao.kandinsky.designsystem.util.RectExtensionKt;
import com.kakao.kandinsky.designsystem.util.Transform;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import com.kakao.kandinsky.utils.MatrixValues;
import com.kakao.kandinsky.utils.MatrixValuesKt;
import i0.b;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.t;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\'\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001NB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u001D\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000B\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\b2\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u0004\u00F8\u0001\u0000\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u001D\u0010\u0014\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001A\u00020\b2\u0006\u0010\u0016\u001A\u00020\u0012\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u001D\u0010\u001B\u001A\u00020\b2\u0006\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001A\u001A\u00020\u0018\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u000F\u0010\u001E\u001A\u00020\u001DH\u0007\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u001B\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001D0 H\u0007\u00A2\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001A\b\u0012\u0004\u0012\u00020\u00060$H\u0007\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010)\u001A\u00020\'2\u0006\u0010(\u001A\u00020\'H\u0002\u00A2\u0006\u0004\b)\u0010*J\u0013\u0010,\u001A\u00020+*\u00020+H\u0002\u00A2\u0006\u0004\b,\u0010-J\u0013\u0010.\u001A\u00020+*\u00020+H\u0002\u00A2\u0006\u0004\b.\u0010-J\u0019\u0010/\u001A\b\u0012\u0004\u0012\u00020\u00040$*\u00020+H\u0003\u00A2\u0006\u0004\b/\u00100R+\u00108\u001A\u00020+2\u0006\u00101\u001A\u00020+8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b2\u00103\u001A\u0004\b4\u00105\"\u0004\b6\u00107R+\u0010=\u001A\u00020\u00042\u0006\u00101\u001A\u00020\u00048B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b9\u00103\u001A\u0004\b:\u0010;\"\u0004\b<\u0010\fR+\u0010A\u001A\u00020+2\u0006\u00101\u001A\u00020+8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b>\u00103\u001A\u0004\b?\u00105\"\u0004\b@\u00107R+\u0010E\u001A\u00020+2\u0006\u00101\u001A\u00020+8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\bB\u00103\u001A\u0004\bC\u00105\"\u0004\bD\u00107R1\u0010\u000E\u001A\u00020\r2\u0006\u00101\u001A\u00020\r8B@BX\u0082\u008E\u0002\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0012\n\u0004\bF\u00103\u001A\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0016\u0010K\u001A\u00020\u00128\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010\u0007\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0007\u0010M\u0082\u0002\u000B\n\u0005\b\u00A1\u001E0\u0001\n\u0002\b!\u00A8\u0006W\u00B2\u0006\f\u0010O\u001A\u00020\u00048\nX\u008A\u0084\u0002\u00B2\u0006\f\u0010P\u001A\u00020\u00048\nX\u008A\u0084\u0002\u00B2\u0006\f\u0010Q\u001A\u00020\u00048\nX\u008A\u0084\u0002\u00B2\u0006\f\u0010R\u001A\u00020\u00048\nX\u008A\u0084\u0002\u00B2\u0006\f\u0010\u0005\u001A\u00020\u00048\nX\u008A\u0084\u0002\u00B2\u0006\u001E\u0010T\u001A\u0014\u0012\u0004\u0012\u00020\'\u0012\u0004\u0012\u00020\'\u0012\u0004\u0012\u00020\'0S8\nX\u008A\u0084\u0002\u00B2\u0006\u001E\u0010U\u001A\u0014\u0012\u0004\u0012\u00020\'\u0012\u0004\u0012\u00020\'\u0012\u0004\u0012\u00020\'0S8\nX\u008A\u0084\u0002\u00B2\u0006\u001E\u0010V\u001A\u0014\u0012\u0004\u0012\u00020\'\u0012\u0004\u0012\u00020\'\u0012\u0004\u0012\u00020\'0S8\nX\u008A\u0084\u0002"}, d2 = {"Lcom/kakao/kandinsky/preview/PreviewAnimator;", "", "<init>", "()V", "Landroid/graphics/Matrix;", "matrix", "LO/l;", "contentBound", "Lkotlin/L;", "init", "(Landroid/graphics/Matrix;LO/l;)V", "updateAbsoluteMatrix", "(Landroid/graphics/Matrix;)V", "LO/r;", "cropSize", "updateRelativeMatrix-TmRCtEA", "(JLandroid/graphics/Matrix;)V", "updateRelativeMatrix", "", "playAnimation", "updateGestureMatrix", "(Landroid/graphics/Matrix;Z)V", "enable", "(Z)V", "", "from", "to", "startBounceAnimation", "(II)V", "Landroidx/compose/ui/w;", "gestureModifier", "(Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "Lkotlin/Pair;", "Lcom/kakao/kandinsky/utils/MatrixValues;", "absoluteMatrixAndModifier", "(Landroidx/compose/runtime/o;I)Lkotlin/Pair;", "Landroidx/compose/runtime/a2;", "animatedRelativeRect", "(Landroidx/compose/runtime/o;I)Landroidx/compose/runtime/a2;", "", "weight", "getBounceScale", "(F)F", "Lcom/kakao/kandinsky/preview/AnimationMatrix;", "scaleAndRotateMatrix", "(Lcom/kakao/kandinsky/preview/AnimationMatrix;)Lcom/kakao/kandinsky/preview/AnimationMatrix;", "transitionMatrix", "getAnimatedMatrix", "(Lcom/kakao/kandinsky/preview/AnimationMatrix;Landroidx/compose/runtime/o;I)Landroidx/compose/runtime/a2;", "<set-?>", "absoluteMatrix$delegate", "Landroidx/compose/runtime/D0;", "getAbsoluteMatrix", "()Lcom/kakao/kandinsky/preview/AnimationMatrix;", "setAbsoluteMatrix", "(Lcom/kakao/kandinsky/preview/AnimationMatrix;)V", "absoluteMatrix", "relativeMatrix$delegate", "getRelativeMatrix", "()Landroid/graphics/Matrix;", "setRelativeMatrix", "relativeMatrix", "gestureMatrix$delegate", "getGestureMatrix", "setGestureMatrix", "gestureMatrix", "bounceMatrix$delegate", "getBounceMatrix", "setBounceMatrix", "bounceMatrix", "cropSize$delegate", "getCropSize-NH-jbRc", "()J", "setCropSize-uvyYCjk", "(J)V", "animationEnabled", "Z", "LO/l;", "Companion", "bounceTransform", "gestureTransform", "scale", "transition", "Lkotlin/Triple;", "a", "b", "c", "preview_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PreviewAnimator {
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001A\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R2\u0010\u000B\u001A \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/kandinsky/preview/PreviewAnimator$Companion;", "", "<init>", "()V", "LZ7/h;", "", "BOUNCE_ANIMATION_SCALE_RANGE", "LZ7/h;", "Landroidx/compose/animation/core/F0;", "Lkotlin/Triple;", "Landroidx/compose/animation/core/k;", "FloatArrayToVector3D", "Landroidx/compose/animation/core/F0;", "preview_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final int $stable;
    private static final h BOUNCE_ANIMATION_SCALE_RANGE;
    public static final Companion Companion;
    private static final F0 FloatArrayToVector3D;
    private final D0 absoluteMatrix$delegate;
    private boolean animationEnabled;
    private final D0 bounceMatrix$delegate;
    private l contentBound;
    private final D0 cropSize$delegate;
    private final D0 gestureMatrix$delegate;
    private final D0 relativeMatrix$delegate;

    static {
        PreviewAnimator.Companion = new Companion(null);
        PreviewAnimator.FloatArrayToVector3D = H0.TwoWayConverter(PreviewAnimator.Companion.FloatArrayToVector3D.1.INSTANCE, PreviewAnimator.Companion.FloatArrayToVector3D.2.INSTANCE);
        PreviewAnimator.BOUNCE_ANIMATION_SCALE_RANGE = A.rangeTo(0.7f, 1.3f);
    }

    public PreviewAnimator() {
        super();
        this.absoluteMatrix$delegate = S1.mutableStateOf$default(new AnimationMatrix(null, null, 3, null), null, 2, null);
        this.relativeMatrix$delegate = S1.mutableStateOf$default(new Matrix(), null, 2, null);
        this.gestureMatrix$delegate = S1.mutableStateOf$default(new AnimationMatrix(null, null, 3, null), null, 2, null);
        this.bounceMatrix$delegate = S1.mutableStateOf$default(new AnimationMatrix(null, null, 3, null), null, 2, null);
        this.cropSize$delegate = S1.mutableStateOf$default(r.box-impl(r.Companion.getZero-NH-jbRc()), null, 2, null);
        this.animationEnabled = true;
        this.contentBound = l.Companion.getZero();
    }

    public final Pair absoluteMatrixAndModifier(o o0, int v) {
        androidx.compose.runtime.s s0 = (androidx.compose.runtime.s)o0;
        s0.startReplaceGroup(0x2CD867BA);
        AnimationMatrix animationMatrix0 = this.getAbsoluteMatrix();
        s0.startReplaceGroup(214402321);
        boolean z = s0.changed(animationMatrix0);
        Object object0 = s0.rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = this.scaleAndRotateMatrix(this.getAbsoluteMatrix());
            s0.updateRememberedValue(object0);
        }
        s0.endReplaceGroup();
        int v1 = v << 3 & 0x70;
        a2 a20 = this.getAnimatedMatrix(((AnimationMatrix)object0), s0, v1);
        AnimationMatrix animationMatrix1 = this.getAbsoluteMatrix();
        s0.startReplaceGroup(214402434);
        boolean z1 = s0.changed(animationMatrix1);
        Object object1 = s0.rememberedValue();
        if(z1 || object1 == o.Companion.getEmpty()) {
            object1 = this.transitionMatrix(this.getAbsoluteMatrix());
            s0.updateRememberedValue(object1);
        }
        s0.endReplaceGroup();
        a2 a21 = this.getAnimatedMatrix(((AnimationMatrix)object1), s0, v1);
        Matrix matrix0 = PreviewAnimator.absoluteMatrixAndModifier$lambda$5(a20);
        Matrix matrix1 = PreviewAnimator.absoluteMatrixAndModifier$lambda$7(a21);
        s0.startReplaceGroup(214402540);
        boolean z2 = s0.changed(matrix0);
        boolean z3 = s0.changed(matrix1);
        Object object2 = s0.rememberedValue();
        if((z2 | z3) != 0 || object2 == o.Companion.getEmpty()) {
            object2 = N1.derivedStateOf(new a(a20) {
                final a2 $scale$delegate;
                final a2 $transition$delegate;

                {
                    this.$transition$delegate = a20;
                    this.$scale$delegate = a21;
                    super(0);
                }

                public final Matrix invoke() {
                    return MatrixExtensionKt.buildMatrix$default(null, new U7.l(this.$scale$delegate) {
                        final a2 $scale$delegate;
                        final a2 $transition$delegate;

                        {
                            this.$transition$delegate = a20;
                            this.$scale$delegate = a21;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Matrix)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(Matrix matrix0) {
                            kotlin.jvm.internal.A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                            matrix0.postConcat(PreviewAnimator.absoluteMatrixAndModifier$lambda$7(this.$transition$delegate));
                            matrix0.postConcat(PreviewAnimator.absoluteMatrixAndModifier$lambda$5(this.$scale$delegate));
                        }
                    }, 1, null);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            });
            s0.updateRememberedValue(object2);
        }
        s0.endReplaceGroup();
        MatrixValues matrixValues0 = MatrixValues.box-impl(MatrixValuesKt.getMatrixValues(PreviewAnimator.absoluteMatrixAndModifier$lambda$9(((a2)object2))));
        Transform transform0 = MatrixTransformKt.getTransform(PreviewAnimator.absoluteMatrixAndModifier$lambda$5(a20));
        Pair pair0 = t.to(matrixValues0, ModifierKt.graphicsLayer(ModifierKt.graphicsLayer(w.Companion, transform0), MatrixTransformKt.getTransform(PreviewAnimator.absoluteMatrixAndModifier$lambda$7(a21))));
        s0.endReplaceGroup();
        return pair0;
    }

    private static final Matrix absoluteMatrixAndModifier$lambda$5(a2 a20) {
        return (Matrix)a20.getValue();
    }

    private static final Matrix absoluteMatrixAndModifier$lambda$7(a2 a20) {
        return (Matrix)a20.getValue();
    }

    private static final Matrix absoluteMatrixAndModifier$lambda$9(a2 a20) {
        return (Matrix)a20.getValue();
    }

    public final a2 animatedRelativeRect(o o0, int v) {
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0x483092C6);
        a2 a20 = AnimateAsStateKt.animateRectAsState(RectExtensionKt.mapRect(this.getRelativeMatrix(), O.s.toRect-uvyYCjk(this.getCropSize-NH-jbRc())), null, "relative rect", null, ((androidx.compose.runtime.s)o0), 0x180, 10);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    public final void enable(boolean z) {
        this.animationEnabled = z;
    }

    @SuppressLint({"ComposableModifierFactory"})
    public final w gestureModifier(o o0, int v) {
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0x8D3AB1A1);
        int v1 = v << 3 & 0x70;
        a2 a20 = this.getAnimatedMatrix(this.getBounceMatrix(), ((androidx.compose.runtime.s)o0), v1);
        Transform transform0 = MatrixTransformKt.getTransform(PreviewAnimator.gestureModifier$lambda$3(this.getAnimatedMatrix(this.getGestureMatrix(), ((androidx.compose.runtime.s)o0), v1)));
        w w0 = ModifierKt.graphicsLayer(ModifierKt.graphicsLayer(w.Companion, transform0), MatrixTransformKt.getTransform(PreviewAnimator.gestureModifier$lambda$2(a20)));
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return w0;
    }

    private static final Matrix gestureModifier$lambda$2(a2 a20) {
        return (Matrix)a20.getValue();
    }

    private static final Matrix gestureModifier$lambda$3(a2 a20) {
        return (Matrix)a20.getValue();
    }

    private final AnimationMatrix getAbsoluteMatrix() {
        return (AnimationMatrix)this.absoluteMatrix$delegate.getValue();
    }

    private final a2 getAnimatedMatrix(AnimationMatrix animationMatrix0, o o0, int v) {
        androidx.compose.runtime.s s0 = (androidx.compose.runtime.s)o0;
        s0.startReplaceGroup(1827130788);
        s0.startReplaceGroup(0x110D9A6B);
        boolean z = (v & 14 ^ 6) > 4 && s0.changed(animationMatrix0) || (v & 6) == 4;
        Object object0 = s0.rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new b0(animationMatrix0.getFrom());
            ((b0)object0).setTargetState(animationMatrix0.getTo());
            s0.updateRememberedValue(object0);
        }
        s0.endReplaceGroup();
        Transition transition0 = TransitionKt.updateTransition(((b0)object0), "", s0, b0.$stable | 0x30, 0);
        Matrix matrix0 = (Matrix)transition0.getCurrentState();
        s0.startReplaceGroup(2035063832);
        float[] arr_f = new float[9];
        matrix0.getValues(arr_f);
        Float float0 = (float)arr_f[0];
        float[] arr_f1 = new float[9];
        matrix0.getValues(arr_f1);
        Float float1 = (float)arr_f1[1];
        float[] arr_f2 = new float[9];
        matrix0.getValues(arr_f2);
        Triple triple0 = new Triple(float0, float1, ((float)arr_f2[2]));
        s0.endReplaceGroup();
        Matrix matrix1 = (Matrix)transition0.getTargetState();
        s0.startReplaceGroup(2035063832);
        float[] arr_f3 = new float[9];
        matrix1.getValues(arr_f3);
        Float float2 = (float)arr_f3[0];
        float[] arr_f4 = new float[9];
        matrix1.getValues(arr_f4);
        Float float3 = (float)arr_f4[1];
        float[] arr_f5 = new float[9];
        matrix1.getValues(arr_f5);
        Triple triple1 = new Triple(float2, float3, ((float)arr_f5[2]));
        s0.endReplaceGroup();
        a2 a20 = TransitionKt.createTransitionAnimation(transition0, triple0, triple1, ((H)com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.1.INSTANCE.invoke(transition0.getSegment(), s0, 0)), PreviewAnimator.FloatArrayToVector3D, "", s0, 0x38000);
        Matrix matrix2 = (Matrix)transition0.getCurrentState();
        s0.startReplaceGroup(-2078170215);
        float[] arr_f6 = new float[9];
        matrix2.getValues(arr_f6);
        Float float4 = (float)arr_f6[3];
        float[] arr_f7 = new float[9];
        matrix2.getValues(arr_f7);
        Float float5 = (float)arr_f7[4];
        float[] arr_f8 = new float[9];
        matrix2.getValues(arr_f8);
        Triple triple2 = new Triple(float4, float5, ((float)arr_f8[5]));
        s0.endReplaceGroup();
        Matrix matrix3 = (Matrix)transition0.getTargetState();
        s0.startReplaceGroup(-2078170215);
        float[] arr_f9 = new float[9];
        matrix3.getValues(arr_f9);
        Float float6 = (float)arr_f9[3];
        float[] arr_f10 = new float[9];
        matrix3.getValues(arr_f10);
        Float float7 = (float)arr_f10[4];
        float[] arr_f11 = new float[9];
        matrix3.getValues(arr_f11);
        Triple triple3 = new Triple(float6, float7, ((float)arr_f11[5]));
        s0.endReplaceGroup();
        a2 a21 = TransitionKt.createTransitionAnimation(transition0, triple2, triple3, ((H)com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.2.INSTANCE.invoke(transition0.getSegment(), s0, 0)), PreviewAnimator.FloatArrayToVector3D, "", s0, 0x38000);
        Matrix matrix4 = (Matrix)transition0.getCurrentState();
        s0.startReplaceGroup(0x8EF6AB1A);
        float[] arr_f12 = new float[9];
        matrix4.getValues(arr_f12);
        Float float8 = (float)arr_f12[6];
        float[] arr_f13 = new float[9];
        matrix4.getValues(arr_f13);
        Float float9 = (float)arr_f13[7];
        float[] arr_f14 = new float[9];
        matrix4.getValues(arr_f14);
        Triple triple4 = new Triple(float8, float9, ((float)arr_f14[8]));
        s0.endReplaceGroup();
        Matrix matrix5 = (Matrix)transition0.getTargetState();
        s0.startReplaceGroup(0x8EF6AB1A);
        float[] arr_f15 = new float[9];
        matrix5.getValues(arr_f15);
        Float float10 = (float)arr_f15[6];
        float[] arr_f16 = new float[9];
        matrix5.getValues(arr_f16);
        Float float11 = (float)arr_f16[7];
        float[] arr_f17 = new float[9];
        matrix5.getValues(arr_f17);
        Triple triple5 = new Triple(float10, float11, ((float)arr_f17[8]));
        s0.endReplaceGroup();
        a2 a22 = TransitionKt.createTransitionAnimation(transition0, triple4, triple5, ((H)com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.3.INSTANCE.invoke(transition0.getSegment(), s0, 0)), PreviewAnimator.FloatArrayToVector3D, "", s0, 0x38000);
        s0.startReplaceGroup(286104802);
        boolean z1 = s0.changed(transition0);
        Object object1 = s0.rememberedValue();
        if(z1 || object1 == o.Companion.getEmpty()) {
            object1 = N1.derivedStateOf(new a(a21, a22) {
                final a2 $a$delegate;
                final a2 $b$delegate;
                final a2 $c$delegate;

                {
                    this.$a$delegate = a20;
                    this.$b$delegate = a21;
                    this.$c$delegate = a22;
                    super(0);
                }

                public final Matrix invoke() {
                    Matrix matrix0 = new Matrix();
                    matrix0.setValues(new float[]{((Number)PreviewAnimator.getAnimatedMatrix$lambda$13(this.$a$delegate).getFirst()).floatValue(), ((Number)PreviewAnimator.getAnimatedMatrix$lambda$13(this.$a$delegate).getSecond()).floatValue(), ((Number)PreviewAnimator.getAnimatedMatrix$lambda$13(this.$a$delegate).getThird()).floatValue(), ((Number)PreviewAnimator.getAnimatedMatrix$lambda$15(this.$b$delegate).getFirst()).floatValue(), ((Number)PreviewAnimator.getAnimatedMatrix$lambda$15(this.$b$delegate).getSecond()).floatValue(), ((Number)PreviewAnimator.getAnimatedMatrix$lambda$15(this.$b$delegate).getThird()).floatValue(), ((Number)PreviewAnimator.getAnimatedMatrix$lambda$17(this.$c$delegate).getFirst()).floatValue(), ((Number)PreviewAnimator.getAnimatedMatrix$lambda$17(this.$c$delegate).getSecond()).floatValue(), ((Number)PreviewAnimator.getAnimatedMatrix$lambda$17(this.$c$delegate).getThird()).floatValue()});
                    return matrix0;
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            });
            s0.updateRememberedValue(object1);
        }
        s0.endReplaceGroup();
        s0.endReplaceGroup();
        return (a2)object1;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.1 extends Lambda implements q {
            public static final com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.1 INSTANCE;

            static {
                com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.1.INSTANCE = new com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.1();
            }

            public com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((androidx.compose.runtime.s)o0).startReplaceGroup(0xCA9F45E6);
                l0 l00 = f.spring$default(0.0f, 0.0f, null, 7, null);
                ((androidx.compose.runtime.s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.2 extends Lambda implements q {
            public static final com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.2 INSTANCE;

            static {
                com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.2.INSTANCE = new com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.2();
            }

            public com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.2() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((androidx.compose.runtime.s)o0).startReplaceGroup(0xCA9F45E6);
                l0 l00 = f.spring$default(0.0f, 0.0f, null, 7, null);
                ((androidx.compose.runtime.s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.3 extends Lambda implements q {
            public static final com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.3 INSTANCE;

            static {
                com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.3.INSTANCE = new com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.3();
            }

            public com.kakao.kandinsky.preview.PreviewAnimator.getAnimatedMatrix..inlined.animateValue.3() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((androidx.compose.runtime.s)o0).startReplaceGroup(0xCA9F45E6);
                l0 l00 = f.spring$default(0.0f, 0.0f, null, 7, null);
                ((androidx.compose.runtime.s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    private static final Triple getAnimatedMatrix$lambda$13(a2 a20) {
        return (Triple)a20.getValue();
    }

    private static final Triple getAnimatedMatrix$lambda$15(a2 a20) {
        return (Triple)a20.getValue();
    }

    private static final Triple getAnimatedMatrix$lambda$17(a2 a20) {
        return (Triple)a20.getValue();
    }

    private final AnimationMatrix getBounceMatrix() {
        return (AnimationMatrix)this.bounceMatrix$delegate.getValue();
    }

    private final float getBounceScale(float f) {
        return ((Number)B.coerceIn(b.lerp(((Number)PreviewAnimator.BOUNCE_ANIMATION_SCALE_RANGE.getStart()).floatValue(), ((Number)PreviewAnimator.BOUNCE_ANIMATION_SCALE_RANGE.getEndInclusive()).floatValue(), f / 2.0f), PreviewAnimator.BOUNCE_ANIMATION_SCALE_RANGE)).floatValue();
    }

    private final long getCropSize-NH-jbRc() {
        return ((r)this.cropSize$delegate.getValue()).unbox-impl();
    }

    private final AnimationMatrix getGestureMatrix() {
        return (AnimationMatrix)this.gestureMatrix$delegate.getValue();
    }

    private final Matrix getRelativeMatrix() {
        return (Matrix)this.relativeMatrix$delegate.getValue();
    }

    public final void init(Matrix matrix0, l l0) {
        kotlin.jvm.internal.A.checkNotNullParameter(matrix0, "matrix");
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "contentBound");
        this.setAbsoluteMatrix(new AnimationMatrix(matrix0, matrix0));
        this.contentBound = l0;
    }

    private final AnimationMatrix scaleAndRotateMatrix(AnimationMatrix animationMatrix0) {
        return new AnimationMatrix(MatrixExtensionKt.buildMatrix$default(null, new U7.l(this) {
            final Transform $transform;

            {
                this.$transform = transform0;
                PreviewAnimator.this = previewAnimator0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                kotlin.jvm.internal.A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                float f = i.getX-impl(PreviewAnimator.this.contentBound.getCenter-F1C5BW0());
                float f1 = i.getY-impl(PreviewAnimator.this.contentBound.getCenter-F1C5BW0());
                matrix0.postRotate(this.$transform.getRotateZ(), f, f1);
                float f2 = i.getX-impl(PreviewAnimator.this.contentBound.getCenter-F1C5BW0());
                float f3 = i.getY-impl(PreviewAnimator.this.contentBound.getCenter-F1C5BW0());
                matrix0.postScale(this.$transform.getScaleX(), this.$transform.getScaleY(), f2, f3);
            }
        }, 1, null), MatrixExtensionKt.buildMatrix$default(null, new U7.l(this) {
            final Transform $transform;

            {
                this.$transform = transform0;
                PreviewAnimator.this = previewAnimator0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                kotlin.jvm.internal.A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                float f = i.getX-impl(PreviewAnimator.this.contentBound.getCenter-F1C5BW0());
                float f1 = i.getY-impl(PreviewAnimator.this.contentBound.getCenter-F1C5BW0());
                matrix0.postRotate(this.$transform.getRotateZ(), f, f1);
                float f2 = i.getX-impl(PreviewAnimator.this.contentBound.getCenter-F1C5BW0());
                float f3 = i.getY-impl(PreviewAnimator.this.contentBound.getCenter-F1C5BW0());
                matrix0.postScale(this.$transform.getScaleX(), this.$transform.getScaleY(), f2, f3);
            }
        }, 1, null));
    }

    private final void setAbsoluteMatrix(AnimationMatrix animationMatrix0) {
        this.absoluteMatrix$delegate.setValue(animationMatrix0);
    }

    private final void setBounceMatrix(AnimationMatrix animationMatrix0) {
        this.bounceMatrix$delegate.setValue(animationMatrix0);
    }

    private final void setCropSize-uvyYCjk(long v) {
        r r0 = r.box-impl(v);
        this.cropSize$delegate.setValue(r0);
    }

    private final void setGestureMatrix(AnimationMatrix animationMatrix0) {
        this.gestureMatrix$delegate.setValue(animationMatrix0);
    }

    private final void setRelativeMatrix(Matrix matrix0) {
        this.relativeMatrix$delegate.setValue(matrix0);
    }

    public final void startBounceAnimation(int v, int v1) {
        if(v > 0 && v1 > 0) {
            this.setBounceMatrix(new AnimationMatrix(MatrixExtensionKt.buildMatrix$default(null, new U7.l(this) {
                final float $scale;

                {
                    this.$scale = f;
                    PreviewAnimator.this = previewAnimator0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Matrix)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Matrix matrix0) {
                    kotlin.jvm.internal.A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                    float f = i.getX-impl(PreviewAnimator.this.contentBound.getCenter-F1C5BW0());
                    float f1 = i.getY-impl(PreviewAnimator.this.contentBound.getCenter-F1C5BW0());
                    matrix0.postScale(this.$scale, this.$scale, f, f1);
                }
            }, 1, null), new Matrix()));
        }
    }

    private final AnimationMatrix transitionMatrix(AnimationMatrix animationMatrix0) {
        AnimationMatrix animationMatrix1 = this.scaleAndRotateMatrix(animationMatrix0);
        return new AnimationMatrix(MatrixExtensionKt.buildMatrix(animationMatrix0.getFrom(), new U7.l() {
            final AnimationMatrix $scaleAndRotate;

            {
                this.$scaleAndRotate = animationMatrix0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                kotlin.jvm.internal.A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                matrix0.postConcat(MatrixExtensionKt.invert(this.$scaleAndRotate.getFrom()));
            }
        }), MatrixExtensionKt.buildMatrix(animationMatrix0.getTo(), new U7.l() {
            final AnimationMatrix $scaleAndRotate;

            {
                this.$scaleAndRotate = animationMatrix0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                kotlin.jvm.internal.A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                matrix0.postConcat(MatrixExtensionKt.invert(this.$scaleAndRotate.getTo()));
            }
        }));
    }

    public final void updateAbsoluteMatrix(Matrix matrix0) {
        kotlin.jvm.internal.A.checkNotNullParameter(matrix0, "matrix");
        this.setAbsoluteMatrix(new AnimationMatrix((this.animationEnabled ? this.getAbsoluteMatrix().getTo() : matrix0), matrix0));
    }

    public final void updateGestureMatrix(Matrix matrix0, boolean z) {
        kotlin.jvm.internal.A.checkNotNullParameter(matrix0, "matrix");
        this.setGestureMatrix(new AnimationMatrix((z ? this.getGestureMatrix().getTo() : matrix0), matrix0));
    }

    public final void updateRelativeMatrix-TmRCtEA(long v, Matrix matrix0) {
        kotlin.jvm.internal.A.checkNotNullParameter(matrix0, "matrix");
        this.setCropSize-uvyYCjk(v);
        this.setRelativeMatrix(matrix0);
    }
}

