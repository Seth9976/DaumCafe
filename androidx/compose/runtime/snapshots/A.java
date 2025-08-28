package androidx.compose.runtime.snapshots;

import U7.l;
import U7.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class a {
    public static final boolean fastAll(List list0, l l0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(!((Boolean)l0.invoke(list0.get(v1))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean fastAny(List list0, l l0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((Boolean)l0.invoke(list0.get(v1))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final List fastFilterIndexed(List list0, p p0) {
        List list1 = new ArrayList(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = list0.get(v1);
            if(((Boolean)p0.invoke(v1, object0)).booleanValue()) {
                list1.add(object0);
            }
        }
        return list1;
    }

    public static final void fastForEach(List list0, l l0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            l0.invoke(list0.get(v1));
        }
    }

    public static final void fastForEachIndexed(List list0, p p0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            p0.invoke(v1, list0.get(v1));
        }
    }

    public static final Map fastGroupBy(List list0, l l0) {
        Map map0 = new HashMap(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = list0.get(v1);
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = new ArrayList();
                map0.put(object1, object2);
            }
            ((ArrayList)object2).add(object0);
        }
        return map0;
    }

    public static final String fastJoinToString(List list0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(charSequence1);
        int v1 = list0.size();
        int v3 = 0;
        for(int v2 = 0; v2 < v1; ++v2) {
            Object object0 = list0.get(v2);
            ++v3;
            boolean z = true;
            if(v3 > 1) {
                stringBuilder0.append(charSequence0);
            }
            if(v >= 0 && v3 > v) {
                break;
            }
            if(l0 == null) {
                if(object0 != null) {
                    z = object0 instanceof CharSequence;
                }
                if(z) {
                    stringBuilder0.append(((CharSequence)object0));
                }
                else if(object0 instanceof Character) {
                    stringBuilder0.append(((Character)object0).charValue());
                }
                else {
                    stringBuilder0.append(String.valueOf(object0));
                }
            }
            else {
                stringBuilder0.append(((CharSequence)l0.invoke(object0)));
            }
        }
        if(v >= 0 && v3 > v) {
            stringBuilder0.append(charSequence3);
        }
        stringBuilder0.append(charSequence2);
        return stringBuilder0.toString();
    }

    public static String fastJoinToString$default(List list0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return a.fastJoinToString(list0, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static final List fastMap(List list0, l l0) {
        List list1 = new ArrayList(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            list1.add(l0.invoke(list0.get(v1)));
        }
        return list1;
    }

    public static final List fastMapNotNull(List list0, l l0) {
        List list1 = new ArrayList(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = l0.invoke(list0.get(v1));
            if(object0 != null) {
                list1.add(object0);
            }
        }
        return list1;
    }

    public static final Set fastToSet(List list0) {
        Set set0 = new HashSet(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((HashSet)set0).add(list0.get(v1));
        }
        return set0;
    }
}

