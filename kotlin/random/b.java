package kotlin.random;

import java.util.Random;

public final class b extends ThreadLocal {
    @Override
    public Object initialValue() {
        return new Random();
    }
}

