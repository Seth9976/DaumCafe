package androidx.room.util;

import B1.b;
import B1.d;
import S7.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.S0;
import kotlin.collections.T0;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;

public abstract class o {
    public static final String[] a;

    static {
        o.a = new String[]{"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};
    }

    public static final List a(d d0) {
        int v = j.columnIndexOf(d0, "id");
        int v1 = j.columnIndexOf(d0, "seq");
        int v2 = j.columnIndexOf(d0, "from");
        int v3 = j.columnIndexOf(d0, "to");
        List list0 = f0.createListBuilder();
        while(d0.step()) {
            list0.add(new e(((int)d0.getLong(v)), ((int)d0.getLong(v1)), d0.getText(v2), d0.getText(v3)));
        }
        return s0.sorted(f0.build(list0));
    }

    public static final v b(b b0, String s, boolean z) {
        v v5;
        d d0 = b0.prepare("PRAGMA index_xinfo(`" + s + "`)");
        try {
            int v = j.columnIndexOf(d0, "seqno");
            int v1 = j.columnIndexOf(d0, "cid");
            int v2 = j.columnIndexOf(d0, "name");
            int v3 = j.columnIndexOf(d0, "desc");
            if(v != -1 && v1 != -1 && v2 != -1 && v3 != -1) {
                LinkedHashMap linkedHashMap0 = new LinkedHashMap();
                LinkedHashMap linkedHashMap1 = new LinkedHashMap();
                while(d0.step()) {
                    if(((int)d0.getLong(v1)) >= 0) {
                        int v4 = (int)d0.getLong(v);
                        String s1 = d0.getText(v2);
                        String s2 = d0.getLong(v3) <= 0L ? "ASC" : "DESC";
                        linkedHashMap0.put(v4, s1);
                        linkedHashMap1.put(v4, s2);
                    }
                }
                Iterable iterable0 = s0.sortedWith(linkedHashMap0.entrySet(), new m());
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    arrayList0.add(((String)((Map.Entry)object0).getValue()));
                }
                List list0 = s0.toList(arrayList0);
                Iterable iterable1 = s0.sortedWith(linkedHashMap1.entrySet(), new n());
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
                for(Object object1: iterable1) {
                    arrayList1.add(((String)((Map.Entry)object1).getValue()));
                }
                v5 = new v(s, z, list0, s0.toList(arrayList1));
                goto label_38;
            }
            goto label_40;
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            a.closeFinally(d0, throwable0);
            throw throwable1;
        }
    label_38:
        a.closeFinally(d0, null);
        return v5;
    label_40:
        a.closeFinally(d0, null);
        return null;
    }

    public static final int findAffinity(String s) {
        if(s == null) {
            return 5;
        }
        String s1 = s.toUpperCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s1, "toUpperCase(...)");
        if(T.contains$default(s1, "INT", false, 2, null)) {
            return 3;
        }
        if(!T.contains$default(s1, "CHAR", false, 2, null) && !T.contains$default(s1, "CLOB", false, 2, null) && !T.contains$default(s1, "TEXT", false, 2, null)) {
            if(T.contains$default(s1, "BLOB", false, 2, null)) {
                return 5;
            }
            return T.contains$default(s1, "REAL", false, 2, null) || T.contains$default(s1, "FLOA", false, 2, null) || T.contains$default(s1, "DOUB", false, 2, null) ? 4 : 1;
        }
        return 2;
    }

    public static final Set parseFtsOptions(String s) {
        A.checkNotNullParameter(s, "createStatement");
        if(s.length() == 0) {
            return T0.emptySet();
        }
        String s1 = s.substring(T.indexOf$default(s, '(', 0, false, 6, null) + 1, T.lastIndexOf$default(s, ')', 0, false, 6, null));
        A.checkNotNullExpressionValue(s1, "substring(...)");
        ArrayList arrayList0 = new ArrayList();
        kotlin.collections.v v0 = new kotlin.collections.v();
        int v1 = -1;
        int v2 = 0;
        for(int v3 = 0; v2 < s1.length(); ++v3) {
            int v4 = s1.charAt(v2);
            switch(v4) {
                case 44: {
                    if(v0.isEmpty()) {
                        String s2 = s1.substring(v1 + 1, v3);
                        A.checkNotNullExpressionValue(s2, "substring(...)");
                        int v5 = s2.length() - 1;
                        int v6 = 0;
                        boolean z = false;
                        while(v6 <= v5) {
                            boolean z1 = A.compare(s2.charAt((z ? v5 : v6)), 0x20) <= 0;
                            if(z) {
                                if(!z1) {
                                    break;
                                }
                                --v5;
                            }
                            else if(z1) {
                                ++v6;
                            }
                            else {
                                z = true;
                            }
                        }
                        arrayList0.add(s2.subSequence(v6, v5 + 1).toString());
                        v1 = v3;
                    }
                    break;
                }
                case 91: {
                    if(v0.isEmpty()) {
                        v0.addFirst(Character.valueOf('['));
                    }
                    break;
                }
                case 93: {
                    if(!v0.isEmpty()) {
                        Character character0 = (Character)v0.firstOrNull();
                        if(character0 != null && character0.charValue() == 91) {
                            n0.removeLast(v0);
                        }
                    }
                    break;
                }
                case 34: 
                case 39: 
                case 0x60: {
                    if(v0.isEmpty()) {
                        v0.addFirst(Character.valueOf(((char)v4)));
                    }
                    else {
                        Character character1 = (Character)v0.firstOrNull();
                        if(character1 != null && character1.charValue() == v4) {
                            n0.removeLast(v0);
                        }
                    }
                }
            }
            ++v2;
        }
        String s3 = s1.substring(v1 + 1);
        A.checkNotNullExpressionValue(s3, "substring(...)");
        arrayList0.add(T.trim(s3).toString());
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: arrayList0) {
            String s4 = (String)object0;
            String[] arr_s = o.a;
            for(int v7 = 0; v7 < 9; ++v7) {
                if(N.startsWith$default(s4, arr_s[v7], false, 2, null)) {
                    arrayList1.add(object0);
                    break;
                }
            }
        }
        return s0.toSet(arrayList1);
    }

    public static final Set readFtsColumns(b b0, String s) {
        A.checkNotNullParameter(b0, "connection");
        A.checkNotNullParameter(s, "tableName");
        Set set0 = S0.createSetBuilder();
        d d0 = b0.prepare("PRAGMA table_info(`" + s + "`)");
        try {
            if(d0.step()) {
                int v = j.columnIndexOf(d0, "name");
                do {
                    set0.add(d0.getText(v));
                }
                while(d0.step());
            }
        }
        catch(Throwable throwable0) {
            a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        a.closeFinally(d0, null);
        return S0.build(set0);
    }

    public static final Set readFtsOptions(b b0, String s) {
        String s1;
        A.checkNotNullParameter(b0, "connection");
        A.checkNotNullParameter(s, "tableName");
        d d0 = b0.prepare("SELECT * FROM sqlite_master WHERE `name` = \'" + s + '\'');
        try {
            s1 = d0.step() ? d0.getText(j.columnIndexOf(d0, "sql")) : "";
            goto label_13;
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            a.closeFinally(d0, throwable0);
            throw throwable1;
        }
    label_13:
        a.closeFinally(d0, null);
        return o.parseFtsOptions(s1);
    }

    public static final w readTableInfo(b b0, String s) {
        Set set3;
        Set set2;
        Set set1;
        Map map1;
        A.checkNotNullParameter(b0, "connection");
        A.checkNotNullParameter(s, "tableName");
        d d0 = b0.prepare("PRAGMA table_info(`" + s + "`)");
        try {
            if(d0.step()) {
                int v = j.columnIndexOf(d0, "name");
                int v1 = j.columnIndexOf(d0, "type");
                int v2 = j.columnIndexOf(d0, "notnull");
                int v3 = j.columnIndexOf(d0, "pk");
                int v4 = j.columnIndexOf(d0, "dflt_value");
                Map map0 = F0.createMapBuilder();
                do {
                    String s1 = d0.getText(v);
                    map0.put(s1, new r(s1, d0.getText(v1), d0.getLong(v2) != 0L, ((int)d0.getLong(v3)), (d0.isNull(v4) ? null : d0.getText(v4)), 2));
                }
                while(d0.step());
                map1 = F0.build(map0);
            }
            else {
                map1 = G0.emptyMap();
            }
        }
        catch(Throwable throwable0) {
            a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        a.closeFinally(d0, null);
        d d1 = b0.prepare("PRAGMA foreign_key_list(`" + s + "`)");
        try {
            int v5 = j.columnIndexOf(d1, "id");
            int v6 = j.columnIndexOf(d1, "seq");
            int v7 = j.columnIndexOf(d1, "table");
            int v8 = j.columnIndexOf(d1, "on_delete");
            int v9 = j.columnIndexOf(d1, "on_update");
            List list0 = o.a(d1);
            d1.reset();
            Set set0 = S0.createSetBuilder();
            while(d1.step()) {
                if(d1.getLong(v6) == 0L) {
                    int v10 = (int)d1.getLong(v5);
                    ArrayList arrayList0 = new ArrayList();
                    ArrayList arrayList1 = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for(Object object0: list0) {
                        if(((e)object0).getId() == v10) {
                            arrayList2.add(object0);
                        }
                    }
                    for(Object object1: arrayList2) {
                        arrayList0.add(((e)object1).getFrom());
                        arrayList1.add(((e)object1).getTo());
                    }
                    set0.add(new t(d1.getText(v7), d1.getText(v8), d1.getText(v9), arrayList0, arrayList1));
                }
            }
            set1 = S0.build(set0);
        }
        catch(Throwable throwable1) {
            a.closeFinally(d1, throwable1);
            throw throwable1;
        }
        a.closeFinally(d1, null);
        d d2 = b0.prepare("PRAGMA index_list(`" + s + "`)");
        try {
            int v11 = j.columnIndexOf(d2, "name");
            int v12 = j.columnIndexOf(d2, "origin");
            int v13 = j.columnIndexOf(d2, "unique");
            if(v11 != -1 && v12 != -1 && v13 != -1) {
                set2 = S0.createSetBuilder();
                while(true) {
                    if(!d2.step()) {
                        goto label_70;
                    }
                    if(A.areEqual("c", d2.getText(v12))) {
                        v v14 = o.b(b0, d2.getText(v11), d2.getLong(v13) == 1L);
                        if(v14 == null) {
                            goto label_68;
                        }
                        set2.add(v14);
                    }
                }
            }
            goto label_77;
        }
        catch(Throwable throwable2) {
            a.closeFinally(d2, throwable2);
            throw throwable2;
        }
    label_68:
        a.closeFinally(d2, null);
        return new w(s, map1, set1, null);
        try {
        label_70:
            set3 = S0.build(set2);
        }
        catch(Throwable throwable2) {
            a.closeFinally(d2, throwable2);
            throw throwable2;
        }
        a.closeFinally(d2, null);
        return new w(s, map1, set1, set3);
    label_77:
        a.closeFinally(d2, null);
        return new w(s, map1, set1, null);
    }

    public static final B readViewInfo(b b0, String s) {
        B b1;
        A.checkNotNullParameter(b0, "connection");
        A.checkNotNullParameter(s, "viewName");
        d d0 = b0.prepare("SELECT name, sql FROM sqlite_master WHERE type = \'view\' AND name = \'" + s + '\'');
        try {
            b1 = d0.step() ? new B(d0.getText(0), d0.getText(1)) : new B(s, null);
            goto label_13;
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            a.closeFinally(d0, throwable0);
            throw throwable1;
        }
    label_13:
        a.closeFinally(d0, null);
        return b1;
    }
}

