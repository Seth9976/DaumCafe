package r3;

import j4.a;

public final class b0 {
    public static final b0 CLOSEST_SYNC;
    public static final b0 DEFAULT;
    public static final b0 EXACT;
    public static final b0 NEXT_SYNC;
    public static final b0 PREVIOUS_SYNC;
    public final long toleranceAfterUs;
    public final long toleranceBeforeUs;

    static {
        b0 b00 = new b0(0L, 0L);
        b0.EXACT = b00;
        b0.CLOSEST_SYNC = new b0(0x7FFFFFFFFFFFFFFFL, 0x7FFFFFFFFFFFFFFFL);
        b0.PREVIOUS_SYNC = new b0(0x7FFFFFFFFFFFFFFFL, 0L);
        b0.NEXT_SYNC = new b0(0L, 0x7FFFFFFFFFFFFFFFL);
        b0.DEFAULT = b00;
    }

    public b0(long v, long v1) {
        super();
        boolean z = false;
        a.checkArgument(Long.compare(v, 0L) >= 0);
        if(v1 >= 0L) {
            z = true;
        }
        a.checkArgument(z);
        this.toleranceBeforeUs = v;
        this.toleranceAfterUs = v1;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return b0.class == class0 && (this.toleranceBeforeUs == ((b0)object0).toleranceBeforeUs && this.toleranceAfterUs == ((b0)object0).toleranceAfterUs);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return ((int)this.toleranceBeforeUs) * 0x1F + ((int)this.toleranceAfterUs);
    }
}

