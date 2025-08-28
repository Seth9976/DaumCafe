package F0;

import java.nio.CharBuffer;

public abstract class q implements m {
    public final p a;

    public q(p p0) {
        super();
        this.a = p0;
    }

    public abstract boolean a();

    @Override  // F0.m
    public boolean isRtl(CharSequence charSequence0, int v, int v1) {
        if(charSequence0 != null && v >= 0 && v1 >= 0 && charSequence0.length() - v1 >= v) {
            p p0 = this.a;
            if(p0 == null) {
                return this.a();
            }
            switch(p0.checkRtl(charSequence0, v, v1)) {
                case 0: {
                    return true;
                }
                case 1: {
                    return false;
                }
                default: {
                    return this.a();
                }
            }
        }
        throw new IllegalArgumentException();
    }

    @Override  // F0.m
    public boolean isRtl(char[] arr_c, int v, int v1) {
        return this.isRtl(CharBuffer.wrap(arr_c), v, v1);
    }
}

