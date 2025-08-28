package okio.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import okio.ByteString;
import okio.U;
import okio.V;
import okio.l;

public abstract class c {
    public static final ByteString a;
    public static final ByteString b;
    public static final ByteString c;
    public static final ByteString d;
    public static final ByteString e;

    static {
        c.a = ByteString.Companion.encodeUtf8("/");
        c.b = ByteString.Companion.encodeUtf8("\\");
        c.c = ByteString.Companion.encodeUtf8("/\\");
        c.d = ByteString.Companion.encodeUtf8(".");
        c.e = ByteString.Companion.encodeUtf8("..");
    }

    public static final ByteString a(V v0) {
        ByteString byteString0 = c.a;
        if(ByteString.indexOf$default(v0.getBytes$okio(), byteString0, 0, 2, null) == -1) {
            return ByteString.indexOf$default(v0.getBytes$okio(), c.b, 0, 2, null) == -1 ? null : c.b;
        }
        return byteString0;
    }

    public static final int access$getIndexOfLastSlash(V v0) {
        int v1 = ByteString.lastIndexOf$default(v0.getBytes$okio(), c.a, 0, 2, null);
        return v1 == -1 ? ByteString.lastIndexOf$default(v0.getBytes$okio(), c.b, 0, 2, null) : v1;
    }

    public static final boolean access$lastSegmentIsDotDot(V v0) {
        if(v0.getBytes$okio().endsWith(c.e)) {
            return v0.getBytes$okio().size() == 2 ? true : v0.getBytes$okio().rangeEquals(v0.getBytes$okio().size() - 3, c.a, 0, 1) || v0.getBytes$okio().rangeEquals(v0.getBytes$okio().size() - 3, c.b, 0, 1);
        }
        return false;
    }

    public static final int access$rootLength(V v0) {
        if(v0.getBytes$okio().size() != 0) {
            if(v0.getBytes$okio().getByte(0) == 0x2F) {
                return 1;
            }
            if(v0.getBytes$okio().getByte(0) == 92) {
                if(v0.getBytes$okio().size() <= 2 || v0.getBytes$okio().getByte(1) != 92) {
                    return 1;
                }
                int v1 = v0.getBytes$okio().indexOf(c.b, 2);
                return v1 == -1 ? v0.getBytes$okio().size() : v1;
            }
            if(v0.getBytes$okio().size() > 2 && v0.getBytes$okio().getByte(1) == 58 && v0.getBytes$okio().getByte(2) == 92) {
                int v2 = (char)v0.getBytes$okio().getByte(0);
                return (97 > v2 || v2 >= 0x7B) && (65 > v2 || v2 >= 91) ? -1 : 3;
            }
        }
        return -1;
    }

    public static final ByteString b(byte b) {
        switch(b) {
            case 0x2F: {
                return c.a;
            }
            case 92: {
                return c.b;
            }
            default: {
                throw new IllegalArgumentException("not a directory separator: " + ((int)b));
            }
        }
    }

    public static final ByteString c(String s) {
        if(A.areEqual(s, "/")) {
            return c.a;
        }
        if(!A.areEqual(s, "\\")) {
            throw new IllegalArgumentException("not a directory separator: " + s);
        }
        return c.b;
    }

    public static final int commonCompareTo(V v0, V v1) {
        A.checkNotNullParameter(v0, "<this>");
        A.checkNotNullParameter(v1, "other");
        return v0.getBytes$okio().compareTo(v1.getBytes$okio());
    }

    public static final boolean commonEquals(V v0, Object object0) {
        A.checkNotNullParameter(v0, "<this>");
        return object0 instanceof V && A.areEqual(((V)object0).getBytes$okio(), v0.getBytes$okio());
    }

    public static final int commonHashCode(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        return v0.getBytes$okio().hashCode();
    }

    public static final boolean commonIsAbsolute(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        return c.access$rootLength(v0) != -1;
    }

    public static final boolean commonIsRelative(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        return c.access$rootLength(v0) == -1;
    }

    public static final boolean commonIsRoot(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        return c.access$rootLength(v0) == v0.getBytes$okio().size();
    }

    public static final String commonName(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        return v0.nameBytes().utf8();
    }

    public static final ByteString commonNameBytes(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        int v1 = c.access$getIndexOfLastSlash(v0);
        if(v1 != -1) {
            return ByteString.substring$default(v0.getBytes$okio(), v1 + 1, 0, 2, null);
        }
        return v0.volumeLetter() == null || v0.getBytes$okio().size() != 2 ? v0.getBytes$okio() : ByteString.EMPTY;
    }

    public static final V commonNormalized(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        return V.Companion.get(v0.toString(), true);
    }

    public static final V commonParent(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        if(!A.areEqual(v0.getBytes$okio(), c.d) && !A.areEqual(v0.getBytes$okio(), c.a) && !A.areEqual(v0.getBytes$okio(), c.b) && !c.access$lastSegmentIsDotDot(v0)) {
            int v1 = c.access$getIndexOfLastSlash(v0);
            if(v1 == 2 && v0.volumeLetter() != null) {
                return v0.getBytes$okio().size() == 3 ? null : new V(ByteString.substring$default(v0.getBytes$okio(), 0, 3, 1, null));
            }
            if(v1 == 1 && v0.getBytes$okio().startsWith(c.b)) {
                return null;
            }
            if(v1 == -1 && v0.volumeLetter() != null) {
                return v0.getBytes$okio().size() == 2 ? null : new V(ByteString.substring$default(v0.getBytes$okio(), 0, 2, 1, null));
            }
            if(v1 == -1) {
                return new V(c.d);
            }
            return v1 == 0 ? new V(ByteString.substring$default(v0.getBytes$okio(), 0, 1, 1, null)) : new V(ByteString.substring$default(v0.getBytes$okio(), 0, v1, 1, null));
        }
        return null;
    }

    public static final V commonRelativeTo(V v0, V v1) {
        A.checkNotNullParameter(v0, "<this>");
        A.checkNotNullParameter(v1, "other");
        if(!A.areEqual(v0.getRoot(), v1.getRoot())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + v0 + " and " + v1).toString());
        }
        List list0 = v0.getSegmentsBytes();
        List list1 = v1.getSegmentsBytes();
        int v2 = Math.min(list0.size(), list1.size());
        int v3;
        for(v3 = 0; v3 < v2 && A.areEqual(list0.get(v3), list1.get(v3)); ++v3) {
        }
        if(v3 == v2 && v0.getBytes$okio().size() == v1.getBytes$okio().size()) {
            return U.get$default(V.Companion, ".", false, 1, null);
        }
        if(list1.subList(v3, list1.size()).indexOf(c.e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + v0 + " and " + v1).toString());
        }
        l l0 = new l();
        ByteString byteString0 = c.a(v1);
        if(byteString0 == null) {
            byteString0 = c.a(v0);
            if(byteString0 == null) {
                byteString0 = c.c(V.DIRECTORY_SEPARATOR);
            }
        }
        int v4 = list1.size();
        for(int v5 = v3; v5 < v4; ++v5) {
            l0.write(c.e);
            l0.write(byteString0);
        }
        int v6 = list0.size();
        while(v3 < v6) {
            l0.write(((ByteString)list0.get(v3)));
            l0.write(byteString0);
            ++v3;
        }
        return c.toPath(l0, false);
    }

    public static final V commonResolve(V v0, String s, boolean z) {
        A.checkNotNullParameter(v0, "<this>");
        A.checkNotNullParameter(s, "child");
        return c.commonResolve(v0, c.toPath(new l().writeUtf8(s), false), z);
    }

    public static final V commonResolve(V v0, ByteString byteString0, boolean z) {
        A.checkNotNullParameter(v0, "<this>");
        A.checkNotNullParameter(byteString0, "child");
        return c.commonResolve(v0, c.toPath(new l().write(byteString0), false), z);
    }

    public static final V commonResolve(V v0, V v1, boolean z) {
        A.checkNotNullParameter(v0, "<this>");
        A.checkNotNullParameter(v1, "child");
        if(!v1.isAbsolute() && v1.volumeLetter() == null) {
            ByteString byteString0 = c.a(v0);
            if(byteString0 == null) {
                byteString0 = c.a(v1);
                if(byteString0 == null) {
                    byteString0 = c.c(V.DIRECTORY_SEPARATOR);
                }
            }
            l l0 = new l();
            l0.write(v0.getBytes$okio());
            if(l0.size() > 0L) {
                l0.write(byteString0);
            }
            l0.write(v1.getBytes$okio());
            return c.toPath(l0, z);
        }
        return v1;
    }

    public static final V commonResolve(V v0, l l0, boolean z) {
        A.checkNotNullParameter(v0, "<this>");
        A.checkNotNullParameter(l0, "child");
        return c.commonResolve(v0, c.toPath(l0, false), z);
    }

    public static final V commonRoot(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        int v1 = c.access$rootLength(v0);
        return v1 == -1 ? null : new V(v0.getBytes$okio().substring(0, v1));
    }

    public static final List commonSegments(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        ArrayList arrayList0 = new ArrayList();
        int v1 = c.access$rootLength(v0);
        if(v1 == -1) {
            v1 = 0;
        }
        else if(v1 < v0.getBytes$okio().size() && v0.getBytes$okio().getByte(v1) == 92) {
            ++v1;
        }
        int v2 = v0.getBytes$okio().size();
        int v3 = v1;
        while(v1 < v2) {
            switch(v0.getBytes$okio().getByte(v1)) {
                case 0x2F: 
                case 92: {
                    arrayList0.add(v0.getBytes$okio().substring(v3, v1));
                    v3 = v1 + 1;
                }
            }
            ++v1;
        }
        if(v3 < v0.getBytes$okio().size()) {
            arrayList0.add(v0.getBytes$okio().substring(v3, v0.getBytes$okio().size()));
        }
        List list0 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object0: arrayList0) {
            list0.add(((ByteString)object0).utf8());
        }
        return list0;
    }

    public static final List commonSegmentsBytes(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        List list0 = new ArrayList();
        int v1 = c.access$rootLength(v0);
        if(v1 == -1) {
            v1 = 0;
        }
        else if(v1 < v0.getBytes$okio().size() && v0.getBytes$okio().getByte(v1) == 92) {
            ++v1;
        }
        int v2 = v0.getBytes$okio().size();
        int v3 = v1;
        while(v1 < v2) {
            switch(v0.getBytes$okio().getByte(v1)) {
                case 0x2F: 
                case 92: {
                    list0.add(v0.getBytes$okio().substring(v3, v1));
                    v3 = v1 + 1;
                }
            }
            ++v1;
        }
        if(v3 < v0.getBytes$okio().size()) {
            list0.add(v0.getBytes$okio().substring(v3, v0.getBytes$okio().size()));
        }
        return list0;
    }

    public static final V commonToPath(String s, boolean z) {
        A.checkNotNullParameter(s, "<this>");
        return c.toPath(new l().writeUtf8(s), z);
    }

    public static final String commonToString(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        return v0.getBytes$okio().utf8();
    }

    public static final Character commonVolumeLetter(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        if(ByteString.indexOf$default(v0.getBytes$okio(), c.a, 0, 2, null) != -1) {
            return null;
        }
        if(v0.getBytes$okio().size() < 2) {
            return null;
        }
        if(v0.getBytes$okio().getByte(1) != 58) {
            return null;
        }
        int v1 = (char)v0.getBytes$okio().getByte(0);
        return (97 > v1 || v1 >= 0x7B) && (65 > v1 || v1 >= 91) ? null : Character.valueOf(((char)v1));
    }

    public static final V toPath(l l0, boolean z) {
        ByteString byteString4;
        ByteString byteString3;
        ByteString byteString1;
        A.checkNotNullParameter(l0, "<this>");
        l l1 = new l();
        ByteString byteString0 = null;
        int v1 = 0;
        while(true) {
            if(!l0.rangeEquals(0L, c.a)) {
                byteString1 = c.b;
                if(l0.rangeEquals(0L, byteString1)) {
                    goto label_8;
                }
                break;
            }
        label_8:
            int v2 = l0.readByte();
            if(byteString0 == null) {
                byteString0 = c.b(((byte)v2));
            }
            ++v1;
        }
        boolean z1 = v1 >= 2 && A.areEqual(byteString0, byteString1);
        ByteString byteString2 = c.c;
        if(z1) {
            A.checkNotNull(byteString0);
            l1.write(byteString0);
            l1.write(byteString0);
        }
        else if(v1 > 0) {
            A.checkNotNull(byteString0);
            l1.write(byteString0);
        }
        else {
            long v3 = l0.indexOfElement(byteString2);
            if(byteString0 == null) {
                byteString0 = v3 == -1L ? c.c(V.DIRECTORY_SEPARATOR) : c.b(l0.getByte(v3));
            }
            if(A.areEqual(byteString0, byteString1) && l0.size() >= 2L && l0.getByte(1L) == 58) {
                int v4 = (char)l0.getByte(0L);
                if(97 <= v4 && v4 < 0x7B || 65 <= v4 && v4 < 91) {
                    if(v3 == 2L) {
                        l1.write(l0, 3L);
                    }
                    else {
                        l1.write(l0, 2L);
                    }
                }
            }
        }
        boolean z2 = l1.size() > 0L;
        ArrayList arrayList0 = new ArrayList();
        while(true) {
            byteString3 = c.d;
            if(l0.exhausted()) {
                break;
            }
            long v5 = l0.indexOfElement(byteString2);
            if(v5 == -1L) {
                byteString4 = l0.readByteString();
            }
            else {
                byteString4 = l0.readByteString(v5);
                l0.readByte();
            }
            ByteString byteString5 = c.e;
            if(A.areEqual(byteString4, byteString5)) {
                if(z2 && arrayList0.isEmpty()) {
                    continue;
                }
                if(z && (z2 || !arrayList0.isEmpty() && !A.areEqual(s0.last(arrayList0), byteString5))) {
                    if(z1 && arrayList0.size() == 1) {
                        continue;
                    }
                    n0.removeLastOrNull(arrayList0);
                }
                else {
                    arrayList0.add(byteString4);
                }
            }
            else if(!A.areEqual(byteString4, byteString3) && !A.areEqual(byteString4, ByteString.EMPTY)) {
                arrayList0.add(byteString4);
            }
        }
        int v6 = arrayList0.size();
        for(int v = 0; v < v6; ++v) {
            if(v > 0) {
                l1.write(byteString0);
            }
            l1.write(((ByteString)arrayList0.get(v)));
        }
        if(l1.size() == 0L) {
            l1.write(byteString3);
        }
        return new V(l1.readByteString());
    }
}

