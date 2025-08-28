package androidx.compose.ui.text.platform;

import O.s;
import android.graphics.Matrix;
import android.graphics.Shader;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.S;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.r1;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.style.z;
import androidx.compose.ui.text.x;
import java.util.List;

public abstract class b {
    public static final void a(MultiParagraph multiParagraph0, T t0, P p0, float f, u1 u10, z z0, j j0, int v) {
        List list0 = multiParagraph0.getParagraphInfoList$ui_text_release();
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            x x0 = (x)list0.get(v2);
            ((AndroidParagraph)x0.getParagraph()).paint-hn5TExg(t0, p0, f, u10, z0, j0, v);
            t0.translate(0.0f, ((AndroidParagraph)x0.getParagraph()).getHeight());
        }
    }

    public static final void drawMultiParagraph-7AXcY_I(MultiParagraph multiParagraph0, T t0, P p0, float f, u1 u10, z z0, j j0, int v) {
        t0.save();
        if(multiParagraph0.getParagraphInfoList$ui_text_release().size() <= 1) {
            b.a(multiParagraph0, t0, p0, f, u10, z0, j0, v);
        }
        else if(p0 instanceof x1) {
            b.a(multiParagraph0, t0, p0, f, u10, z0, j0, v);
        }
        else if(p0 instanceof r1) {
            List list0 = multiParagraph0.getParagraphInfoList$ui_text_release();
            int v1 = list0.size();
            float f1 = 0.0f;
            float f2 = 0.0f;
            for(int v3 = 0; v3 < v1; ++v3) {
                x x0 = (x)list0.get(v3);
                f2 += ((AndroidParagraph)x0.getParagraph()).getHeight();
                f1 = Math.max(f1, ((AndroidParagraph)x0.getParagraph()).getWidth());
            }
            Shader shader0 = ((r1)p0).createShader-uvyYCjk(s.Size(f1, f2));
            Matrix matrix0 = new Matrix();
            shader0.getLocalMatrix(matrix0);
            List list1 = multiParagraph0.getParagraphInfoList$ui_text_release();
            int v4 = list1.size();
            for(int v2 = 0; v2 < v4; ++v2) {
                x x1 = (x)list1.get(v2);
                ((AndroidParagraph)x1.getParagraph()).paint-hn5TExg(t0, S.ShaderBrush(shader0), f, u10, z0, j0, v);
                t0.translate(0.0f, ((AndroidParagraph)x1.getParagraph()).getHeight());
                matrix0.setTranslate(0.0f, -((AndroidParagraph)x1.getParagraph()).getHeight());
                shader0.setLocalMatrix(matrix0);
            }
        }
        t0.restore();
    }

    public static void drawMultiParagraph-7AXcY_I$default(MultiParagraph multiParagraph0, T t0, P p0, float f, u1 u10, z z0, j j0, int v, int v1, Object object0) {
        b.drawMultiParagraph-7AXcY_I(multiParagraph0, t0, p0, ((v1 & 4) == 0 ? f : NaNf), ((v1 & 8) == 0 ? u10 : null), ((v1 & 16) == 0 ? z0 : null), ((v1 & 0x20) == 0 ? j0 : null), ((v1 & 0x40) == 0 ? v : K.Companion.getSrcOver-0nO6VwU()));
    }
}

