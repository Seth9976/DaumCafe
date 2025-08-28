package com.kakao.kandinsky.signature.ui;

import B.e;
import O.l;
import O.r;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.a;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.base.ui.KDAsyncImageKt;
import com.kakao.kandinsky.core.kdphoto.Signature.Image;
import com.kakao.kandinsky.core.kdphoto.Signature.Text.Companion.WatermarkDrawData;
import com.kakao.kandinsky.core.kdphoto.Signature.Text;
import com.kakao.kandinsky.core.kdphoto.Signature;
import com.kakao.kandinsky.core.kdphoto.SignatureMetaData;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.decoration.DecorationBoxKt;
import com.kakao.kandinsky.decoration.DecorationControllerInterface;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.decoration.TextKt;
import com.kakao.kandinsky.designsystem.common.ModifierKt;
import com.kakao.kandinsky.designsystem.util.DpExtensionKt;
import com.kakao.kandinsky.signature.MetaDataConverter;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A5\u0010\t\u001A\u00020\b2\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001A\"\u0010\u000F\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u000BH\u0003ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000E\u001A\"\u0010\u0013\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00102\u0006\u0010\f\u001A\u00020\u000BH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001A\"\u0010\u0017\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00142\u0006\u0010\f\u001A\u00020\u000BH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001A+\u0010\u001B\u001A\u00020\b2\u0006\u0010\u0003\u001A\u00020\u00022\u0012\u0010\u001A\u001A\u000E\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\b0\u0018H\u0003¢\u0006\u0004\b\u001B\u0010\u001C\u001A)\u0010\u001F\u001A\u00020\b2\b\b\u0002\u0010\u001E\u001A\u00020\u001D2\u0006\u0010\u0005\u001A\u00020\u00142\u0006\u0010\u0003\u001A\u00020\u0002H\u0001¢\u0006\u0004\b\u001F\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006!"}, d2 = {"Lcom/kakao/kandinsky/decoration/DecorationStatus;", "status", "LO/l;", "displayRect", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "signature", "Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "decorationController", "Lkotlin/L;", "SignatureDecoration", "(Lcom/kakao/kandinsky/decoration/DecorationStatus;LO/l;Lcom/kakao/kandinsky/core/kdphoto/Signature;Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;Landroidx/compose/runtime/o;I)V", "LO/r;", "size", "SignatureContent-x_KDEd0", "(Lcom/kakao/kandinsky/core/kdphoto/Signature;JLandroidx/compose/runtime/o;I)V", "SignatureContent", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;", "ImageSignatureContent-x_KDEd0", "(Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;JLandroidx/compose/runtime/o;I)V", "ImageSignatureContent", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;", "TextSignatureContent-x_KDEd0", "(Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;JLandroidx/compose/runtime/o;I)V", "TextSignatureContent", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/C;", "content", "WatermarkContainer", "(LO/l;LU7/q;Landroidx/compose/runtime/o;I)V", "Landroidx/compose/ui/w;", "modifier", "WatermarkSignatureContent", "(Landroidx/compose/ui/w;Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;LO/l;Landroidx/compose/runtime/o;II)V", "signature_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class SignatureDecorationKt {
    private static final void ImageSignatureContent-x_KDEd0(Image signature$Image0, long v, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x341F4C60);
        int v2 = (v1 & 14) == 0 ? (((s)o1).changed(signature$Image0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 91) != 18 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = a.alpha(t0, signature$Image0.getAlpha() / 100.0f);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            KDAsyncImageKt.AsyncImage(signature$Image0.getUri(), false, null, SizeKt.size-6HolHcs(t0, DpExtensionKt.toDpSize-Pq9zytI(v, ((s)o1), v2 >> 3 & 14)), null, null, ((s)o1), 0x1B0, 0x30);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(signature$Image0, v, v1) {
                final int $$changed;
                final Image $signature;
                final long $size;

                {
                    this.$signature = signature$Image0;
                    this.$size = v;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SignatureDecorationKt.access$ImageSignatureContent-x_KDEd0(this.$signature, this.$size, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void SignatureContent-x_KDEd0(Signature signature0, long v, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(1603957090);
        int v2 = (v1 & 14) == 0 ? (((s)o1).changed(signature0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 91) != 18 || !((s)o1).getSkipping()) {
            if(signature0 instanceof Image) {
                ((s)o1).startReplaceGroup(0x6C36E117);
                SignatureDecorationKt.ImageSignatureContent-x_KDEd0(((Image)signature0), v, ((s)o1), v2 & 0x70);
            }
            else if(signature0 instanceof Text) {
                ((s)o1).startReplaceGroup(0x6C36E16E);
                SignatureDecorationKt.TextSignatureContent-x_KDEd0(((Text)signature0), v, ((s)o1), v2 & 0x70);
            }
            else {
                ((s)o1).startReplaceGroup(1815536044);
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(signature0, v, v1) {
                final int $$changed;
                final Signature $signature;
                final long $size;

                {
                    this.$signature = signature0;
                    this.$size = v;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SignatureDecorationKt.access$SignatureContent-x_KDEd0(this.$signature, this.$size, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void SignatureDecoration(DecorationStatus decorationStatus0, l l0, Signature signature0, DecorationControllerInterface decorationControllerInterface0, o o0, int v) {
        A.checkNotNullParameter(decorationStatus0, "status");
        A.checkNotNullParameter(l0, "displayRect");
        A.checkNotNullParameter(signature0, "signature");
        A.checkNotNullParameter(decorationControllerInterface0, "decorationController");
        o o1 = ((s)o0).startRestartGroup(0x6576FCC1);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(decorationStatus0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(l0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changed(signature0) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changed(decorationControllerInterface0) ? 0x800 : 0x400);
        }
        if((v1 & 5851) != 1170 || !((s)o1).getSkipping()) {
            if(!(signature0 instanceof Text) || !((Text)signature0).getWatermark()) {
                ((s)o1).startReplaceGroup(0x3FEDB0ED);
                float f = r.getWidth-impl(l0.getSize-NH-jbRc());
                SignatureMetaData signatureMetaData0 = signature0.getMetaData();
                long v2 = MetaDataConverter.INSTANCE.createSize-xjbvk4A(f, signatureMetaData0);
                SignatureMetaData signatureMetaData1 = signature0.getMetaData();
                DecorationBoxKt.DecorationBox-vzil-yM(decorationStatus0, signature0, v2, l0, null, MetaDataConverter.INSTANCE.createMatrixForPhoto(l0, signatureMetaData1), decorationControllerInterface0, b.rememberComposableLambda(0x6DEA5AF, true, new q(signature0) {
                    final Signature $signature;

                    {
                        this.$signature = signature0;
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
                        SignatureDecorationKt.access$SignatureContent-x_KDEd0(this.$signature, v, o0, v1 << 3 & 0x70);
                    }
                }, ((s)o1), 54), ((s)o1), v1 & 14 | 0xC40000 | v1 >> 3 & 0x70 | v1 << 6 & 0x1C00 | v1 << 9 & 0x380000, 16);
            }
            else {
                ((s)o1).startReplaceGroup(0x3FEDAFB9);
                SignatureDecorationKt.WatermarkContainer(l0, b.rememberComposableLambda(105104830, true, new q(decorationStatus0, signature0, l0) {
                    final l $displayRect;
                    final Signature $signature;
                    final DecorationStatus $status;

                    {
                        this.$status = decorationStatus0;
                        this.$signature = signature0;
                        this.$displayRect = l0;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((C)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(C c0, o o0, int v) {
                        A.checkNotNullParameter(c0, "$this$WatermarkContainer");
                        if((v & 81) == 16 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        SignatureDecorationKt.WatermarkSignatureContent(ModifierKt.enabled(w.Companion, this.$status != DecorationStatus.Disabled), ((Text)this.$signature), this.$displayRect, o0, 0, 0);
                    }
                }, ((s)o1), 54), ((s)o1), v1 >> 3 & 14 | 0x30);
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(decorationStatus0, l0, signature0, decorationControllerInterface0, v) {
                final int $$changed;
                final DecorationControllerInterface $decorationController;
                final l $displayRect;
                final Signature $signature;
                final DecorationStatus $status;

                {
                    this.$status = decorationStatus0;
                    this.$displayRect = l0;
                    this.$signature = signature0;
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
                    SignatureDecorationKt.SignatureDecoration(this.$status, this.$displayRect, this.$signature, this.$decorationController, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void TextSignatureContent-x_KDEd0(Text signature$Text0, long v, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(1575179208);
        int v2 = (v1 & 14) == 0 ? (((s)o1).changed(signature$Text0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 91) != 18 || !((s)o1).getSkipping()) {
            TextData textData0 = signature$Text0.getTextData();
            TextKt.Text(textData0, r.getWidth-impl(v) / r.getWidth-impl(textData0.getBoundsSize-NH-jbRc()), null, o1, 0, 4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(signature$Text0, v, v1) {
                final int $$changed;
                final Text $signature;
                final long $size;

                {
                    this.$signature = signature$Text0;
                    this.$size = v;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SignatureDecorationKt.access$TextSignatureContent-x_KDEd0(this.$signature, this.$size, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void WatermarkContainer(l l0, q q0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xB0B28E62);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(l0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v1 & 91) != 18 || !((s)o1).getSkipping()) {
            float f = DpExtensionKt.toDp(l0.getLeft(), o1, 0);
            float f1 = DpExtensionKt.toDp(l0.getTop(), o1, 0);
            w w0 = androidx.compose.ui.draw.f.clipToBounds(SizeKt.size-6HolHcs(OffsetKt.offset-VpY3zN4(w.Companion, f, f1), DpExtensionKt.toDpSize-Pq9zytI(l0.getSize-NH-jbRc(), o1, 0)));
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            F f2 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f3 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f3.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f3, o2, n00, o2, f2);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w1, f3.getSetModifier());
            q0.invoke(BoxScopeInstance.INSTANCE, ((s)o1), ((int)((v1 << 6 & 0x1C00) >> 6 & 0x70 | 6)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(l0, q0, v) {
                final int $$changed;
                final q $content;
                final l $displayRect;

                {
                    this.$displayRect = l0;
                    this.$content = q0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SignatureDecorationKt.access$WatermarkContainer(this.$displayRect, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void WatermarkSignatureContent(w w0, Text signature$Text0, l l0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(signature$Text0, "signature");
        A.checkNotNullParameter(l0, "displayRect");
        o o1 = ((s)o0).startRestartGroup(-649940461);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changed(signature$Text0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changed(l0) ? 0x100 : 0x80);
        }
        if((v2 & 731) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            TextData textData0 = signature$Text0.getTextData();
            WatermarkDrawData signature$Text$Companion$WatermarkDrawData0 = signature$Text0.getWatermarkDrawData-uvyYCjk(l0.getSize-NH-jbRc());
            w w3 = w0.graphicsLayer(SizeKt.size-6HolHcs(SizeKt.wrapContentSize(w2, g.Companion.getTopStart(), true), DpExtensionKt.toDpSize-Pq9zytI(signature$Text$Companion$WatermarkDrawData0.getBoundsSize-NH-jbRc(), o1, 0)), new U7.l(signature$Text$Companion$WatermarkDrawData0, l0) {
                final l $displayRect;
                final WatermarkDrawData $drawData;

                {
                    this.$drawData = signature$Text$Companion$WatermarkDrawData0;
                    this.$displayRect = l0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((x0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(x0 x00) {
                    A.checkNotNullParameter(x00, "$this$graphicsLayer");
                    ((q1)x00).setTranslationX(-(r.getWidth-impl(this.$drawData.getBoundsSize-NH-jbRc()) - this.$displayRect.getWidth()) / 2.0f);
                    ((q1)x00).setTranslationY(-(r.getHeight-impl(this.$drawData.getBoundsSize-NH-jbRc()) - this.$displayRect.getHeight()) / 2.0f);
                    ((q1)x00).setRotationZ(-45.0f);
                }
            });
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            e.B(f1, ((s)o2), w4, ((s)o1), 0x3235D984);
            for(float f2 = 0.0f; f2 < r.getWidth-impl(signature$Text$Companion$WatermarkDrawData0.getBoundsSize-NH-jbRc()); f2 += signature$Text$Companion$WatermarkDrawData0.getPadding() + r.getWidth-impl(signature$Text$Companion$WatermarkDrawData0.getSignSize-NH-jbRc())) {
                ((s)o1).startReplaceGroup(1257002608);
                for(float f3 = 0.0f; f3 < r.getHeight-impl(signature$Text$Companion$WatermarkDrawData0.getBoundsSize-NH-jbRc()); f3 = signature$Text$Companion$WatermarkDrawData0.getPadding() + r.getHeight-impl(signature$Text$Companion$WatermarkDrawData0.getSignSize-NH-jbRc()) + f3) {
                    float f4 = DpExtensionKt.toDp(f2, ((s)o1), 0);
                    float f5 = DpExtensionKt.toDp(f3, ((s)o1), 0);
                    TextKt.Text(textData0, signature$Text$Companion$WatermarkDrawData0.getSignScale(), OffsetKt.offset-VpY3zN4(w.Companion, f4, f5), ((s)o1), 0, 0);
                }
                ((s)o1).endReplaceGroup();
            }
            boolean z = !z.B(((s)o1));
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, signature$Text0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $displayRect;
                final w $modifier;
                final Text $signature;

                {
                    this.$modifier = w0;
                    this.$signature = signature$Text0;
                    this.$displayRect = l0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SignatureDecorationKt.WatermarkSignatureContent(this.$modifier, this.$signature, this.$displayRect, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void access$ImageSignatureContent-x_KDEd0(Image signature$Image0, long v, o o0, int v1) {
        SignatureDecorationKt.ImageSignatureContent-x_KDEd0(signature$Image0, v, o0, v1);
    }

    public static final void access$SignatureContent-x_KDEd0(Signature signature0, long v, o o0, int v1) {
        SignatureDecorationKt.SignatureContent-x_KDEd0(signature0, v, o0, v1);
    }

    public static final void access$TextSignatureContent-x_KDEd0(Text signature$Text0, long v, o o0, int v1) {
        SignatureDecorationKt.TextSignatureContent-x_KDEd0(signature$Text0, v, o0, v1);
    }

    public static final void access$WatermarkContainer(l l0, q q0, o o0, int v) {
        SignatureDecorationKt.WatermarkContainer(l0, q0, o0, v);
    }
}

