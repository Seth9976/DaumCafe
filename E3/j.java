package e3;

public final class j extends a {
    public Integer a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    @Override  // e3.a
    public b build() {
        return new k(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
    }

    @Override  // e3.a
    public a setApplicationBuild(String s) {
        this.l = s;
        return this;
    }

    @Override  // e3.a
    public a setCountry(String s) {
        this.j = s;
        return this;
    }

    @Override  // e3.a
    public a setDevice(String s) {
        this.d = s;
        return this;
    }

    @Override  // e3.a
    public a setFingerprint(String s) {
        this.h = s;
        return this;
    }

    @Override  // e3.a
    public a setHardware(String s) {
        this.c = s;
        return this;
    }

    @Override  // e3.a
    public a setLocale(String s) {
        this.i = s;
        return this;
    }

    @Override  // e3.a
    public a setManufacturer(String s) {
        this.g = s;
        return this;
    }

    @Override  // e3.a
    public a setMccMnc(String s) {
        this.k = s;
        return this;
    }

    @Override  // e3.a
    public a setModel(String s) {
        this.b = s;
        return this;
    }

    @Override  // e3.a
    public a setOsBuild(String s) {
        this.f = s;
        return this;
    }

    @Override  // e3.a
    public a setProduct(String s) {
        this.e = s;
        return this;
    }

    @Override  // e3.a
    public a setSdkVersion(Integer integer0) {
        this.a = integer0;
        return this;
    }
}

