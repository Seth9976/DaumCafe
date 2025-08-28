package q5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import p5.a;

public final class t extends C {
    public final ArrayList c;
    public final Matrix d;

    public t(ArrayList arrayList0, Matrix matrix0) {
        this.c = arrayList0;
        this.d = matrix0;
        super();
    }

    @Override  // q5.C
    public void draw(Matrix matrix0, a a0, int v, Canvas canvas0) {
        for(Object object0: this.c) {
            ((C)object0).draw(this.d, a0, v, canvas0);
        }
    }
}

