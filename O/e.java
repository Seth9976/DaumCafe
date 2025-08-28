package O;

import U7.a;

public abstract class e {
    public static final long DualFirstNaN = 0x7F8000017F800001L;
    public static final long DualFloatInfinityBase = 0x7F8000007F800000L;
    public static final long DualFloatSignBit = 0x8000000080000000L;
    public static final long DualUnsignedFloatMask = 0x7FFFFFFF7FFFFFFFL;
    public static final long FloatInfinityBase = 0x7F800000L;
    public static final long Uint64High32 = 0x8000000080000000L;
    public static final long Uint64Low32 = 0x100000001L;
    public static final long UnspecifiedPackedFloats = 0x7FC000007FC00000L;

    public static final void checkPrecondition(boolean z, a a0) {
        if(!z) {
            e.throwIllegalStateException(((String)a0.invoke()));
        }
    }

    public static final void throwIllegalStateException(String s) {
        throw new IllegalStateException(s);
    }
}

