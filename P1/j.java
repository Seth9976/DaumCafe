package P1;

import java.util.List;
import java.util.Objects;

public final class j {
    public static final int BITNESS_DEFAULT;
    public final List a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final int h;
    public final boolean i;

    public j(List list0, String s, String s1, String s2, String s3, String s4, boolean z, int v, boolean z1) {
        super();
        this.a = list0;
        this.b = s;
        this.c = s1;
        this.d = s2;
        this.e = s3;
        this.f = s4;
        this.g = z;
        this.h = v;
        this.i = z1;
    }

    // 去混淆评级： 低(23)
    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof j ? this.g == ((j)object0).g && this.h == ((j)object0).h && this.i == ((j)object0).i && Objects.equals(this.a, ((j)object0).a) && Objects.equals(this.b, ((j)object0).b) && Objects.equals(this.c, ((j)object0).c) && Objects.equals(this.d, ((j)object0).d) && Objects.equals(this.e, ((j)object0).e) && Objects.equals(this.f, ((j)object0).f) : false;
    }

    public String getArchitecture() {
        return this.e;
    }

    public int getBitness() {
        return this.h;
    }

    public List getBrandVersionList() {
        return this.a;
    }

    public String getFullVersion() {
        return this.b;
    }

    public String getModel() {
        return this.f;
    }

    public String getPlatform() {
        return this.c;
    }

    public String getPlatformVersion() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, Boolean.valueOf(this.g), this.h, Boolean.valueOf(this.i)});
    }

    public boolean isMobile() {
        return this.g;
    }

    public boolean isWow64() {
        return this.i;
    }
}

