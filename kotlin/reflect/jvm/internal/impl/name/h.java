package kotlin.reflect.jvm.internal.impl.name;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public abstract class h {
    public static final Object findValueForMostSpecificFqname(d d0, Map map0) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(map0, "values");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: map0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            d d1 = (d)map$Entry0.getKey();
            if(A.areEqual(d0, d1) || h.isChildOf(d0, d1)) {
                linkedHashMap0.put(map$Entry0.getKey(), map$Entry0.getValue());
            }
        }
        if(linkedHashMap0.isEmpty()) {
            linkedHashMap0 = null;
        }
        if(linkedHashMap0 == null) {
            return null;
        }
        Iterator iterator1 = linkedHashMap0.entrySet().iterator();
        if(!iterator1.hasNext()) {
            return null;
        }
        Object object1 = iterator1.next();
        if(iterator1.hasNext()) {
            int v = h.tail(((d)((Map.Entry)object1).getKey()), d0).asString().length();
            while(true) {
                Object object2 = iterator1.next();
                int v1 = h.tail(((d)((Map.Entry)object2).getKey()), d0).asString().length();
                if(v > v1) {
                    object1 = object2;
                    v = v1;
                }
                if(!iterator1.hasNext()) {
                    break;
                }
            }
        }
        return ((Map.Entry)object1) == null ? null : ((Map.Entry)object1).getValue();
    }

    public static final boolean isChildOf(d d0, d d1) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(d1, "packageName");
        return A.areEqual(h.parentOrNull(d0), d1);
    }

    public static final boolean isSubpackageOf(d d0, d d1) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(d1, "packageName");
        if(!A.areEqual(d0, d1) && !d1.isRoot()) {
            String s = d0.asString();
            A.checkNotNullExpressionValue(s, "this.asString()");
            String s1 = d1.asString();
            A.checkNotNullExpressionValue(s1, "packageName.asString()");
            return N.startsWith$default(s, s1, false, 2, null) && s.charAt(s1.length()) == 46;
        }
        return true;
    }

    public static final boolean isValidJavaFqName(String s) {
        if(s == null) {
            return false;
        }
        State state0 = State.BEGINNING;
        for(int v = 0; v < s.length(); ++v) {
            int v1 = s.charAt(v);
            switch(g.$EnumSwitchMapping$0[state0.ordinal()]) {
                case 1: 
                case 2: {
                    if(!Character.isJavaIdentifierStart(((char)v1))) {
                        return false;
                    }
                    state0 = State.MIDDLE;
                    break;
                }
                case 3: {
                    if(v1 == 46) {
                        state0 = State.AFTER_DOT;
                    }
                    else if(!Character.isJavaIdentifierPart(((char)v1))) {
                        return false;
                    }
                }
            }
        }
        return state0 != State.AFTER_DOT;
    }

    public static final d parentOrNull(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        return d0.isRoot() ? null : d0.parent();
    }

    public static final d tail(d d0, d d1) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(d1, "prefix");
        if(h.isSubpackageOf(d0, d1) && !d1.isRoot()) {
            if(A.areEqual(d0, d1)) {
                A.checkNotNullExpressionValue(d.ROOT, "ROOT");
                return d.ROOT;
            }
            String s = d0.asString();
            A.checkNotNullExpressionValue(s, "asString()");
            String s1 = s.substring(d1.asString().length() + 1);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String).substring(startIndex)");
            return new d(s1);
        }
        return d0;
    }
}

