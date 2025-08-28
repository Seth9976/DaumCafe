package d0;

import android.graphics.Paint;
import android.text.Layout.Alignment;
import android.text.Layout;
import b0.G;

public abstract class e {
    public static final float getEllipsizedLeftPadding(Layout layout0, int v, Paint paint0) {
        float f = layout0.getLineLeft(v);
        if(G.isLineEllipsized(layout0, v) && layout0.getParagraphDirection(v) == 1 && f < 0.0f) {
            int v1 = layout0.getLineStart(v);
            float f1 = layout0.getPrimaryHorizontal(layout0.getEllipsisStart(v) + v1);
            float f2 = paint0.measureText("…") + (f1 - f);
            Layout.Alignment layout$Alignment0 = layout0.getParagraphAlignment(v);
            return (layout$Alignment0 == null ? -1 : d.$EnumSwitchMapping$0[layout$Alignment0.ordinal()]) == 1 ? (((float)layout0.getWidth()) - f2) / 2.0f + Math.abs(f) : ((float)layout0.getWidth()) - f2 + Math.abs(f);
        }
        return 0.0f;
    }

    public static float getEllipsizedLeftPadding$default(Layout layout0, int v, Paint paint0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            paint0 = layout0.getPaint();
        }
        return e.getEllipsizedLeftPadding(layout0, v, paint0);
    }

    public static final float getEllipsizedRightPadding(Layout layout0, int v, Paint paint0) {
        int v1 = -1;
        if(G.isLineEllipsized(layout0, v) && layout0.getParagraphDirection(v) == -1 && ((float)layout0.getWidth()) < layout0.getLineRight(v)) {
            int v2 = layout0.getLineStart(v);
            float f = layout0.getPrimaryHorizontal(layout0.getEllipsisStart(v) + v2);
            float f1 = layout0.getLineRight(v);
            float f2 = paint0.measureText("…") + (f1 - f);
            Layout.Alignment layout$Alignment0 = layout0.getParagraphAlignment(v);
            if(layout$Alignment0 != null) {
                v1 = d.$EnumSwitchMapping$0[layout$Alignment0.ordinal()];
            }
            return v1 == 1 ? ((float)layout0.getWidth()) - layout0.getLineRight(v) - (((float)layout0.getWidth()) - f2) / 2.0f : ((float)layout0.getWidth()) - layout0.getLineRight(v) - (((float)layout0.getWidth()) - f2);
        }
        return 0.0f;
    }

    public static float getEllipsizedRightPadding$default(Layout layout0, int v, Paint paint0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            paint0 = layout0.getPaint();
        }
        return e.getEllipsizedRightPadding(layout0, v, paint0);
    }
}

