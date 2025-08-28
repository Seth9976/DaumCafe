package androidx.fragment.app;

import B.e;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;

public final class z0 implements v0 {
    public final String a;
    public final A0 b;

    public z0(A0 a00, String s) {
        super();
        this.b = a00;
        this.a = s;
    }

    @Override  // androidx.fragment.app.v0
    public boolean generateOps(ArrayList arrayList0, ArrayList arrayList1) {
        String s1;
        A0 a00 = this.b;
        String s = this.a;
        int v = a00.B(-1, s, true);
        if(v < 0) {
            return false;
        }
        int v1 = v;
        while(v1 < a00.d.size()) {
            a a0 = (a)a00.d.get(v1);
            if(a0.r) {
                ++v1;
                continue;
            }
            a00.a0(new IllegalArgumentException("saveBackStack(\"" + s + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + a0 + " that did not use setReorderingAllowed(true)."));
            throw null;
        }
        HashSet hashSet0 = new HashSet();
        for(int v2 = v; v2 < a00.d.size(); ++v2) {
            a a1 = (a)a00.d.get(v2);
            HashSet hashSet1 = new HashSet();
            HashSet hashSet2 = new HashSet();
            for(Object object0: a1.c) {
                P0 p00 = (P0)object0;
                J j0 = p00.b;
                if(j0 != null) {
                    if(!p00.c || (p00.a == 1 || p00.a == 2 || p00.a == 8)) {
                        hashSet0.add(j0);
                        hashSet1.add(j0);
                    }
                    if(p00.a == 1 || p00.a == 2) {
                        hashSet2.add(j0);
                    }
                }
            }
            hashSet1.removeAll(hashSet2);
            if(!hashSet1.isEmpty()) {
                StringBuilder stringBuilder0 = e.y("saveBackStack(\"", s, "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                if(hashSet1.size() == 1) {
                    Object object1 = hashSet1.iterator().next();
                    s1 = " " + object1;
                }
                else {
                    s1 = "s " + hashSet1;
                }
                stringBuilder0.append(s1);
                stringBuilder0.append(" in ");
                stringBuilder0.append(a1);
                stringBuilder0.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                a00.a0(new IllegalArgumentException(stringBuilder0.toString()));
                throw null;
            }
        }
        ArrayDeque arrayDeque0 = new ArrayDeque(hashSet0);
        while(!arrayDeque0.isEmpty()) {
            J j1 = (J)arrayDeque0.removeFirst();
            if(j1.mRetainInstance) {
                StringBuilder stringBuilder1 = e.y("saveBackStack(\"", s, "\") must not contain retained fragments. Found ");
                stringBuilder1.append((hashSet0.contains(j1) ? "direct reference to retained " : "retained child "));
                stringBuilder1.append("fragment ");
                stringBuilder1.append(j1);
                a00.a0(new IllegalArgumentException(stringBuilder1.toString()));
                throw null;
            }
            for(Object object2: j1.mChildFragmentManager.c.e()) {
                J j2 = (J)object2;
                if(j2 != null) {
                    arrayDeque0.addLast(j2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for(Object object3: hashSet0) {
            arrayList2.add(((J)object3).mWho);
        }
        ArrayList arrayList3 = new ArrayList(a00.d.size() - v);
        for(int v3 = v; v3 < a00.d.size(); ++v3) {
            arrayList3.add(null);
        }
        BackStackState backStackState0 = new BackStackState(arrayList2, arrayList3);
        for(int v4 = a00.d.size() - 1; v4 >= v; --v4) {
            a a2 = (a)a00.d.remove(v4);
            a a3 = new a(a2);
            a3.e();
            arrayList3.set(v4 - v, new BackStackRecordState(a3));
            a2.w = true;
            arrayList0.add(a2);
            arrayList1.add(Boolean.TRUE);
        }
        a00.l.put(s, backStackState0);
        return true;
    }
}

