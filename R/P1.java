package r;

public final class p1 {
    public static final int UNDEFINED = 0x80000000;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;

    // 去混淆评级： 低(20)
    public int getEnd() {
        return this.g ? this.a : this.b;
    }

    public int getLeft() {
        return this.a;
    }

    public int getRight() {
        return this.b;
    }

    // 去混淆评级： 低(20)
    public int getStart() {
        return this.g ? this.b : this.a;
    }

    public void setAbsolute(int v, int v1) {
        this.h = false;
        if(v != 0x80000000) {
            this.e = v;
            this.a = v;
        }
        if(v1 != 0x80000000) {
            this.f = v1;
            this.b = v1;
        }
    }

    public void setDirection(boolean z) {
        if(z == this.g) {
            return;
        }
        this.g = z;
        if(this.h) {
            if(z) {
                this.a = this.d == 0x80000000 ? this.e : this.d;
                this.b = this.c == 0x80000000 ? this.f : this.c;
                return;
            }
            this.a = this.c == 0x80000000 ? this.e : this.c;
            this.b = this.d == 0x80000000 ? this.f : this.d;
            return;
        }
        this.a = this.e;
        this.b = this.f;
    }

    public void setRelative(int v, int v1) {
        this.c = v;
        this.d = v1;
        this.h = true;
        if(this.g) {
            if(v1 != 0x80000000) {
                this.a = v1;
            }
            if(v != 0x80000000) {
                this.b = v;
            }
        }
        else {
            if(v != 0x80000000) {
                this.a = v;
            }
            if(v1 != 0x80000000) {
                this.b = v1;
            }
        }
    }
}

