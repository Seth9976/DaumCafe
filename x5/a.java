package X5;

import V5.e;
import V5.f;
import Y5.g;
import com.google.firebase.encoders.EncodingException;
import java.util.Map.Entry;

public final class a implements e {
    public final int a;

    public a(int v) {
        this.a = v;
        super();
    }

    @Override  // V5.e
    public final void encode(Object object0, Object object1) {
        switch(this.a) {
            case 0: {
                f f1 = (f)object1;
                throw new EncodingException("Couldn\'t find encoder for type " + object0.getClass().getCanonicalName());
            }
            case 1: {
                Object object2 = ((Map.Entry)object0).getKey();
                ((f)object1).add(g.g, object2);
                Object object3 = ((Map.Entry)object0).getValue();
                ((f)object1).add(g.h, object3);
                return;
            }
            default: {
                f f0 = (f)object1;
                throw new EncodingException("Couldn\'t find encoder for type " + object0.getClass().getCanonicalName());
            }
        }
    }
}

