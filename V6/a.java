package v6;

import com.google.gson.internal.bind.e;
import com.google.gson.internal.w;

public final class a extends w {
    @Override  // com.google.gson.internal.w
    public void promoteNameToValue(b b0) {
        if(b0 instanceof e) {
            ((e)b0).promoteNameToValue();
            return;
        }
        switch((b0.i == 0 ? b0.b() : b0.i)) {
            case 12: {
                b0.i = 8;
                return;
            }
            case 13: {
                b0.i = 9;
                return;
            }
            case 14: {
                b0.i = 10;
                return;
            }
            default: {
                throw new IllegalStateException("Expected a name but was " + b0.peek() + b0.f());
            }
        }
    }
}

