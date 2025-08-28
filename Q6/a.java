package q6;

import G5.c;
import G5.j;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import n6.f;

public final class a implements j {
    public a() {
        super();
    }

    @Override  // G5.j
    public List processRegistrar(ComponentRegistrar componentRegistrar0) {
        List list0 = new ArrayList();
        for(Object object0: componentRegistrar0.getComponents()) {
            c c0 = (c)object0;
            String s = c0.getName();
            if(s != null) {
                c0 = c0.withFactory(new f(c0, 1, s));
            }
            ((ArrayList)list0).add(c0);
        }
        return list0;
    }
}

