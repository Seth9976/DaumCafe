package O7;

public abstract class a {
    public static final Boolean boxBoolean(boolean z) {
        return Boolean.valueOf(z);
    }

    public static final Byte boxByte(byte b) {
        return b;
    }

    public static final Character boxChar(char c) {
        return new Character(c);
    }

    public static final Double boxDouble(double f) {
        return new Double(f);
    }

    public static final Float boxFloat(float f) {
        return new Float(f);
    }

    public static final Integer boxInt(int v) {
        return new Integer(v);
    }

    public static final Long boxLong(long v) {
        return new Long(v);
    }

    public static final Short boxShort(short v) {
        return new Short(v);
    }
}

