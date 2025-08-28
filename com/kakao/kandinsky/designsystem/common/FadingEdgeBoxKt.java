package com.kakao.kandinsky.designsystem.common;

import O.r;
import U7.l;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.draw.j;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.O;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.n0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.t;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\n\u001A2\u0010\b\u001A\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00012\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001A2\u0010\f\u001A\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00012\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u000B\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\r"}, d2 = {"Landroidx/compose/ui/w;", "Lg0/j;", "fadingEdgeSize", "", "fadingLeft", "fadingRight", "horizontalFadingEdge-ziNgDLE", "(Landroidx/compose/ui/w;FZZ)Landroidx/compose/ui/w;", "horizontalFadingEdge", "fadingTop", "fadingBottom", "verticalFadingEdge-ziNgDLE", "verticalFadingEdge", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class FadingEdgeBoxKt {
    public static final w horizontalFadingEdge-ziNgDLE(w w0, float f, boolean z, boolean z1) {
        A.checkNotNullParameter(w0, "$this$horizontalFadingEdge");
        return i.drawWithCache(w0.graphicsLayer-Ap8cVGQ$default(w0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, n0.Companion.getOffscreen--NrFUSI(), 0xFFFF, null), new l(f, z, z1) {
            final float $fadingEdgeSize;
            final boolean $fadingLeft;
            final boolean $fadingRight;

            {
                this.$fadingEdgeSize = f;
                this.$fadingLeft = z;
                this.$fadingRight = z1;
                super(1);
            }

            public final j invoke(CacheDrawScope cacheDrawScope0) {
                long v;
                Float float0;
                A.checkNotNullParameter(cacheDrawScope0, "$this$drawWithCache");
                float f = cacheDrawScope0.toPx-0680j_4(this.$fadingEdgeSize) / r.getWidth-impl(cacheDrawScope0.getSize-NH-jbRc());
                O o0 = P.Companion;
                if(this.$fadingLeft) {
                    float0 = f;
                    v = b0.Companion.getTransparent-0d7_KjU();
                }
                else {
                    float0 = 0.0f;
                    v = b0.Companion.getBlack-0d7_KjU();
                }
                Pair pair0 = t.to(float0, b0.box-impl(v));
                Pair pair1 = t.to(0.1f, b0.box-impl(b0.Companion.getBlack-0d7_KjU()));
                Pair pair2 = t.to(0.9f, b0.box-impl(b0.Companion.getBlack-0d7_KjU()));
                return this.$fadingRight ? cacheDrawScope0.onDrawWithContent(new l() {
                    final P $brush;

                    {
                        this.$brush = p0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((f)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(f f0) {
                        A.checkNotNullParameter(f0, "$this$onDrawWithContent");
                        ((Y)f0).drawContent();
                        DrawScope.drawRect-AsUm42w$default(((Y)f0), this.$brush, 0L, 0L, 0.0f, null, null, K.Companion.getDstIn-0nO6VwU(), 62, null);
                    }
                }) : cacheDrawScope0.onDrawWithContent(new l() {
                    final P $brush;

                    {
                        this.$brush = p0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((f)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(f f0) {
                        A.checkNotNullParameter(f0, "$this$onDrawWithContent");
                        ((Y)f0).drawContent();
                        DrawScope.drawRect-AsUm42w$default(((Y)f0), this.$brush, 0L, 0L, 0.0f, null, null, K.Companion.getDstIn-0nO6VwU(), 62, null);
                    }
                });
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((CacheDrawScope)object0));
            }
        });
    }

    public static w horizontalFadingEdge-ziNgDLE$default(w w0, float f, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            f = 4.0f;
        }
        if((v & 2) != 0) {
            z = true;
        }
        if((v & 4) != 0) {
            z1 = true;
        }
        return FadingEdgeBoxKt.horizontalFadingEdge-ziNgDLE(w0, f, z, z1);
    }

    public static final w verticalFadingEdge-ziNgDLE(w w0, float f, boolean z, boolean z1) {
        A.checkNotNullParameter(w0, "$this$verticalFadingEdge");
        return i.drawWithCache(w0.graphicsLayer-Ap8cVGQ$default(w0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, n0.Companion.getOffscreen--NrFUSI(), 0xFFFF, null), new l(f, z, z1) {
            final boolean $fadingBottom;
            final float $fadingEdgeSize;
            final boolean $fadingTop;

            {
                this.$fadingEdgeSize = f;
                this.$fadingTop = z;
                this.$fadingBottom = z1;
                super(1);
            }

            public final j invoke(CacheDrawScope cacheDrawScope0) {
                long v;
                Float float0;
                A.checkNotNullParameter(cacheDrawScope0, "$this$drawWithCache");
                float f = cacheDrawScope0.toPx-0680j_4(this.$fadingEdgeSize) / r.getHeight-impl(cacheDrawScope0.getSize-NH-jbRc());
                O o0 = P.Companion;
                if(this.$fadingTop) {
                    float0 = f;
                    v = b0.Companion.getTransparent-0d7_KjU();
                }
                else {
                    float0 = 0.0f;
                    v = b0.Companion.getBlack-0d7_KjU();
                }
                Pair pair0 = t.to(float0, b0.box-impl(v));
                Pair pair1 = t.to(0.1f, b0.box-impl(b0.Companion.getBlack-0d7_KjU()));
                Pair pair2 = t.to(0.9f, b0.box-impl(b0.Companion.getBlack-0d7_KjU()));
                return this.$fadingBottom ? cacheDrawScope0.onDrawWithContent(new l() {
                    final P $brush;

                    {
                        this.$brush = p0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((f)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(f f0) {
                        A.checkNotNullParameter(f0, "$this$onDrawWithContent");
                        ((Y)f0).drawContent();
                        DrawScope.drawRect-AsUm42w$default(((Y)f0), this.$brush, 0L, 0L, 0.0f, null, null, K.Companion.getDstIn-0nO6VwU(), 62, null);
                    }
                }) : cacheDrawScope0.onDrawWithContent(new l() {
                    final P $brush;

                    {
                        this.$brush = p0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((f)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(f f0) {
                        A.checkNotNullParameter(f0, "$this$onDrawWithContent");
                        ((Y)f0).drawContent();
                        DrawScope.drawRect-AsUm42w$default(((Y)f0), this.$brush, 0L, 0L, 0.0f, null, null, K.Companion.getDstIn-0nO6VwU(), 62, null);
                    }
                });
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((CacheDrawScope)object0));
            }
        });
    }

    public static w verticalFadingEdge-ziNgDLE$default(w w0, float f, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            f = 4.0f;
        }
        if((v & 2) != 0) {
            z = true;
        }
        if((v & 4) != 0) {
            z1 = true;
        }
        return FadingEdgeBoxKt.verticalFadingEdge-ziNgDLE(w0, f, z, z1);
    }
}

