package n2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.List;

public interface f extends d {
    void draw(Canvas arg1, Matrix arg2, int arg3);

    void getBounds(RectF arg1, Matrix arg2, boolean arg3);

    @Override  // n2.d
    String getName();

    @Override  // n2.d
    void setContents(List arg1, List arg2);
}

