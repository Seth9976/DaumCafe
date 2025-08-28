package androidx.room.util;

import androidx.compose.animation.j0;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.G;
import kotlin.text.N;
import kotlin.text.T;

public abstract class z {
    public static final boolean defaultValueEqualsCommon(String s, String s1) {
        A.checkNotNullParameter(s, "current");
        if(A.areEqual(s, s1)) {
            return true;
        }
        if(s.length() != 0) {
            int v = 0;
            int v1 = 0;
            for(int v2 = 0; v < s.length(); ++v2) {
                int v3 = s.charAt(v);
                if(v2 == 0 && v3 != 40) {
                    return false;
                }
                switch(v3) {
                    case 40: {
                        ++v1;
                        break;
                    }
                    case 41: {
                        --v1;
                        if(v1 == 0 && v2 != s.length() - 1) {
                            return false;
                        }
                    }
                }
                ++v;
            }
            if(v1 == 0) {
                String s2 = s.substring(1, s.length() - 1);
                A.checkNotNullExpressionValue(s2, "substring(...)");
                return A.areEqual(T.trim(s2).toString(), s1);
            }
        }
        return false;
    }

    public static final boolean equalsCommon(r r0, Object object0) {
        A.checkNotNullParameter(r0, "<this>");
        if(r0 == object0) {
            return true;
        }
        if(!(object0 instanceof r)) {
            return false;
        }
        if(r0.isPrimaryKey() != ((r)object0).isPrimaryKey()) {
            return false;
        }
        if(!A.areEqual(r0.name, ((r)object0).name)) {
            return false;
        }
        if(r0.notNull != ((r)object0).notNull) {
            return false;
        }
        String s = r0.defaultValue;
        String s1 = ((r)object0).defaultValue;
        if(r0.createdFrom == 1 && ((r)object0).createdFrom == 2 && s != null && !z.defaultValueEqualsCommon(s, s1)) {
            return false;
        }
        if(r0.createdFrom == 2 && ((r)object0).createdFrom == 1 && s1 != null && !z.defaultValueEqualsCommon(s1, s)) {
            return false;
        }
        if(r0.createdFrom != 0 && r0.createdFrom == ((r)object0).createdFrom) {
            if(s != null) {
                return z.defaultValueEqualsCommon(s, s1) ? r0.affinity == ((r)object0).affinity : false;
            }
            return s1 == null ? r0.affinity == ((r)object0).affinity : false;
        }
        return r0.affinity == ((r)object0).affinity;
    }

    public static final boolean equalsCommon(t t0, Object object0) {
        A.checkNotNullParameter(t0, "<this>");
        if(t0 == object0) {
            return true;
        }
        if(!(object0 instanceof t)) {
            return false;
        }
        if(!A.areEqual(t0.referenceTable, ((t)object0).referenceTable)) {
            return false;
        }
        if(!A.areEqual(t0.onDelete, ((t)object0).onDelete)) {
            return false;
        }
        if(!A.areEqual(t0.onUpdate, ((t)object0).onUpdate)) {
            return false;
        }
        return A.areEqual(t0.columnNames, ((t)object0).columnNames) ? A.areEqual(t0.referenceColumnNames, ((t)object0).referenceColumnNames) : false;
    }

    public static final boolean equalsCommon(v v0, Object object0) {
        A.checkNotNullParameter(v0, "<this>");
        if(v0 == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        if(v0.unique != ((v)object0).unique) {
            return false;
        }
        if(!A.areEqual(v0.columns, ((v)object0).columns)) {
            return false;
        }
        if(!A.areEqual(v0.orders, ((v)object0).orders)) {
            return false;
        }
        return N.startsWith$default(v0.name, "index_", false, 2, null) ? N.startsWith$default(((v)object0).name, "index_", false, 2, null) : A.areEqual(v0.name, ((v)object0).name);
    }

    public static final boolean equalsCommon(w w0, Object object0) {
        A.checkNotNullParameter(w0, "<this>");
        if(w0 == object0) {
            return true;
        }
        if(!(object0 instanceof w)) {
            return false;
        }
        if(!A.areEqual(w0.name, ((w)object0).name)) {
            return false;
        }
        if(!A.areEqual(w0.columns, ((w)object0).columns)) {
            return false;
        }
        if(!A.areEqual(w0.foreignKeys, ((w)object0).foreignKeys)) {
            return false;
        }
        Set set0 = w0.indices;
        if(set0 != null) {
            Set set1 = ((w)object0).indices;
            return set1 == null ? true : A.areEqual(set0, set1);
        }
        return true;
    }

    public static final String formatString(Collection collection0) {
        A.checkNotNullParameter(collection0, "collection");
        return collection0.isEmpty() ? " }" : j0.r(new StringBuilder(), G.prependIndent$default(s0.joinToString$default(collection0, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null), "},");
    }

    public static final int hashCodeCommon(r r0) {
        A.checkNotNullParameter(r0, "<this>");
        int v = (r0.name.hashCode() * 0x1F + r0.affinity) * 0x1F;
        return r0.notNull ? (v + 0x4CF) * 0x1F + r0.primaryKeyPosition : (v + 0x4D5) * 0x1F + r0.primaryKeyPosition;
    }

    public static final int hashCodeCommon(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return t0.referenceColumnNames.hashCode() + j0.i(t0.columnNames, j0.e(j0.e(t0.referenceTable.hashCode() * 0x1F, 0x1F, t0.onDelete), 0x1F, t0.onUpdate), 0x1F);
    }

    public static final int hashCodeCommon(v v0) {
        A.checkNotNullParameter(v0, "<this>");
        return N.startsWith$default(v0.name, "index_", false, 2, null) ? v0.orders.hashCode() + j0.i(v0.columns, (v0.unique + 0x73D447D3) * 0x1F, 0x1F) : v0.orders.hashCode() + j0.i(v0.columns, (v0.name.hashCode() * 0x1F + v0.unique) * 0x1F, 0x1F);
    }

    public static final int hashCodeCommon(w w0) {
        A.checkNotNullParameter(w0, "<this>");
        return w0.foreignKeys.hashCode() + (w0.columns.hashCode() + w0.name.hashCode() * 0x1F) * 0x1F;
    }

    public static final String toStringCommon(r r0) {
        A.checkNotNullParameter(r0, "<this>");
        StringBuilder stringBuilder0 = new StringBuilder("\n            |Column {\n            |   name = \'");
        stringBuilder0.append(r0.name);
        stringBuilder0.append("\',\n            |   type = \'");
        stringBuilder0.append(r0.type);
        stringBuilder0.append("\',\n            |   affinity = \'");
        stringBuilder0.append(r0.affinity);
        stringBuilder0.append("\',\n            |   notNull = \'");
        stringBuilder0.append(r0.notNull);
        stringBuilder0.append("\',\n            |   primaryKeyPosition = \'");
        stringBuilder0.append(r0.primaryKeyPosition);
        stringBuilder0.append("\',\n            |   defaultValue = \'");
        return G.prependIndent$default(G.trimMargin$default(j0.r(stringBuilder0, (r0.defaultValue == null ? "undefined" : r0.defaultValue), "\'\n            |}\n        "), null, 1, null), null, 1, null);
    }

    public static final String toStringCommon(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        G.prependIndent$default(s0.joinToString$default(s0.sorted(t0.columnNames), ",", null, null, 0, null, null, 62, null), null, 1, null);
        G.prependIndent$default("},", null, 1, null);
        G.prependIndent$default(s0.joinToString$default(s0.sorted(t0.referenceColumnNames), ",", null, null, 0, null, null, 62, null), null, 1, null);
        G.prependIndent$default(" }", null, 1, null);
        return G.prependIndent$default(G.trimMargin$default(("\n            |ForeignKey {\n            |   referenceTable = \'" + t0.referenceTable + "\',\n            |   onDelete = \'" + t0.onDelete + "\',\n            |   onUpdate = \'" + t0.onUpdate + "\',\n            |   columnNames = {" + L.INSTANCE + "\n            |   referenceColumnNames = {" + L.INSTANCE + "\n            |}\n        "), null, 1, null), null, 1, null);
    }

    public static final String toStringCommon(v v0) {
        A.checkNotNullParameter(v0, "<this>");
        G.prependIndent$default(s0.joinToString$default(v0.columns, ",", null, null, 0, null, null, 62, null), null, 1, null);
        G.prependIndent$default("},", null, 1, null);
        G.prependIndent$default(s0.joinToString$default(v0.orders, ",", null, null, 0, null, null, 62, null), null, 1, null);
        G.prependIndent$default(" }", null, 1, null);
        return G.prependIndent$default(G.trimMargin$default(("\n            |Index {\n            |   name = \'" + v0.name + "\',\n            |   unique = \'" + v0.unique + "\',\n            |   columns = {" + L.INSTANCE + "\n            |   orders = {" + L.INSTANCE + "\n            |}\n        "), null, 1, null), null, 1, null);
    }

    public static final String toStringCommon(w w0) {
        List list0;
        A.checkNotNullParameter(w0, "<this>");
        StringBuilder stringBuilder0 = new StringBuilder("\n            |TableInfo {\n            |    name = \'");
        stringBuilder0.append(w0.name);
        stringBuilder0.append("\',\n            |    columns = {");
        stringBuilder0.append(z.formatString(s0.sortedWith(w0.columns.values(), new x())));
        stringBuilder0.append("\n            |    foreignKeys = {");
        stringBuilder0.append(z.formatString(w0.foreignKeys));
        stringBuilder0.append("\n            |    indices = {");
        Set set0 = w0.indices;
        if(set0 == null) {
            list0 = h0.emptyList();
        }
        else {
            list0 = s0.sortedWith(set0, new y());
            if(list0 == null) {
                list0 = h0.emptyList();
            }
        }
        stringBuilder0.append(z.formatString(list0));
        stringBuilder0.append("\n            |}\n        ");
        return G.trimMargin$default(stringBuilder0.toString(), null, 1, null);
    }
}

