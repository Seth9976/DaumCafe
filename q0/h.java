package q0;

import android.view.View;
import androidx.core.view.G0;
import java.util.Comparator;

public final class h implements Comparator {
    public int compare(View view0, View view1) {
        float f = G0.getZ(view0);
        float f1 = G0.getZ(view1);
        if(f > f1) {
            return -1;
        }
        return f < f1 ? 1 : 0;
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((View)object0), ((View)object1));
    }
}

