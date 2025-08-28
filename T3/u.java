package t3;

public final class u {
    public static final int NO_AUX_EFFECT_ID;
    public final int effectId;
    public final float sendLevel;

    public u(int v, float f) {
        super();
        this.effectId = v;
        this.sendLevel = f;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return u.class == class0 && (this.effectId == ((u)object0).effectId && Float.compare(((u)object0).sendLevel, this.sendLevel) == 0);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Float.floatToIntBits(this.sendLevel) + (this.effectId + 0x20F) * 0x1F;
    }
}

