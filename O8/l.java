package o8;

import androidx.compose.animation.j0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.collections.x0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record.Operation;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record;
import kotlin.text.N;
import m8.g;

public class l implements g {
    public static final j Companion;
    public final String[] a;
    public final Set b;
    public final List c;
    public static final List d;

    static {
        l.Companion = new j(null);
        String s = s0.joinToString$default(h0.listOf(new Character[]{Character.valueOf('k'), Character.valueOf('o'), Character.valueOf('t'), Character.valueOf('l'), Character.valueOf('i'), Character.valueOf('n')}), "", null, null, 0, null, null, 62, null);
        List list0 = h0.listOf(new String[]{s + "/Any", s + "/Nothing", s + "/Unit", s + "/Throwable", s + "/Number", s + "/Byte", s + "/Double", s + "/Float", s + "/Int", s + "/Long", s + "/Short", s + "/Boolean", s + "/Char", s + "/CharSequence", s + "/String", s + "/Comparable", s + "/Enum", s + "/Array", s + "/ByteArray", s + "/DoubleArray", s + "/FloatArray", s + "/IntArray", s + "/LongArray", s + "/ShortArray", s + "/BooleanArray", s + "/CharArray", s + "/Cloneable", s + "/Annotation", s + "/collections/Iterable", s + "/collections/MutableIterable", s + "/collections/Collection", s + "/collections/MutableCollection", s + "/collections/List", s + "/collections/MutableList", s + "/collections/Set", s + "/collections/MutableSet", s + "/collections/Map", s + "/collections/MutableMap", s + "/collections/Map.Entry", s + "/collections/MutableMap.MutableEntry", s + "/collections/Iterator", s + "/collections/MutableIterator", s + "/collections/ListIterator", s + "/collections/MutableListIterator"});
        l.d = list0;
        Iterable iterable0 = s0.withIndex(list0);
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(iterable0, 10, 16));
        for(Object object0: iterable0) {
            linkedHashMap0.put(((String)((x0)object0).getValue()), ((x0)object0).getIndex());
        }
    }

    public l(String[] arr_s, Set set0, List list0) {
        A.checkNotNullParameter(arr_s, "strings");
        A.checkNotNullParameter(set0, "localNameIndices");
        A.checkNotNullParameter(list0, "records");
        super();
        this.a = arr_s;
        this.b = set0;
        this.c = list0;
    }

    @Override  // m8.g
    public String getQualifiedClassName(int v) {
        return this.getString(v);
    }

    @Override  // m8.g
    public String getString(int v) {
        String s;
        Record jvmProtoBuf$StringTableTypes$Record0 = (Record)this.c.get(v);
        if(jvmProtoBuf$StringTableTypes$Record0.hasString()) {
            s = jvmProtoBuf$StringTableTypes$Record0.getString();
        }
        else if(jvmProtoBuf$StringTableTypes$Record0.hasPredefinedIndex()) {
            List list0 = l.d;
            int v1 = jvmProtoBuf$StringTableTypes$Record0.getPredefinedIndex();
            s = v1 < 0 || v1 >= list0.size() ? this.a[v] : ((String)list0.get(jvmProtoBuf$StringTableTypes$Record0.getPredefinedIndex()));
        }
        else {
            s = this.a[v];
        }
        if(jvmProtoBuf$StringTableTypes$Record0.getSubstringIndexCount() >= 2) {
            List list1 = jvmProtoBuf$StringTableTypes$Record0.getSubstringIndexList();
            A.checkNotNullExpressionValue(list1, "substringIndexList");
            Integer integer0 = (Integer)list1.get(0);
            Integer integer1 = (Integer)list1.get(1);
            A.checkNotNullExpressionValue(integer0, "begin");
            if(((int)integer0) >= 0) {
                A.checkNotNullExpressionValue(integer1, "end");
                if(((int)integer0) <= ((int)integer1) && ((int)integer1) <= s.length()) {
                    A.checkNotNullExpressionValue(s, "string");
                    s = s.substring(((int)integer0), ((int)integer1));
                    A.checkNotNullExpressionValue(s, "this as java.lang.String…ing(startIndex, endIndex)");
                }
            }
        }
        String s1 = s;
        if(jvmProtoBuf$StringTableTypes$Record0.getReplaceCharCount() >= 2) {
            List list2 = jvmProtoBuf$StringTableTypes$Record0.getReplaceCharList();
            A.checkNotNullExpressionValue(list2, "replaceCharList");
            Integer integer2 = (Integer)list2.get(0);
            Integer integer3 = (Integer)list2.get(1);
            A.checkNotNullExpressionValue(s1, "string");
            s1 = N.replace$default(s1, ((char)(((int)integer2))), ((char)(((int)integer3))), false, 4, null);
        }
        String s2 = s1;
        switch(k.$EnumSwitchMapping$0[(jvmProtoBuf$StringTableTypes$Record0.getOperation() == null ? Operation.NONE : jvmProtoBuf$StringTableTypes$Record0.getOperation()).ordinal()]) {
            case 2: {
                A.checkNotNullExpressionValue(s2, "string");
                s2 = N.replace$default(s2, '$', '.', false, 4, null);
                break;
            }
            case 3: {
                if(s2.length() >= 2) {
                    A.checkNotNullExpressionValue(s2, "string");
                    s2 = s2.substring(1, s2.length() - 1);
                    A.checkNotNullExpressionValue(s2, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                A.checkNotNullExpressionValue(s2, "string");
                s2 = N.replace$default(s2, '$', '.', false, 4, null);
            }
        }
        A.checkNotNullExpressionValue(s2, "string");
        return s2;
    }

    @Override  // m8.g
    public boolean isLocalClassName(int v) {
        return this.b.contains(v);
    }
}

