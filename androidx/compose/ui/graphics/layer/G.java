package androidx.compose.ui.graphics.layer;

import O.j;
import O.o;
import O.s;
import androidx.compose.ui.graphics.L0;
import androidx.compose.ui.graphics.M0;
import androidx.compose.ui.graphics.N0;
import androidx.compose.ui.graphics.O0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;

public abstract class g {
    public static final float DefaultCameraDistance = 8.0f;

    public static final void drawLayer(DrawScope drawScope0, GraphicsLayer graphicsLayer0) {
        graphicsLayer0.draw$ui_graphics_release(((b)drawScope0.getDrawContext()).getCanvas(), ((b)drawScope0.getDrawContext()).getGraphicsLayer());
    }

    public static final void setOutline(GraphicsLayer graphicsLayer0, O0 o00) {
        if(o00 instanceof M0) {
            graphicsLayer0.setRectOutline-tz77jQw(j.Offset(((M0)o00).getRect().getLeft(), ((M0)o00).getRect().getTop()), s.Size(((M0)o00).getRect().getWidth(), ((M0)o00).getRect().getHeight()));
            return;
        }
        if(o00 instanceof L0) {
            graphicsLayer0.setPathOutline(((L0)o00).getPath());
            return;
        }
        if(o00 instanceof N0) {
            if(((N0)o00).getRoundRectPath$ui_graphics_release() != null) {
                graphicsLayer0.setPathOutline(((N0)o00).getRoundRectPath$ui_graphics_release());
                return;
            }
            o o0 = ((N0)o00).getRoundRect();
            graphicsLayer0.setRoundRectOutline-TNW_H78(j.Offset(o0.getLeft(), o0.getTop()), s.Size(o0.getWidth(), o0.getHeight()), O.b.getX-impl(o0.getBottomLeftCornerRadius-kKHJgLs()));
        }
    }
}

