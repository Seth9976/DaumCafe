package com.kakao.kandinsky.text.ui;

import D8.e;
import O.l;
import O.r;
import U7.p;
import U7.q;
import android.graphics.Matrix;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import com.kakao.kandinsky.core.kdphoto.Text;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.decoration.DecorationBoxKt;
import com.kakao.kandinsky.decoration.DecorationControllerInterface;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.decoration.TextKt;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import com.kakao.kandinsky.utils.MatrixValues;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A\"\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001A@\u0010\u0007\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u000E2\f\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\f0\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u0014"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/TextData;", "textData", "LO/r;", "viewSize", "Lkotlin/L;", "TextDecoration-x_KDEd0", "(Lcom/kakao/kandinsky/core/kdphoto/TextData;JLandroidx/compose/runtime/o;I)V", "TextDecoration", "Lcom/kakao/kandinsky/decoration/DecorationStatus;", "status", "Lcom/kakao/kandinsky/utils/MatrixValues;", "displayMatrixValues", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "text", "LO/l;", "displayRect", "Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "decorationController", "TextDecoration-BRlu0J8", "(Lcom/kakao/kandinsky/decoration/DecorationStatus;LD8/e;Lcom/kakao/kandinsky/core/kdphoto/Text;LO/l;Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;Landroidx/compose/runtime/o;I)V", "text_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class TextDecorationKt {
    public static final void TextDecoration-BRlu0J8(DecorationStatus decorationStatus0, e e0, Text text0, l l0, DecorationControllerInterface decorationControllerInterface0, o o0, int v) {
        A.checkNotNullParameter(decorationStatus0, "status");
        A.checkNotNullParameter(e0, "displayMatrixValues");
        A.checkNotNullParameter(text0, "text");
        A.checkNotNullParameter(l0, "displayRect");
        A.checkNotNullParameter(decorationControllerInterface0, "decorationController");
        o o1 = ((s)o0).startRestartGroup(0x276A4A4);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(decorationStatus0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(e0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changed(text0) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changed(l0) ? 0x800 : 0x400);
        }
        if((0xE000 & v) == 0) {
            v1 |= (((s)o1).changed(decorationControllerInterface0) ? 0x4000 : 0x2000);
        }
        if((0xB6DB & v1) != 9362 || !((s)o1).getSkipping()) {
            Matrix matrix0 = MatrixValues.toMatrix-impl(e0);
            DecorationBoxKt.DecorationBox-vzil-yM(decorationStatus0, text0, text0.getSize-NH-jbRc(), l0, MatrixExtensionKt.invert(matrix0), MatrixExtensionKt.buildMatrix(text0.getMatrix(), new U7.l(matrix0) {
                final Matrix $displayMatrix;

                {
                    this.$displayMatrix = matrix0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Matrix)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Matrix matrix0) {
                    A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                    matrix0.postConcat(this.$displayMatrix);
                }
            }), decorationControllerInterface0, b.rememberComposableLambda(0x5AEAEA9A, true, new q(text0) {
                final Text $text;

                {
                    this.$text = text0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke-Pq9zytI(((r)object0).unbox-impl(), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke-Pq9zytI(long v, o o0, int v1) {
                    if((v1 & 14) == 0) {
                        v1 |= (((s)o0).changed(v) ? 4 : 2);
                    }
                    if((v1 & 91) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    TextDecorationKt.TextDecoration-x_KDEd0(this.$text.getTextData(), v, o0, v1 << 3 & 0x70);
                }
            }, o1, 54), o1, 0xC48000 | v1 & 14 | v1 >> 3 & 0x70 | v1 & 0x1C00 | v1 << 6 & 0x380000, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(decorationStatus0, e0, text0, l0, decorationControllerInterface0, v) {
                final int $$changed;
                final DecorationControllerInterface $decorationController;
                final e $displayMatrixValues;
                final l $displayRect;
                final DecorationStatus $status;
                final Text $text;

                {
                    this.$status = decorationStatus0;
                    this.$displayMatrixValues = e0;
                    this.$text = text0;
                    this.$displayRect = l0;
                    this.$decorationController = decorationControllerInterface0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextDecorationKt.TextDecoration-BRlu0J8(this.$status, this.$displayMatrixValues, this.$text, this.$displayRect, this.$decorationController, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void TextDecoration-x_KDEd0(TextData textData0, long v, o o0, int v1) {
        A.checkNotNullParameter(textData0, "textData");
        o o1 = ((s)o0).startRestartGroup(0x2998A0D5);
        int v2 = (v1 & 14) == 0 ? (((s)o1).changed(textData0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 91) != 18 || !((s)o1).getSkipping()) {
            TextKt.Text(textData0, r.getWidth-impl(v) / r.getWidth-impl(textData0.getBoundsSize-NH-jbRc()), null, o1, v2 & 14, 4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(textData0, v, v1) {
                final int $$changed;
                final TextData $textData;
                final long $viewSize;

                {
                    this.$textData = textData0;
                    this.$viewSize = v;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextDecorationKt.TextDecoration-x_KDEd0(this.$textData, this.$viewSize, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

