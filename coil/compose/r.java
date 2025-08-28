package coil.compose;

import U7.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.w;

public abstract class r {
    public static final void AsyncImage-3HmZ8SU(Object object0, String s, w w0, l l0, l l1, g g0, B b0, float f, d0 d00, int v, o o0, int v1, int v2) {
        ((s)o0).startReplaceableGroup(0xC7E194D4);
        w w1 = (v2 & 4) == 0 ? w0 : w.Companion;
        l l2 = (v2 & 8) == 0 ? l0 : AsyncImagePainter.Companion.getDefaultTransform();
        AsyncImageKt.AsyncImage-MvsnxeU(object0, s, ImageLoaderProvidableCompositionLocal.getCurrent(p.getLocalImageLoader(), ((s)o0), 6), w1, l2, ((v2 & 16) == 0 ? l1 : null), ((v2 & 0x20) == 0 ? g0 : g.Companion.getCenter()), ((v2 & 0x40) == 0 ? b0 : B.Companion.getFit()), ((v2 & 0x80) == 0 ? f : 1.0f), ((v2 & 0x100) == 0 ? d00 : null), ((v2 & 0x200) == 0 ? v : DrawScope.Companion.getDefaultFilterQuality-f-v9h1I()), ((s)o0), v1 & 0x70 | 520 | v1 << 3 & 0x1C00 | 0xE000 & v1 << 3 | 0x70000 & v1 << 3 | 0x380000 & v1 << 3 | 0x1C00000 & v1 << 3 | 0xE000000 & v1 << 3 | v1 << 3 & 0x70000000, v1 >> 27 & 14, 0);
        ((s)o0).endReplaceableGroup();
    }

    public static final void AsyncImage-ylYTKUw(Object object0, String s, w w0, Painter painter0, Painter painter1, Painter painter2, l l0, l l1, l l2, g g0, B b0, float f, d0 d00, int v, o o0, int v1, int v2, int v3) {
        ((s)o0).startReplaceableGroup(2027616330);
        w w1 = (v3 & 4) == 0 ? w0 : w.Companion;
        Painter painter3 = (v3 & 16) == 0 ? painter1 : null;
        AsyncImageKt.AsyncImage-Q4Kwu38(object0, s, ImageLoaderProvidableCompositionLocal.getCurrent(p.getLocalImageLoader(), ((s)o0), 6), w1, ((v3 & 8) == 0 ? painter0 : null), painter3, ((v3 & 0x20) == 0 ? painter2 : painter3), ((v3 & 0x40) == 0 ? l0 : null), ((v3 & 0x80) == 0 ? l1 : null), ((v3 & 0x100) == 0 ? l2 : null), ((v3 & 0x200) == 0 ? g0 : g.Companion.getCenter()), ((v3 & 0x400) == 0 ? b0 : B.Companion.getFit()), ((v3 & 0x800) == 0 ? f : 1.0f), ((v3 & 0x1000) == 0 ? d00 : null), ((v3 & 0x2000) == 0 ? v : DrawScope.Companion.getDefaultFilterQuality-f-v9h1I()), ((s)o0), v1 & 0x70 | 0x248208 | v1 << 3 & 0x1C00 | 0x1C00000 & v1 << 3 | 0xE000000 & v1 << 3 | v1 << 3 & 0x70000000, v1 >> 27 & 14 | v2 << 3 & 0x70 | v2 << 3 & 0x380 | v2 << 3 & 0x1C00 | v2 << 3 & 0xE000, 0);
        ((s)o0).endReplaceableGroup();
    }
}

