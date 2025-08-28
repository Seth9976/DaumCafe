package net.daum.android.cafe.external.tiara;

import B.e;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public static final int $stable = 0;
    public String A;
    public static final String AREA = "area";
    public static final String CATEGORY = "category";
    public static final String COMMENT = "comment";
    public static final String COMMENT_ID = "commentId";
    public static final b Companion = null;
    public static final String DATAID = "dataid";
    public static final String DISPLAY_MODE = "display_mode";
    public static final String FLDID = "fldid";
    public static final String GRPCODE = "grpcode";
    public static final String GRPID = "grpid";
    public static final String LINKED_POST_ID = "linkedPostId";
    public static final String LINKED_TABLE_ID = "linkedTableId";
    public static final String ORDNUM = "ordnum";
    public static final String ORIGINAL_POST_ID = "originalPostId";
    public static final String ORIGINAL_TABLE_ID = "originalTableId";
    public static final String POPULAR_RANK = "popular_rank";
    public static final String POPULAR_VIEW_TYPE = "popular_view_type";
    public static final String POST_ID = "postId";
    public static final String RECEIVER_ID = "receiverId";
    public static final String REF = "ref";
    public static final String SCHEDULEID = "scheduleid";
    public static final String SENDER_ID = "senderId";
    public static final String SHOT = "shot";
    public static final String SHOT_LIST = "shotList";
    public static final String TABLE_ID = "tableId";
    public static final String TABLE_SELECT_AREA = "table_select_area";
    public static final String TABLE_SELECT_VIA = "table_select_via";
    public static final String TITLE = "title";
    public static final String TOSOMEPLACE_INFO = "tosomeplace_info";
    public String a;
    public final String b;
    public String c;
    public String d;
    public String e;
    public final String f;
    public final String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public String z;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
    }

    public c() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFFFF, null);
    }

    public c(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, String s11, String s12, String s13, String s14, String s15, String s16, String s17, String s18, String s19, String s20, String s21, String s22, String s23, String s24, String s25, String s26) {
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = s3;
        this.e = s4;
        this.f = s5;
        this.g = s6;
        this.h = s7;
        this.i = s8;
        this.j = s9;
        this.k = s10;
        this.l = s11;
        this.m = s12;
        this.n = s13;
        this.o = s14;
        this.p = s15;
        this.q = s16;
        this.r = s17;
        this.s = s18;
        this.t = s19;
        this.u = s20;
        this.v = s21;
        this.w = s22;
        this.x = s23;
        this.y = s24;
        this.z = s25;
        this.A = s26;
    }

    public c(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, String s11, String s12, String s13, String s14, String s15, String s16, String s17, String s18, String s19, String s20, String s21, String s22, String s23, String s24, String s25, String s26, int v, s s27) {
        this(((v & 1) == 0 ? s : null), ((v & 2) == 0 ? s1 : null), ((v & 4) == 0 ? s2 : null), ((v & 8) == 0 ? s3 : null), ((v & 16) == 0 ? s4 : null), ((v & 0x20) == 0 ? s5 : null), ((v & 0x40) == 0 ? s6 : null), ((v & 0x80) == 0 ? s7 : null), ((v & 0x100) == 0 ? s8 : null), ((v & 0x200) == 0 ? s9 : null), ((v & 0x400) == 0 ? s10 : null), ((v & 0x800) == 0 ? s11 : null), ((v & 0x1000) == 0 ? s12 : null), ((v & 0x2000) == 0 ? s13 : null), ((v & 0x4000) == 0 ? s14 : null), ((v & 0x8000) == 0 ? s15 : null), ((v & 0x10000) == 0 ? s16 : null), ((v & 0x20000) == 0 ? s17 : null), ((v & 0x40000) == 0 ? s18 : null), ((v & 0x80000) == 0 ? s19 : null), ((v & 0x100000) == 0 ? s20 : null), ((v & 0x200000) == 0 ? s21 : null), ((v & 0x400000) == 0 ? s22 : null), ((v & 0x800000) == 0 ? s23 : null), ((v & 0x1000000) == 0 ? s24 : null), ((v & 0x2000000) == 0 ? s25 : null), ((v & 0x4000000) == 0 ? s26 : null));
    }

    public static void a(LinkedHashMap linkedHashMap0, String s, Object object0) {
        if(object0 != null) {
            linkedHashMap0.put(s, object0);
        }
    }

    public static final void access$setDataId$p(c c0, String s) {
        c0.d = s;
    }

    public static final void access$setFldId$p(c c0, String s) {
        c0.c = s;
    }

    public static final void access$setGrpCode$p(c c0, String s) {
        c0.a = s;
    }

    public static final void access$setPopularRank$p(c c0, String s) {
        c0.h = s;
    }

    public static final void access$setPopularViewType$p(c c0, String s) {
        c0.i = s;
    }

    public static final void access$setPostId$p(c c0, String s) {
        c0.k = s;
    }

    public static final void access$setReceiverId$p(c c0, String s) {
        c0.A = s;
    }

    public static final void access$setScheduleId$p(c c0, String s) {
        c0.e = s;
    }

    public static final void access$setSenderId$p(c c0, String s) {
        c0.z = s;
    }

    public static final void access$setTableId$p(c c0, String s) {
        c0.j = s;
    }

    public final c copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, String s11, String s12, String s13, String s14, String s15, String s16, String s17, String s18, String s19, String s20, String s21, String s22, String s23, String s24, String s25, String s26) {
        return new c(s, s1, s2, s3, s4, s5, s6, s7, s8, s9, s10, s11, s12, s13, s14, s15, s16, s17, s18, s19, s20, s21, s22, s23, s24, s25, s26);
    }

    public static c copy$default(c c0, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, String s11, String s12, String s13, String s14, String s15, String s16, String s17, String s18, String s19, String s20, String s21, String s22, String s23, String s24, String s25, String s26, int v, Object object0) {
        String s27 = (v & 1) == 0 ? s : c0.a;
        String s28 = (v & 2) == 0 ? s1 : c0.b;
        String s29 = (v & 4) == 0 ? s2 : c0.c;
        String s30 = (v & 8) == 0 ? s3 : c0.d;
        String s31 = (v & 16) == 0 ? s4 : c0.e;
        String s32 = (v & 0x20) == 0 ? s5 : c0.f;
        String s33 = (v & 0x40) == 0 ? s6 : c0.g;
        String s34 = (v & 0x80) == 0 ? s7 : c0.h;
        String s35 = (v & 0x100) == 0 ? s8 : c0.i;
        String s36 = (v & 0x200) == 0 ? s9 : c0.j;
        String s37 = (v & 0x400) == 0 ? s10 : c0.k;
        String s38 = (v & 0x800) == 0 ? s11 : c0.l;
        String s39 = (v & 0x1000) == 0 ? s12 : c0.m;
        String s40 = (v & 0x2000) == 0 ? s13 : c0.n;
        String s41 = (v & 0x4000) == 0 ? s14 : c0.o;
        String s42 = (v & 0x8000) == 0 ? s15 : c0.p;
        String s43 = (v & 0x10000) == 0 ? s16 : c0.q;
        String s44 = (v & 0x20000) == 0 ? s17 : c0.r;
        String s45 = (v & 0x40000) == 0 ? s18 : c0.s;
        String s46 = (v & 0x80000) == 0 ? s19 : c0.t;
        String s47 = (v & 0x100000) == 0 ? s20 : c0.u;
        String s48 = (v & 0x200000) == 0 ? s21 : c0.v;
        String s49 = (v & 0x400000) == 0 ? s22 : c0.w;
        String s50 = (v & 0x800000) == 0 ? s23 : c0.x;
        String s51 = (v & 0x1000000) == 0 ? s24 : c0.y;
        String s52 = (v & 0x2000000) == 0 ? s25 : c0.z;
        return (v & 0x4000000) == 0 ? c0.copy(s27, s28, s29, s30, s31, s32, s33, s34, s35, s36, s37, s38, s39, s40, s41, s42, s43, s44, s45, s46, s47, s48, s49, s50, s51, s52, s26) : c0.copy(s27, s28, s29, s30, s31, s32, s33, s34, s35, s36, s37, s38, s39, s40, s41, s42, s43, s44, s45, s46, s47, s48, s49, s50, s51, s52, c0.A);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        c c0 = (c)object0;
        if(!A.areEqual(this.a, c0.a)) {
            return false;
        }
        if(!A.areEqual(this.b, c0.b)) {
            return false;
        }
        if(!A.areEqual(this.c, c0.c)) {
            return false;
        }
        if(!A.areEqual(this.d, c0.d)) {
            return false;
        }
        if(!A.areEqual(this.e, c0.e)) {
            return false;
        }
        if(!A.areEqual(this.f, c0.f)) {
            return false;
        }
        if(!A.areEqual(this.g, c0.g)) {
            return false;
        }
        if(!A.areEqual(this.h, c0.h)) {
            return false;
        }
        if(!A.areEqual(this.i, c0.i)) {
            return false;
        }
        if(!A.areEqual(this.j, c0.j)) {
            return false;
        }
        if(!A.areEqual(this.k, c0.k)) {
            return false;
        }
        if(!A.areEqual(this.l, c0.l)) {
            return false;
        }
        if(!A.areEqual(this.m, c0.m)) {
            return false;
        }
        if(!A.areEqual(this.n, c0.n)) {
            return false;
        }
        if(!A.areEqual(this.o, c0.o)) {
            return false;
        }
        if(!A.areEqual(this.p, c0.p)) {
            return false;
        }
        if(!A.areEqual(this.q, c0.q)) {
            return false;
        }
        if(!A.areEqual(this.r, c0.r)) {
            return false;
        }
        if(!A.areEqual(this.s, c0.s)) {
            return false;
        }
        if(!A.areEqual(this.t, c0.t)) {
            return false;
        }
        if(!A.areEqual(this.u, c0.u)) {
            return false;
        }
        if(!A.areEqual(this.v, c0.v)) {
            return false;
        }
        if(!A.areEqual(this.w, c0.w)) {
            return false;
        }
        if(!A.areEqual(this.x, c0.x)) {
            return false;
        }
        if(!A.areEqual(this.y, c0.y)) {
            return false;
        }
        return A.areEqual(this.z, c0.z) ? A.areEqual(this.A, c0.A) : false;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        int v4 = this.d == null ? 0 : this.d.hashCode();
        int v5 = this.e == null ? 0 : this.e.hashCode();
        int v6 = this.f == null ? 0 : this.f.hashCode();
        int v7 = this.g == null ? 0 : this.g.hashCode();
        int v8 = this.h == null ? 0 : this.h.hashCode();
        int v9 = this.i == null ? 0 : this.i.hashCode();
        int v10 = this.j == null ? 0 : this.j.hashCode();
        int v11 = this.k == null ? 0 : this.k.hashCode();
        int v12 = this.l == null ? 0 : this.l.hashCode();
        int v13 = this.m == null ? 0 : this.m.hashCode();
        int v14 = this.n == null ? 0 : this.n.hashCode();
        int v15 = this.o == null ? 0 : this.o.hashCode();
        int v16 = this.p == null ? 0 : this.p.hashCode();
        int v17 = this.q == null ? 0 : this.q.hashCode();
        int v18 = this.r == null ? 0 : this.r.hashCode();
        int v19 = this.s == null ? 0 : this.s.hashCode();
        int v20 = this.t == null ? 0 : this.t.hashCode();
        int v21 = this.u == null ? 0 : this.u.hashCode();
        int v22 = this.v == null ? 0 : this.v.hashCode();
        int v23 = this.w == null ? 0 : this.w.hashCode();
        int v24 = this.x == null ? 0 : this.x.hashCode();
        int v25 = this.y == null ? 0 : this.y.hashCode();
        int v26 = this.z == null ? 0 : this.z.hashCode();
        String s = this.A;
        if(s != null) {
            v = s.hashCode();
        }
        return (((((((((((((((((((((((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v8) * 0x1F + v9) * 0x1F + v10) * 0x1F + v11) * 0x1F + v12) * 0x1F + v13) * 0x1F + v14) * 0x1F + v15) * 0x1F + v16) * 0x1F + v17) * 0x1F + v18) * 0x1F + v19) * 0x1F + v20) * 0x1F + v21) * 0x1F + v22) * 0x1F + v23) * 0x1F + v24) * 0x1F + v25) * 0x1F + v26) * 0x1F + v;
    }

    public final Map toMap() {
        Map map0 = new LinkedHashMap();
        c.a(((LinkedHashMap)map0), "grpcode", this.a);
        c.a(((LinkedHashMap)map0), "grpid", this.b);
        c.a(((LinkedHashMap)map0), "fldid", this.c);
        c.a(((LinkedHashMap)map0), "dataid", this.d);
        c.a(((LinkedHashMap)map0), "scheduleid", this.e);
        c.a(((LinkedHashMap)map0), "category", this.f);
        c.a(((LinkedHashMap)map0), "title", this.g);
        c.a(((LinkedHashMap)map0), "popular_rank", this.h);
        c.a(((LinkedHashMap)map0), "popular_view_type", this.i);
        c.a(((LinkedHashMap)map0), "tableId", this.j);
        c.a(((LinkedHashMap)map0), "postId", this.k);
        c.a(((LinkedHashMap)map0), "ref", this.l);
        c.a(((LinkedHashMap)map0), "shot", this.m);
        c.a(((LinkedHashMap)map0), "shotList", this.n);
        c.a(((LinkedHashMap)map0), "ordnum", this.o);
        c.a(((LinkedHashMap)map0), "comment", this.p);
        c.a(((LinkedHashMap)map0), "commentId", this.q);
        c.a(((LinkedHashMap)map0), "originalTableId", this.r);
        c.a(((LinkedHashMap)map0), "originalPostId", this.s);
        c.a(((LinkedHashMap)map0), "linkedTableId", this.t);
        c.a(((LinkedHashMap)map0), "linkedPostId", this.u);
        c.a(((LinkedHashMap)map0), "area", this.v);
        c.a(((LinkedHashMap)map0), "tosomeplace_info", this.w);
        c.a(((LinkedHashMap)map0), "table_select_area", this.x);
        c.a(((LinkedHashMap)map0), "table_select_via", this.y);
        c.a(((LinkedHashMap)map0), "senderId", this.z);
        c.a(((LinkedHashMap)map0), "receiverId", this.A);
        return map0;
    }

    @Override
    public String toString() {
        String s = this.c;
        String s1 = this.d;
        String s2 = this.e;
        String s3 = this.h;
        String s4 = this.i;
        String s5 = this.j;
        String s6 = this.k;
        String s7 = this.z;
        String s8 = this.A;
        StringBuilder stringBuilder0 = e.y("CustomProps(grpCode=", this.a, ", grpId=");
        z.z(stringBuilder0, this.b, ", fldId=", s, ", dataId=");
        z.z(stringBuilder0, s1, ", scheduleId=", s2, ", category=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", title=");
        z.z(stringBuilder0, this.g, ", popularRank=", s3, ", popularViewType=");
        z.z(stringBuilder0, s4, ", tableId=", s5, ", postId=");
        stringBuilder0.append(s6);
        stringBuilder0.append(", ref=");
        stringBuilder0.append(this.l);
        stringBuilder0.append(", shot=");
        stringBuilder0.append(this.m);
        stringBuilder0.append(", shotList=");
        stringBuilder0.append(this.n);
        stringBuilder0.append(", ordnum=");
        stringBuilder0.append(this.o);
        stringBuilder0.append(", comment=");
        stringBuilder0.append(this.p);
        stringBuilder0.append(", commentId=");
        stringBuilder0.append(this.q);
        stringBuilder0.append(", originalTableId=");
        stringBuilder0.append(this.r);
        stringBuilder0.append(", originalPostId=");
        stringBuilder0.append(this.s);
        stringBuilder0.append(", linkedTableId=");
        stringBuilder0.append(this.t);
        stringBuilder0.append(", linkedPostId=");
        stringBuilder0.append(this.u);
        stringBuilder0.append(", area=");
        stringBuilder0.append(this.v);
        stringBuilder0.append(", tosomeplaceInfo=");
        stringBuilder0.append(this.w);
        stringBuilder0.append(", tableSelectArea=");
        stringBuilder0.append(this.x);
        stringBuilder0.append(", tableSelectVia=");
        z.z(stringBuilder0, this.y, ", senderId=", s7, ", receiverId=");
        return j0.r(stringBuilder0, s8, ")");
    }
}

