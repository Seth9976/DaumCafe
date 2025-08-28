package androidx.compose.ui.text.platform.style;

import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.ui.graphics.A1;
import androidx.compose.ui.graphics.B1;
import androidx.compose.ui.graphics.C1;
import androidx.compose.ui.graphics.D1;
import androidx.compose.ui.graphics.W0;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.drawscope.m;
import androidx.compose.ui.graphics.drawscope.o;
import androidx.compose.ui.graphics.t;
import kotlin.jvm.internal.A;

public final class a extends CharacterStyle implements UpdateAppearance {
    public static final int $stable = 8;
    public final j b;

    public a(j j0) {
        super();
        this.b = j0;
    }

    public final j getDrawStyle() {
        return this.b;
    }

    @Override  // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint0) {
        Paint.Cap paint$Cap0;
        Paint.Join paint$Join0;
        if(textPaint0 != null) {
            j j0 = this.b;
            if(A.areEqual(j0, m.INSTANCE)) {
                textPaint0.setStyle(Paint.Style.FILL);
                return;
            }
            if(j0 instanceof o) {
                textPaint0.setStyle(Paint.Style.STROKE);
                textPaint0.setStrokeWidth(((o)j0).getWidth());
                textPaint0.setStrokeMiter(((o)j0).getMiter());
                int v = ((o)j0).getJoin-LxFBmk8();
                C1 c10 = D1.Companion;
                if(D1.equals-impl0(v, c10.getMiter-LxFBmk8())) {
                    paint$Join0 = Paint.Join.MITER;
                }
                else if(D1.equals-impl0(v, c10.getRound-LxFBmk8())) {
                    paint$Join0 = Paint.Join.ROUND;
                }
                else {
                    paint$Join0 = D1.equals-impl0(v, c10.getBevel-LxFBmk8()) ? Paint.Join.BEVEL : Paint.Join.MITER;
                }
                textPaint0.setStrokeJoin(paint$Join0);
                int v1 = ((o)j0).getCap-KaPHkGw();
                A1 a10 = B1.Companion;
                if(B1.equals-impl0(v1, a10.getButt-KaPHkGw())) {
                    paint$Cap0 = Paint.Cap.BUTT;
                }
                else if(B1.equals-impl0(v1, a10.getRound-KaPHkGw())) {
                    paint$Cap0 = Paint.Cap.ROUND;
                }
                else {
                    paint$Cap0 = B1.equals-impl0(v1, a10.getSquare-KaPHkGw()) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
                }
                textPaint0.setStrokeCap(paint$Cap0);
                W0 w00 = ((o)j0).getPathEffect();
                textPaint0.setPathEffect((w00 == null ? null : t.asAndroidPathEffect(w00)));
            }
        }
    }
}

