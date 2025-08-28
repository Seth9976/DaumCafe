package androidx.compose.animation.core;

public final class j0 {
    public static final int $stable = 8;
    public float a;
    public double b;
    public boolean c;
    public double d;
    public double e;
    public double f;
    public float g;

    public j0(float f) {
        super();
        this.a = f;
        this.b = 7.071068;
        this.g = 1.0f;
    }

    public final float getAcceleration(float f, float f1) {
        return (float)(-(this.b * this.b) * ((double)(f - this.a)) - this.b * 2.0 * ((double)this.g) * ((double)f1));
    }

    public final float getDampingRatio() {
        return this.g;
    }

    public final float getFinalPosition() {
        return this.a;
    }

    public final float getStiffness() {
        return (float)(this.b * this.b);
    }

    public final void setDampingRatio(float f) {
        if(f < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.g = f;
        this.c = false;
    }

    public final void setFinalPosition(float f) {
        this.a = f;
    }

    public final void setStiffness(float f) {
        if(this.getStiffness() <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.b = Math.sqrt(f);
        this.c = false;
    }

    public final long updateValues-IJZedt4$animation_core_release(float f, float f1, long v) {
        if(!this.c) {
            if(this.a == 3.402823E+38f) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f2 = this.g;
            double f3 = ((double)f2) * ((double)f2);
            if(f2 > 1.0f) {
                this.d = Math.sqrt(f3 - 1.0) * this.b + ((double)(-f2)) * this.b;
                this.e = ((double)(-this.g)) * this.b - Math.sqrt(f3 - 1.0) * this.b;
            }
            else if(f2 >= 0.0f && f2 < 1.0f) {
                this.f = Math.sqrt(1.0 - f3) * this.b;
            }
            this.c = true;
        }
        float f4 = f - this.a;
        float f5 = this.g;
        if(f5 > 1.0f) {
            double f6 = this.e;
            double f7 = (f6 * ((double)f4) - ((double)f1)) / (f6 - this.d);
            double f8 = ((double)f4) - f7;
            return k0.Motion(((float)(Math.exp(this.d * (((double)v) / 1000.0)) * f7 + Math.exp(f6 * (((double)v) / 1000.0)) * f8 + ((double)this.a))), ((float)(Math.exp(this.d * (((double)v) / 1000.0)) * (f7 * this.d) + Math.exp(this.e * (((double)v) / 1000.0)) * (f8 * this.e))));
        }
        if(f5 == 1.0f) {
            double f9 = this.b * ((double)f4) + ((double)f1);
            double f10 = f9 * (((double)v) / 1000.0) + ((double)f4);
            return k0.Motion(((float)(Math.exp(-this.b * (((double)v) / 1000.0)) * f10 + ((double)this.a))), ((float)(Math.exp(-this.b * (((double)v) / 1000.0)) * f10 * -this.b + Math.exp(-this.b * (((double)v) / 1000.0)) * f9)));
        }
        double f11 = this.b;
        double f12 = (((double)f5) * f11 * ((double)f4) + ((double)f1)) * (1.0 / this.f);
        double f13 = Math.exp(((double)(-f5)) * f11 * (((double)v) / 1000.0)) * (Math.sin(this.f * (((double)v) / 1000.0)) * f12 + Math.cos(this.f * (((double)v) / 1000.0)) * ((double)f4));
        return k0.Motion(((float)(f13 + ((double)this.a))), ((float)((Math.cos(this.f * (((double)v) / 1000.0)) * (f12 * this.f) + Math.sin(this.f * (((double)v) / 1000.0)) * (-this.f * ((double)f4))) * Math.exp(((double)(-this.g)) * this.b * (((double)v) / 1000.0)) + -this.b * f13 * ((double)this.g))));
    }
}

