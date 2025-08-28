package com.kakao.adfit.m;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final b a() {
            return new b(c.c.b(), "3.15.3", null, 4, null);
        }

        public final b a(c c0, String s) {
            A.checkNotNullParameter(c0, "date");
            A.checkNotNullParameter(s, "sdkVersion");
            return new b(c0, s, null, 4, null);
        }
    }

    public static final class com.kakao.adfit.m.b.b extends HashMap {
        public com.kakao.adfit.m.b.b() {
            super();
        }

        public Integer a(com.kakao.adfit.m.a a0, Integer integer0) {
            return (Integer)super.getOrDefault(a0, integer0);
        }

        public Set a() {
            return super.entrySet();
        }

        public boolean a(com.kakao.adfit.m.a a0) {
            return super.containsKey(a0);
        }

        public boolean a(Integer integer0) {
            return super.containsValue(integer0);
        }

        public Integer b(com.kakao.adfit.m.a a0) {
            A.checkNotNullParameter(a0, "key");
            Integer integer0 = (Integer)super.get(a0);
            return integer0 == null ? 0 : ((int)integer0);
        }

        public Set b() {
            return super.keySet();
        }

        public boolean b(com.kakao.adfit.m.a a0, Integer integer0) {
            return super.remove(a0, integer0);
        }

        public int c() {
            return super.size();
        }

        public Integer c(com.kakao.adfit.m.a a0) {
            return (Integer)super.remove(a0);
        }

        @Override
        public final boolean containsKey(Object object0) {
            return object0 instanceof com.kakao.adfit.m.a ? this.a(((com.kakao.adfit.m.a)object0)) : false;
        }

        @Override
        public final boolean containsValue(Object object0) {
            return object0 instanceof Integer ? this.a(((Integer)object0)) : false;
        }

        public Collection d() {
            return super.values();
        }

        public final Map e() {
            Map map0 = new HashMap();
            for(Object object0: this.entrySet()) {
                com.kakao.adfit.m.a a0 = (com.kakao.adfit.m.a)((Map.Entry)object0).getKey();
                int v = ((Number)((Map.Entry)object0).getValue()).intValue();
                String s = a0.b();
                Object object1 = ((HashMap)map0).get(s);
                if(object1 == null) {
                    object1 = new HashMap();
                    ((HashMap)map0).put(s, object1);
                }
                ((Map)object1).put(a0.a(), v);
            }
            return map0;
        }

        @Override
        public final Set entrySet() {
            return this.a();
        }

        @Override
        public final Object get(Object object0) {
            return !(object0 instanceof com.kakao.adfit.m.a) ? null : this.b(((com.kakao.adfit.m.a)object0));
        }

        @Override
        public final Object getOrDefault(Object object0, Object object1) {
            return !(object0 instanceof com.kakao.adfit.m.a) ? object1 : this.a(((com.kakao.adfit.m.a)object0), ((Integer)object1));
        }

        @Override
        public final Set keySet() {
            return this.b();
        }

        @Override
        public final Object remove(Object object0) {
            return !(object0 instanceof com.kakao.adfit.m.a) ? null : this.c(((com.kakao.adfit.m.a)object0));
        }

        @Override
        public final boolean remove(Object object0, Object object1) {
            if(!(object0 instanceof com.kakao.adfit.m.a)) {
                return false;
            }
            return object1 instanceof Integer ? this.b(((com.kakao.adfit.m.a)object0), ((Integer)object1)) : false;
        }

        @Override
        public final int size() {
            return this.c();
        }

        @Override
        public final Collection values() {
            return this.d();
        }
    }

    private final c a;
    private final String b;
    private final com.kakao.adfit.m.b.b c;
    public static final a d;

    static {
        b.d = new a(null);
    }

    private b(c c0, String s, com.kakao.adfit.m.b.b b$b0) {
        super();
        this.a = c0;
        this.b = s;
        this.c = b$b0;
    }

    public b(c c0, String s, com.kakao.adfit.m.b.b b$b0, int v, s s1) {
        if((v & 4) != 0) {
            b$b0 = new com.kakao.adfit.m.b.b();
        }
        this(c0, s, b$b0);
    }

    public final com.kakao.adfit.m.b.b a() {
        return this.c;
    }

    public final c b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof b && A.areEqual(((b)object0).a, this.a) && A.areEqual(((b)object0).c, this.c);
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + this.a.hashCode() * 0x1F;
    }
}

