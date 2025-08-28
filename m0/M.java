package m0;

import k0.i;

public final class m extends o {
    public final int g;

    public m(String s) {
        super();
        this.g = J.getId(s);
    }

    public void setPathRotate(i i0, float f, double f1, double f2) {
        i0.setRotationZ(this.get(f) + ((float)Math.toDegrees(Math.atan2(f2, f1))));
    }

    @Override  // m0.o
    public void setProperty(i i0, float f) {
        float f1 = this.get(f);
        i0.setValue(this.g, f1);
    }
}

