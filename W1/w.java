package W1;

import C1.b;
import C1.m;
import androidx.work.WorkInfo.State;
import androidx.work.X;
import androidx.work.impl.model.y0;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class w {
    public static final void a(int v, StringBuilder stringBuilder0) {
        if(v <= 0) {
            return;
        }
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            arrayList0.add("?");
        }
        stringBuilder0.append(s0.joinToString$default(arrayList0, ",", null, null, 0, null, null, 62, null));
    }

    public static final m toRawQuery(X x0) {
        String s1;
        A.checkNotNullParameter(x0, "<this>");
        ArrayList arrayList0 = new ArrayList();
        StringBuilder stringBuilder0 = new StringBuilder("SELECT * FROM workspec");
        List list0 = x0.getStates();
        A.checkNotNullExpressionValue(list0, "states");
        String s = " AND";
        if(list0.isEmpty()) {
            s1 = " WHERE";
        }
        else {
            List list1 = x0.getStates();
            A.checkNotNullExpressionValue(list1, "states");
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
            for(Object object0: list1) {
                A.checkNotNull(((WorkInfo.State)object0));
                arrayList1.add(y0.stateToInt(((WorkInfo.State)object0)));
            }
            stringBuilder0.append(" WHERE state IN (");
            w.a(arrayList1.size(), stringBuilder0);
            stringBuilder0.append(")");
            arrayList0.addAll(arrayList1);
            s1 = " AND";
        }
        List list2 = x0.getIds();
        A.checkNotNullExpressionValue(list2, "ids");
        if(!list2.isEmpty()) {
            List list3 = x0.getIds();
            A.checkNotNullExpressionValue(list3, "ids");
            ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(list3, 10));
            for(Object object1: list3) {
                arrayList2.add(((UUID)object1).toString());
            }
            stringBuilder0.append(s1 + " id IN (");
            w.a(x0.getIds().size(), stringBuilder0);
            stringBuilder0.append(")");
            arrayList0.addAll(arrayList2);
            s1 = " AND";
        }
        List list4 = x0.getTags();
        A.checkNotNullExpressionValue(list4, "tags");
        if(list4.isEmpty()) {
            s = s1;
        }
        else {
            stringBuilder0.append(s1 + " id IN (SELECT work_spec_id FROM worktag WHERE tag IN (");
            w.a(x0.getTags().size(), stringBuilder0);
            stringBuilder0.append("))");
            List list5 = x0.getTags();
            A.checkNotNullExpressionValue(list5, "tags");
            arrayList0.addAll(list5);
        }
        List list6 = x0.getUniqueWorkNames();
        A.checkNotNullExpressionValue(list6, "uniqueWorkNames");
        if(!list6.isEmpty()) {
            stringBuilder0.append(s + " id IN (SELECT work_spec_id FROM workname WHERE name IN (");
            w.a(x0.getUniqueWorkNames().size(), stringBuilder0);
            stringBuilder0.append("))");
            List list7 = x0.getUniqueWorkNames();
            A.checkNotNullExpressionValue(list7, "uniqueWorkNames");
            arrayList0.addAll(list7);
        }
        stringBuilder0.append(";");
        String s2 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s2, "builder.toString()");
        return new b(s2, arrayList0.toArray(new Object[0]));
    }
}

