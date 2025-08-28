package androidx.navigation;

import U7.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.jvm.internal.A;

public abstract class o {
    public static final List missingRequiredArguments(Map map0, l l0) {
        A.checkNotNullParameter(map0, "<this>");
        A.checkNotNullParameter(l0, "isArgumentMissing");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: map0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            m m0 = (m)map$Entry0.getValue();
            Boolean boolean0 = m0 == null ? null : Boolean.valueOf(m0.isNullable());
            A.checkNotNull(boolean0);
            if(!boolean0.booleanValue() && !m0.isDefaultValuePresent()) {
                linkedHashMap0.put(map$Entry0.getKey(), map$Entry0.getValue());
            }
        }
        Iterable iterable0 = linkedHashMap0.keySet();
        List list0 = new ArrayList();
        for(Object object1: iterable0) {
            if(((Boolean)l0.invoke(((String)object1))).booleanValue()) {
                list0.add(object1);
            }
        }
        return list0;
    }
}

