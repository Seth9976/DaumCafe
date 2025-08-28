package com.kakao.kandinsky.designsystem.common;

import O.i;
import U7.a;
import U7.l;
import U7.q;
import W7.d;
import android.graphics.Canvas;
import androidx.compose.ui.graphics.K1;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.e;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.w;
import com.kakao.kandinsky.designsystem.util.Transform;
import g0.c;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A\u0019\u0010\u0002\u001A\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001A$\u0010\n\u001A\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001A\u0019\u0010\r\u001A\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\r\u0010\u000E\u001A\u001F\u0010\u0012\u001A\u00020\u0000*\u00020\u00002\f\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00100\u000F¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/w;", "", "enabled", "(Landroidx/compose/ui/w;Z)Landroidx/compose/ui/w;", "Landroidx/compose/ui/graphics/b0;", "dimColor", "LO/l;", "clearRect", "dim-bw27NRU", "(Landroidx/compose/ui/w;JLO/l;)Landroidx/compose/ui/w;", "dim", "Lcom/kakao/kandinsky/designsystem/util/Transform;", "transform", "graphicsLayer", "(Landroidx/compose/ui/w;Lcom/kakao/kandinsky/designsystem/util/Transform;)Landroidx/compose/ui/w;", "Lkotlin/Function0;", "LO/i;", "offsetProvider", "centerOffset", "(Landroidx/compose/ui/w;LU7/a;)Landroidx/compose/ui/w;", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ModifierKt {
    public static final w centerOffset(w w0, a a0) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(a0, "offsetProvider");
        return W.layout(w0, new q(a0) {
            final a $offsetProvider;

            {
                this.$offsetProvider = a0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((c)object2).unbox-impl());
            }

            public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
                A.checkNotNullParameter(q00, "$this$layout");
                A.checkNotNullParameter(m00, "measurable");
                N0 n00 = m00.measure-BRTryo0(v);
                return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l(n00) {
                    final a $offsetProvider;
                    final N0 $placeable;

                    {
                        this.$offsetProvider = a0;
                        this.$placeable = n00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((M0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(M0 m00) {
                        A.checkNotNullParameter(m00, "$this$layout");
                        long v = ((i)this.$offsetProvider.invoke()).unbox-impl();
                        int v1 = d.roundToInt(i.getX-impl(v) - ((float)this.$placeable.getWidth()) / 2.0f);
                        int v2 = d.roundToInt(i.getY-impl(v) - ((float)this.$placeable.getHeight()) / 2.0f);
                        M0.placeRelative$default(m00, this.$placeable, v1, v2, 0.0f, 4, null);
                    }
                }, 4, null);
            }
        });
    }

    public static final w dim-bw27NRU(w w0, long v, O.l l0) {
        A.checkNotNullParameter(w0, "$this$dim");
        A.checkNotNullParameter(l0, "clearRect");
        return androidx.compose.ui.draw.i.drawWithContent(w0, new l(v, l0) {
            final O.l $clearRect;
            final long $dimColor;

            {
                this.$dimColor = v;
                this.$clearRect = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((f)object0));
                return L.INSTANCE;
            }

            public final void invoke(f f0) {
                A.checkNotNullParameter(f0, "$this$drawWithContent");
                Canvas canvas0 = e.getNativeCanvas(((b)((Y)f0).getDrawContext()).getCanvas());
                int v = canvas0.saveLayer(null, null);
                long v1 = ((Y)f0).getSize-NH-jbRc();
                DrawScope.drawRect-n-J9OG0$default(((Y)f0), this.$dimColor, i.Companion.getZero-F1C5BW0(), v1, 0.0f, null, null, 0, 120, null);
                long v2 = b0.Companion.getTransparent-0d7_KjU();
                long v3 = this.$clearRect.getSize-NH-jbRc();
                int v4 = K.Companion.getClear-0nO6VwU();
                DrawScope.drawRect-n-J9OG0$default(((Y)f0), v2, this.$clearRect.getTopLeft-F1C5BW0(), v3, 0.0f, null, null, v4, 56, null);
                canvas0.restoreToCount(v);
                ((Y)f0).drawContent();
            }
        });
    }

    public static final w enabled(w w0, boolean z) {
        A.checkNotNullParameter(w0, "<this>");
        return z ? androidx.compose.ui.draw.a.alpha(w0, 1.0f) : androidx.compose.ui.draw.a.alpha(w0, 0.2f);
    }

    public static final w graphicsLayer(w w0, Transform transform0) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(transform0, "transform");
        return w0.graphicsLayer(w0, new l(transform0) {
            final Transform $transform;

            {
                this.$transform = transform0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((x0)object0));
                return L.INSTANCE;
            }

            public final void invoke(x0 x00) {
                A.checkNotNullParameter(x00, "$this$graphicsLayer");
                ((q1)x00).setTransformOrigin-__ExYCQ(K1.TransformOrigin(0.0f, 0.0f));
                ((q1)x00).setTranslationX(this.$transform.getTransitionX());
                ((q1)x00).setTranslationY(this.$transform.getTransitionY());
                ((q1)x00).setRotationZ(this.$transform.getRotateZ());
                ((q1)x00).setScaleX(this.$transform.getScaleX());
                ((q1)x00).setScaleY(this.$transform.getScaleY());
            }
        });
    }
}

