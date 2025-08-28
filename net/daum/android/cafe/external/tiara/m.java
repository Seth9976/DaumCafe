package net.daum.android.cafe.external.tiara;

import J8.h;
import com.kakao.tiara.data.ActionKind;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.n;
import kotlin.text.T;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.t0;

@g
public final class m {
    public static final int $stable;
    public static final l Companion;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Map h;
    public static final kotlin.l[] i;

    static {
        m.Companion = new l(null);
        m.$stable = 8;
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(1);
        m.i = new kotlin.l[]{null, null, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, g0)};
    }

    public m(int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, Map map0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, k.INSTANCE.getDescriptor());
        }
        super();
        this.a = s;
        this.b = (v & 2) == 0 ? null : s1;
        this.c = (v & 4) == 0 ? null : s2;
        this.d = (v & 8) == 0 ? null : s3;
        this.e = (v & 16) == 0 ? null : s4;
        this.f = (v & 0x20) == 0 ? null : s5;
        this.g = (v & 0x40) == 0 ? null : s6;
        if((v & 0x80) == 0) {
            this.h = null;
            return;
        }
        this.h = map0;
    }

    public m(String s, String s1, String s2, String s3, String s4, String s5, String s6, Map map0) {
        A.checkNotNullParameter(s, "actionType");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = s3;
        this.e = s4;
        this.f = s5;
        this.g = s6;
        this.h = map0;
    }

    public m(String s, String s1, String s2, String s3, String s4, String s5, String s6, Map map0, int v, s s7) {
        this(s, ((v & 2) == 0 ? s1 : null), ((v & 4) == 0 ? s2 : null), ((v & 8) == 0 ? s3 : null), ((v & 16) == 0 ? s4 : null), ((v & 0x20) == 0 ? s5 : null), ((v & 0x40) == 0 ? s6 : null), ((v & 0x80) == 0 ? map0 : null));
    }

    public static String a(String s, String s1, String s2) {
        return s2 == null || T.isBlank(s2) ? s + "_" + s1 + "" : s + "_" + s1 + ("_" + s2);
    }

    public static final kotlin.l[] access$get$childSerializers$cp() {
        return m.i;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final String component4() {
        return this.d;
    }

    public final String component5() {
        return this.e;
    }

    public final String component6() {
        return this.f;
    }

    public final String component7() {
        return this.g;
    }

    public final Map component8() {
        return this.h;
    }

    public final m copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, Map map0) {
        A.checkNotNullParameter(s, "actionType");
        return new m(s, s1, s2, s3, s4, s5, s6, map0);
    }

    public static m copy$default(m m0, String s, String s1, String s2, String s3, String s4, String s5, String s6, Map map0, int v, Object object0) {
        String s7 = (v & 1) == 0 ? s : m0.a;
        String s8 = (v & 2) == 0 ? s1 : m0.b;
        String s9 = (v & 4) == 0 ? s2 : m0.c;
        String s10 = (v & 8) == 0 ? s3 : m0.d;
        String s11 = (v & 16) == 0 ? s4 : m0.e;
        String s12 = (v & 0x20) == 0 ? s5 : m0.f;
        String s13 = (v & 0x40) == 0 ? s6 : m0.g;
        return (v & 0x80) == 0 ? m0.copy(s7, s8, s9, s10, s11, s12, s13, map0) : m0.copy(s7, s8, s9, s10, s11, s12, s13, m0.h);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m)) {
            return false;
        }
        if(!A.areEqual(this.a, ((m)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((m)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((m)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((m)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((m)object0).e)) {
            return false;
        }
        if(!A.areEqual(this.f, ((m)object0).f)) {
            return false;
        }
        return A.areEqual(this.g, ((m)object0).g) ? A.areEqual(this.h, ((m)object0).h) : false;
    }

    public final String getActionType() {
        return this.a;
    }

    public static void getActionType$annotations() {
    }

    public final Map getCustomProps() {
        return this.h;
    }

    public static void getCustomProps$annotations() {
    }

    public final String getLayerCode() {
        return this.f;
    }

    public static void getLayerCode$annotations() {
    }

    public final String getLayerName() {
        return this.g;
    }

    public static void getLayerName$annotations() {
    }

    public final String getPageCode() {
        return this.d;
    }

    public static void getPageCode$annotations() {
    }

    public final String getPageName() {
        return this.e;
    }

    public static void getPageName$annotations() {
    }

    public final String getSectionCode() {
        return this.b;
    }

    public static void getSectionCode$annotations() {
    }

    public final String getSectionName() {
        return this.c;
    }

    public static void getSectionName$annotations() {
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = 0;
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        int v4 = this.d == null ? 0 : this.d.hashCode();
        int v5 = this.e == null ? 0 : this.e.hashCode();
        int v6 = this.f == null ? 0 : this.f.hashCode();
        int v7 = this.g == null ? 0 : this.g.hashCode();
        Map map0 = this.h;
        if(map0 != null) {
            v1 = map0.hashCode();
        }
        return ((((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "TiaraEvent(actionType=" + this.a + ", sectionCode=" + this.b + ", sectionName=" + this.c + ", pageCode=" + this.d + ", pageName=" + this.e + ", layerCode=" + this.f + ", layerName=" + this.g + ", customProps=" + this.h + ")";
    }

    public final void track(Section section0, Page page0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        String s = this.b == null ? section0.getCode() : this.b;
        String s1 = this.c == null ? section0.getActionName() : this.c;
        String s2 = this.d;
        String s3 = s2 == null ? page0.getCode() : s2;
        String s4 = this.e == null ? page0.getActionName() : this.e;
        String s5 = this.a;
        String s6 = this.g;
        String s7 = this.f;
        switch(s5.hashCode()) {
            case 94750088: {
                if(!s5.equals("click") || s7 == null) {
                    return;
                }
                String s8 = m.a(s1, s4, s6);
                t.click$default(t.INSTANCE, s, s3, s7, s8, null, null, this.h, 0x30, null);
                return;
            }
            case 0x1B131F07: {
                if(!s5.equals("viewimp") || s7 == null) {
                    return;
                }
                String s9 = m.a(s1, s4, s6);
                t.INSTANCE.viewImp(s, s3, s7, s9, this.h);
                return;
            }
            case 860470708: {
                if(s5.equals("pageview")) {
                    t t0 = t.INSTANCE;
                    ActionKind actionKind0 = null;
                    String s10 = m.a(s1, s4, null);
                    if(s2 == null) {
                        actionKind0 = page0.getActionKind();
                    }
                    t.pageViewWithQuery$default(t0, s, s3, s10, actionKind0, this.h, null, 0x20, null);
                }
            }
        }
    }

    public final void track(net.daum.android.cafe.external.tiara.n n0) {
        A.checkNotNullParameter(n0, "tiaraSection");
        this.track(n0.getSection(), n0.getPage());
    }

    public static final void write$Self$app_prodRelease(m m0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, m0.a);
        boolean z = h0.shouldEncodeElementDefault(r0, 1);
        String s = m0.b;
        if(z || s != null) {
            h0.encodeNullableSerializableElement(r0, 1, I0.INSTANCE, s);
        }
        boolean z1 = h0.shouldEncodeElementDefault(r0, 2);
        String s1 = m0.c;
        if(z1 || s1 != null) {
            h0.encodeNullableSerializableElement(r0, 2, I0.INSTANCE, s1);
        }
        boolean z2 = h0.shouldEncodeElementDefault(r0, 3);
        String s2 = m0.d;
        if(z2 || s2 != null) {
            h0.encodeNullableSerializableElement(r0, 3, I0.INSTANCE, s2);
        }
        boolean z3 = h0.shouldEncodeElementDefault(r0, 4);
        String s3 = m0.e;
        if(z3 || s3 != null) {
            h0.encodeNullableSerializableElement(r0, 4, I0.INSTANCE, s3);
        }
        boolean z4 = h0.shouldEncodeElementDefault(r0, 5);
        String s4 = m0.f;
        if(z4 || s4 != null) {
            h0.encodeNullableSerializableElement(r0, 5, I0.INSTANCE, s4);
        }
        boolean z5 = h0.shouldEncodeElementDefault(r0, 6);
        String s5 = m0.g;
        if(z5 || s5 != null) {
            h0.encodeNullableSerializableElement(r0, 6, I0.INSTANCE, s5);
        }
        boolean z6 = h0.shouldEncodeElementDefault(r0, 7);
        Map map0 = m0.h;
        if(z6 || map0 != null) {
            h0.encodeNullableSerializableElement(r0, 7, ((kotlinx.serialization.h)m.i[7].getValue()), map0);
        }
    }
}

