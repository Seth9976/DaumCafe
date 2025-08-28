package androidx.compose.foundation.text;

import B.e;
import O.i;
import O.r;
import U7.l;
import U7.q;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt;
import androidx.compose.foundation.text.selection.W;
import androidx.compose.foundation.text.selection.X;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.j;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.drawscope.k;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AndroidCursorHandle_androidKt.drawCursorHandle.1 extends Lambda implements q {
    public static final AndroidCursorHandle_androidKt.drawCursorHandle.1 INSTANCE;

    static {
        AndroidCursorHandle_androidKt.drawCursorHandle.1.INSTANCE = new AndroidCursorHandle_androidKt.drawCursorHandle.1();
    }

    public AndroidCursorHandle_androidKt.drawCursorHandle.1() {
        super(3);
    }

    public final w invoke(w w0, o o0, int v) {
        ((s)o0).startReplaceGroup(0x813A1807);
        long v1 = ((W)((s)o0).consume(X.getLocalTextSelectionColors())).getHandleColor-0d7_KjU();
        t t0 = w.Companion;
        boolean z = ((s)o0).changed(v1);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new l() {
                final long $handleColor;

                {
                    this.$handleColor = v;
                    super(1);
                }

                public final j invoke(CacheDrawScope cacheDrawScope0) {
                    float f = r.getWidth-impl(cacheDrawScope0.getSize-NH-jbRc());
                    return cacheDrawScope0.onDrawWithContent(new l(AndroidSelectionHandles_androidKt.createHandleImage(cacheDrawScope0, f / 2.0f), c0.tint-xETnrds$default(d0.Companion, this.$handleColor, 0, 2, null)) {
                        final d0 $colorFilter;
                        final A0 $imageBitmap;
                        final float $radius;

                        {
                            this.$radius = f;
                            this.$imageBitmap = a00;
                            this.$colorFilter = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((f)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(f f0) {
                            Y y0 = (Y)f0;
                            y0.drawContent();
                            b b0 = (b)y0.getDrawContext();
                            long v = b0.getSize-NH-jbRc();
                            b0.getCanvas().save();
                            try {
                                k k0 = b0.getTransform();
                                k.translate$default(k0, this.$radius, 0.0f, 2, null);
                                ((d)k0).rotate-Uv8p0NA(45.0f, i.Companion.getZero-F1C5BW0());
                                DrawScope.drawImage-gbVJVH8$default(y0, this.$imageBitmap, 0L, 0.0f, null, this.$colorFilter, 0, 46, null);
                            }
                            catch(Throwable throwable0) {
                                e.A(b0, v);
                                throw throwable0;
                            }
                            e.A(b0, v);
                        }
                    });
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((CacheDrawScope)object0));
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        w w1 = w0.then(androidx.compose.ui.draw.i.drawWithCache(t0, ((l)object0)));
        ((s)o0).endReplaceGroup();
        return w1;
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
    }
}

