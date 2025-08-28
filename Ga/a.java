package ga;

import java.util.ArrayList;
import wd.d;

public final class a {
    public final ArrayList a;

    public a() {
        super();
        this.a = new ArrayList();
    }

    public static a getInstance() {
        return new a();
    }

    public void onUpdateImage(String s) {
        for(Object object0: this.a) {
            ((d)object0).onUpdateData(s);
        }
    }

    public void setOnUpdateImageListener(d d0) {
        this.a.add(d0);
    }
}

