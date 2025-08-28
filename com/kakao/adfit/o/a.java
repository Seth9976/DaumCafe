package com.kakao.adfit.o;

import androidx.compose.animation.j0;
import kotlin.KotlinNothingValueException;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a {
    public static final class com.kakao.adfit.o.a.a {
        private com.kakao.adfit.o.a.a() {
            super();
        }

        public com.kakao.adfit.o.a.a(s s0) {
            this();
        }

        private final Void a() {
            throw new UninitializedPropertyAccessException("property \"duration\" has not been initialized");
        }
    }

    public static final class b implements d {
        private final int a;
        private int b;
        private float c;
        private boolean d;

        public b(int v) {
            super();
            this.a = v;
        }

        @Override  // com.kakao.adfit.o.a$d
        public int a() {
            return this.a;
        }

        @Override  // com.kakao.adfit.o.a$d
        public void a(int v) {
            this.b = v;
            this.c = ((float)(this.a() * 100)) / ((float)v);
            this.d = true;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof b ? this.a() == ((b)object0).a() : false;
        }

        @Override
        public int hashCode() {
            return this.a();
        }

        @Override
        public String toString() {
            return "MillisTimeOffset(millis=" + this.a() + ')';
        }
    }

    public static final class c implements d {
        private final float a;
        private int b;
        private int c;
        private boolean d;

        public c(float f) {
            super();
            this.a = f;
        }

        @Override  // com.kakao.adfit.o.a$d
        public int a() {
            Integer integer0 = this.d ? this.c : null;
            if(integer0 != null) {
                return (int)integer0;
            }
            a.c.a();
            throw new KotlinNothingValueException();
        }

        @Override  // com.kakao.adfit.o.a$d
        public void a(int v) {
            this.b = v;
            this.c = (int)(((double)(this.b() * ((float)v))) / 100.0);
            this.d = true;
        }

        public float b() {
            return this.a;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof c ? Float.compare(this.b(), ((c)object0).b()) == 0 : false;
        }

        @Override
        public int hashCode() {
            return Float.hashCode(this.b());
        }

        @Override
        public String toString() {
            return "PercentageTimeOffset(percentage=" + this.b() + ')';
        }
    }

    public interface d {
        int a();

        void a(int arg1);
    }

    private final d a;
    private final String b;
    public static final com.kakao.adfit.o.a.a c;

    static {
        a.c = new com.kakao.adfit.o.a.a(null);
    }

    public a(float f, String s) {
        A.checkNotNullParameter(s, "url");
        this(new c(f), s);
    }

    public a(int v, String s) {
        A.checkNotNullParameter(s, "url");
        this(new b(v), s);
    }

    public a(d a$d0, String s) {
        A.checkNotNullParameter(a$d0, "offset");
        A.checkNotNullParameter(s, "url");
        super();
        this.a = a$d0;
        this.b = s;
    }

    public final d a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        return A.areEqual(this.a, ((a)object0).a) ? A.areEqual(this.b, ((a)object0).b) : false;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ProgressTracking(offset=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", url=");
        return j0.q(stringBuilder0, this.b, ')');
    }
}

