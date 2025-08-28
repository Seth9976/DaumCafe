package dev.chrisbanes.haze;

import O.i;
import Z7.B;
import androidx.compose.ui.graphics.P0;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.sequences.SequencesKt___SequencesKt;

public final class ScrimImpl implements a {
    public List a;

    public ScrimImpl() {
        super();
        this.a = h0.emptyList();
    }

    public static final long access$boostAlphaForBlurRadius-Wjb4LcI(ScrimImpl scrimImpl0, long v, float f) {
        scrimImpl0.getClass();
        return b0.copy-wmQWz5c$default(v, B.coerceAtMost(b0.getAlpha-impl(v) * (f / 72.0f + 1.0f), 1.0f), 0.0f, 0.0f, 0.0f, 14, null);
    }

    @Override  // dev.chrisbanes.haze.a
    public void draw(f f0) {
        A.checkNotNullParameter(f0, "<this>");
        ((Y)f0).drawContent();
        for(Object object0: this.a) {
            long v = ((p)object0).getBounds().getTopLeft-F1C5BW0();
            float f1 = i.getX-impl(v);
            float f2 = i.getY-impl(v);
            ((d)((b)((Y)f0).getDrawContext()).getTransform()).translate(f1, f2);
            DrawScope.drawPath-LG529CI$default(((Y)f0), ((p)object0).getPath(), ((p)object0).getTint-0d7_KjU(), 0.0f, null, null, 0, 60, null);
            ((d)((b)((Y)f0).getDrawContext()).getTransform()).translate(-f1, -f2);
        }
    }

    @Override  // dev.chrisbanes.haze.a
    public boolean update-38CYSgM(h h0, j j0, long v, e e0, LayoutDirection layoutDirection0) {
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(j0, "defaultStyle");
        A.checkNotNullParameter(e0, "density");
        A.checkNotNullParameter(layoutDirection0, "layoutDirection");
        for(Object object0: SequencesKt___SequencesKt.map(s0.asSequence(this.a), dev.chrisbanes.haze.ScrimImpl.update.1.INSTANCE)) {
            l.releasePath(dev.chrisbanes.haze.b.access$getPathPool(), ((U0)object0));
        }
        this.a = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filter(s0.asSequence(h0.getAreas()), dev.chrisbanes.haze.ScrimImpl.update.3.INSTANCE), new U7.l(j0, this, layoutDirection0, e0) {
            final j $defaultStyle;
            final e $density;
            final LayoutDirection $layoutDirection;
            final long $position;

            {
                this.$position = v;
                this.$defaultStyle = j0;
                ScrimImpl.this = scrimImpl0;
                this.$layoutDirection = layoutDirection0;
                this.$density = e0;
                super(1);
            }

            public final p invoke(c c0) {
                A.checkNotNullParameter(c0, "area");
                O.l l0 = dev.chrisbanes.haze.f.boundsInLocal-Uv8p0NA(c0, this.$position);
                if(l0 == null) {
                    return null;
                }
                j j0 = c0.getStyle();
                j j1 = dev.chrisbanes.haze.f.resolveStyle(this.$defaultStyle, j0);
                U0 u00 = l.acquireOrCreate(dev.chrisbanes.haze.b.access$getPathPool());
                P0.addOutline(u00, c0.getShape().createOutline-Pq9zytI(l0.getSize-NH-jbRc(), this.$layoutDirection, this.$density));
                return new p(ScrimImpl.access$boostAlphaForBlurRadius-Wjb4LcI(ScrimImpl.this, j1.getTint-0d7_KjU(), j1.getBlurRadius-D9Ej5fM()), l0, u00, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }));
        return true;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class dev.chrisbanes.haze.ScrimImpl.update.1 extends PropertyReference1Impl {
            public static final dev.chrisbanes.haze.ScrimImpl.update.1 INSTANCE;

            static {
                dev.chrisbanes.haze.ScrimImpl.update.1.INSTANCE = new dev.chrisbanes.haze.ScrimImpl.update.1();
            }

            public dev.chrisbanes.haze.ScrimImpl.update.1() {
                super(p.class, "path", "getPath()Landroidx/compose/ui/graphics/Path;", 0);
            }

            @Override  // kotlin.jvm.internal.PropertyReference1Impl
            public Object get(Object object0) {
                return ((p)object0).getPath();
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldev/chrisbanes/haze/c;", "it", "", "invoke", "(Ldev/chrisbanes/haze/c;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class dev.chrisbanes.haze.ScrimImpl.update.3 extends Lambda implements U7.l {
            public static final dev.chrisbanes.haze.ScrimImpl.update.3 INSTANCE;

            static {
                dev.chrisbanes.haze.ScrimImpl.update.3.INSTANCE = new dev.chrisbanes.haze.ScrimImpl.update.3();
            }

            public dev.chrisbanes.haze.ScrimImpl.update.3() {
                super(1);
            }

            public final Boolean invoke(c c0) {
                A.checkNotNullParameter(c0, "it");
                return Boolean.valueOf(c0.isValid());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }

    }
}

