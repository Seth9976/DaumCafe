package me.saket.telephoto.subsamplingimage;

import O.j;
import U7.l;
import U7.p;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.Q0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.e;
import androidx.compose.ui.graphics.q;
import androidx.compose.ui.layout.F0;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.w;
import g0.B;
import g0.c;
import g0.u;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import me.saket.telephoto.subsamplingimage.internal.m;
import me.saket.telephoto.subsamplingimage.internal.v;

public abstract class SubSamplingImageKt {
    public static final void SubSamplingImage(SubSamplingImageState subSamplingImageState0, w w0, String s, float f, d0 d00, o o0, int v, int v1) {
        d0 d01;
        float f1;
        w w1;
        int v2;
        A.checkNotNullParameter(subSamplingImageState0, "state");
        o o1 = ((s)o0).startRestartGroup(0x56A82D22);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(subSamplingImageState0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            w1 = w0;
        }
        else if((v & 0x70) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            f1 = f;
        }
        else if((v & 0x1C00) == 0) {
            f1 = f;
            v2 |= (((s)o1).changed(f1) ? 0x800 : 0x400);
        }
        else {
            f1 = f;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            d01 = d00;
        }
        else if((0xE000 & v) == 0) {
            d01 = d00;
            v2 |= (((s)o1).changed(d01) ? 0x4000 : 0x2000);
        }
        else {
            d01 = d00;
        }
        if((0xB6DB & v2) != 9362 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w1 = w.Companion;
            }
            if((v1 & 8) != 0) {
                f1 = 1.0f;
            }
            if((v1 & 16) != 0) {
                d01 = null;
            }
            ((s)o1).startReplaceableGroup(0xE2A708A4);
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = q.Paint();
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceableGroup();
            ((androidx.compose.ui.graphics.o)(((Q0)object0))).setAlpha(f1);
            ((androidx.compose.ui.graphics.o)(((Q0)object0))).setColorFilter(d01);
            me.saket.telephoto.subsamplingimage.SubSamplingImageKt.SubSamplingImage.onDraw.1 subSamplingImageKt$SubSamplingImage$onDraw$10 = new l(subSamplingImageState0, ((Q0)object0)) {
                final Q0 $paint;
                final SubSamplingImageState $state;

                {
                    this.$state = subSamplingImageState0;
                    this.$paint = q00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((DrawScope)object0));
                    return L.INSTANCE;
                }

                public final void invoke(DrawScope drawScope0) {
                    int v11;
                    int v10;
                    int v7;
                    int v6;
                    A.checkNotNullParameter(drawScope0, "$this$null");
                    List list0 = this.$state.getTiles$sub_sampling_image_release();
                    SubSamplingImageState subSamplingImageState0 = this.$state;
                    Q0 q00 = this.$paint;
                    int v = list0.size();
                    int v1 = 0;
                    while(v1 < v) {
                        m m0 = (m)list0.get(v1);
                        if(m0.getBitmap() == null || !subSamplingImageState0.isImageLoaded()) {
                            v6 = v1;
                            v7 = v;
                        }
                        else {
                            Canvas canvas0 = e.getNativeCanvas(((b)drawScope0.getDrawContext()).getCanvas());
                            Bitmap bitmap0 = androidx.compose.ui.graphics.m.asAndroidBitmap(m0.getBitmap());
                            A0 a00 = m0.getBitmap();
                            if(a00 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            me.saket.telephoto.subsamplingimage.internal.w.access$getMatrix().reset();
                            float[] arr_f = me.saket.telephoto.subsamplingimage.internal.w.access$getSourceCoordinates$p();
                            int v2 = ((androidx.compose.ui.graphics.l)a00).getWidth();
                            int v3 = ((androidx.compose.ui.graphics.l)a00).getWidth();
                            int v4 = ((androidx.compose.ui.graphics.l)a00).getHeight();
                            int v5 = ((androidx.compose.ui.graphics.l)a00).getHeight();
                            arr_f[0] = 0.0f;
                            arr_f[1] = 0.0f;
                            arr_f[2] = (float)v2;
                            arr_f[3] = 0.0f;
                            arr_f[4] = (float)v3;
                            arr_f[5] = (float)v4;
                            arr_f[6] = 0.0f;
                            arr_f[7] = (float)v5;
                            switch(v.$EnumSwitchMapping$0[m0.getOrientation().ordinal()]) {
                                case 1: {
                                    v6 = v1;
                                    v7 = v;
                                    float[] arr_f1 = me.saket.telephoto.subsamplingimage.internal.w.access$getDestinationCoordinates$p();
                                    arr_f1[0] = (float)m0.getBounds().getLeft();
                                    arr_f1[1] = (float)m0.getBounds().getTop();
                                    arr_f1[2] = (float)m0.getBounds().getRight();
                                    arr_f1[3] = (float)m0.getBounds().getTop();
                                    arr_f1[4] = (float)m0.getBounds().getRight();
                                    arr_f1[5] = (float)m0.getBounds().getBottom();
                                    arr_f1[6] = (float)m0.getBounds().getLeft();
                                    arr_f1[7] = (float)m0.getBounds().getBottom();
                                    break;
                                }
                                case 2: {
                                    v6 = v1;
                                    v7 = v;
                                    float[] arr_f2 = me.saket.telephoto.subsamplingimage.internal.w.access$getDestinationCoordinates$p();
                                    arr_f2[0] = (float)m0.getBounds().getRight();
                                    arr_f2[1] = (float)m0.getBounds().getTop();
                                    arr_f2[2] = (float)m0.getBounds().getRight();
                                    arr_f2[3] = (float)m0.getBounds().getBottom();
                                    arr_f2[4] = (float)m0.getBounds().getLeft();
                                    arr_f2[5] = (float)m0.getBounds().getBottom();
                                    arr_f2[6] = (float)m0.getBounds().getLeft();
                                    arr_f2[7] = (float)m0.getBounds().getTop();
                                    break;
                                }
                                case 3: {
                                    v6 = v1;
                                    v7 = v;
                                    float[] arr_f3 = me.saket.telephoto.subsamplingimage.internal.w.access$getDestinationCoordinates$p();
                                    arr_f3[0] = (float)m0.getBounds().getRight();
                                    arr_f3[1] = (float)m0.getBounds().getBottom();
                                    arr_f3[2] = (float)m0.getBounds().getLeft();
                                    arr_f3[3] = (float)m0.getBounds().getBottom();
                                    arr_f3[4] = (float)m0.getBounds().getLeft();
                                    arr_f3[5] = (float)m0.getBounds().getTop();
                                    arr_f3[6] = (float)m0.getBounds().getRight();
                                    arr_f3[7] = (float)m0.getBounds().getTop();
                                    break;
                                }
                                case 4: {
                                    float[] arr_f4 = me.saket.telephoto.subsamplingimage.internal.w.access$getDestinationCoordinates$p();
                                    v6 = v1;
                                    v7 = v;
                                    arr_f4[0] = (float)m0.getBounds().getLeft();
                                    arr_f4[1] = (float)m0.getBounds().getBottom();
                                    arr_f4[2] = (float)m0.getBounds().getLeft();
                                    arr_f4[3] = (float)m0.getBounds().getTop();
                                    arr_f4[4] = (float)m0.getBounds().getRight();
                                    arr_f4[5] = (float)m0.getBounds().getTop();
                                    arr_f4[6] = (float)m0.getBounds().getRight();
                                    arr_f4[7] = (float)m0.getBounds().getBottom();
                                    break;
                                }
                                default: {
                                    v6 = v1;
                                    v7 = v;
                                }
                            }
                            me.saket.telephoto.subsamplingimage.internal.w.access$getMatrix().setPolyToPoly(me.saket.telephoto.subsamplingimage.internal.w.access$getSourceCoordinates$p(), 0, me.saket.telephoto.subsamplingimage.internal.w.access$getDestinationCoordinates$p(), 0, 4);
                            canvas0.drawBitmap(bitmap0, me.saket.telephoto.subsamplingimage.internal.w.access$getMatrix(), ((androidx.compose.ui.graphics.o)q00).asFrameworkPaint());
                        }
                        if(subSamplingImageState0.getShowTileBounds$sub_sampling_image_release()) {
                            long v8 = b0.Companion.getBlack-0d7_KjU();
                            long v9 = m0.getBounds().getTopLeft-nOcc-ac();
                            v10 = v6;
                            v11 = v7;
                            DrawScope.drawRect-n-J9OG0$default(drawScope0, v8, j.Offset(u.getX-impl(v9), u.getY-impl(v9)), B.toSize-ozmzZPI(m0.getBounds().getSize-YbymL2g()), 0.0f, new androidx.compose.ui.graphics.drawscope.o(drawScope0.toPx-0680j_4(2.0f), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
                        }
                        else {
                            v10 = v6;
                            v11 = v7;
                        }
                        v1 = v10 + 1;
                        v = v11;
                    }
                }
            };
            w w2 = s == null ? w1 : androidx.compose.ui.semantics.q.semantics$default(w1, false, new SubSamplingImageKt.contentDescription.1(s), 1, null);
            ((s)o1).startReplaceableGroup(0x44FAF204);
            boolean z = ((s)o1).changed(subSamplingImageState0);
            Object object1 = ((s)o1).rememberedValue();
            if(z || object1 == n0.getEmpty()) {
                object1 = new l(subSamplingImageState0) {
                    final SubSamplingImageState $state;

                    {
                        this.$state = subSamplingImageState0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke-ozmzZPI(((g0.A)object0).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-ozmzZPI(long v) {
                        g0.A a0 = g0.A.box-impl(v);
                        this.$state.setCanvasSize-fhxjrPA$sub_sampling_image_release(a0);
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).endReplaceableGroup();
            w w3 = i.drawBehind(F0.onSizeChanged(w2, ((l)object1)), subSamplingImageKt$SubSamplingImage$onDraw$10);
            g0.A a0 = subSamplingImageState0.getImageSize-bOM6tXw();
            if(a0 != null) {
                w3 = W.layout(w3, new SubSamplingImageKt.wrapContentSizeIfNeeded.1(a0));
            }
            BoxKt.Box(w3, ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(subSamplingImageState0, w1, s, f1, d01, v, v1) {
                final int $$changed;
                final int $$default;
                final float $alpha;
                final d0 $colorFilter;
                final String $contentDescription;
                final w $modifier;
                final SubSamplingImageState $state;

                {
                    this.$state = subSamplingImageState0;
                    this.$modifier = w0;
                    this.$contentDescription = s;
                    this.$alpha = f;
                    this.$colorFilter = d00;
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
                    SubSamplingImageKt.SubSamplingImage(this.$state, this.$modifier, this.$contentDescription, this.$alpha, this.$colorFilter, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    // 去混淆评级： 低(20)
    public static final boolean access$getHasFixedSize-BRTryo0(long v) {
        return c.getHasFixedWidth-impl(v) && c.getHasFixedHeight-impl(v);
    }
}

