package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Collections;

public abstract class O {
    public static final G a;

    static {
        O.a = new G();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static J calculateDiff(H h0) {
        return O.calculateDiff(h0, true);
    }

    public static J calculateDiff(H h0, boolean z) {
        ArrayList arrayList6;
        M m3;
        ArrayList arrayList5;
        M m2;
        I i0;
        M m1;
        N n1;
        N n2;
        int v20;
        int v19;
        int v16;
        N n0;
        ArrayList arrayList4;
        ArrayList arrayList3;
        int v12;
        int v11;
        int v10;
        int v = h0.getOldListSize();
        int v1 = h0.getNewListSize();
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        arrayList1.add(new M(0, v, 0, v1));
        int v2 = (v + v1 + 1) / 2 * 2 + 1;
        int[] arr_v = new int[v2];
        int[] arr_v1 = new int[v2];
        ArrayList arrayList2 = new ArrayList();
        while(!arrayList1.isEmpty()) {
            M m0 = (M)arrayList1.remove(arrayList1.size() - 1);
            if(m0.b() < 1 || m0.a() < 1) {
            label_114:
                arrayList4 = arrayList2;
                arrayList3 = arrayList1;
                m1 = m0;
                n1 = null;
            }
            else {
                int v3 = (m0.a() + m0.b() + 1) / 2;
                int v4 = 1 + v2 / 2;
                arr_v[v4] = m0.a;
                arr_v1[v4] = m0.b;
                int v5 = 0;
                while(true) {
                    if(v5 >= v3) {
                        goto label_114;
                    }
                    int v6 = Math.abs(m0.b() - m0.a()) % 2 == 1 ? 1 : 0;
                    int v7 = m0.b() - m0.a();
                    int v8 = -v5;
                    int v9 = v8;
                    while(true) {
                        if(v9 > v5) {
                            arrayList4 = arrayList2;
                            arrayList3 = arrayList1;
                            v12 = v3;
                            n0 = null;
                            break;
                        }
                        if(v9 == v8 || v9 != v5 && arr_v[v9 + 1 + v2 / 2] > arr_v[v9 - 1 + v2 / 2]) {
                            v10 = arr_v[v9 + 1 + v2 / 2];
                            v11 = v10;
                        }
                        else {
                            v10 = arr_v[v9 - 1 + v2 / 2];
                            v11 = v10 + 1;
                        }
                        v12 = v3;
                        arrayList3 = arrayList1;
                        int v13 = v11 - m0.a + m0.c - v9;
                        int v14 = v5 == 0 || v11 != v10 ? v13 : v13 - 1;
                        arrayList4 = arrayList2;
                        while(v11 < m0.b && v13 < m0.d && h0.areItemsTheSame(v11, v13)) {
                            ++v11;
                            ++v13;
                        }
                        arr_v[v9 + v2 / 2] = v11;
                        if(v6 == 0) {
                        label_51:
                            v16 = 0;
                        }
                        else {
                            int v15 = v7 - v9;
                            if(v15 >= v8 + 1 && v15 <= v5 - 1 && arr_v1[v15 + v2 / 2] <= v11) {
                                n0 = new N();  // 初始化器: Ljava/lang/Object;-><init>()V
                                n0.startX = v10;
                                n0.startY = v14;
                                n0.endX = v11;
                                n0.endY = v13;
                                n0.reverse = false;
                                break;
                            }
                            else {
                                v16 = v6;
                                goto label_52;
                            }
                            goto label_51;
                        }
                    label_52:
                        v9 += 2;
                        v3 = v12;
                        arrayList1 = arrayList3;
                        arrayList2 = arrayList4;
                        v6 = v16;
                    }
                    if(n0 == null) {
                        boolean z1 = (m0.b() - m0.a()) % 2 == 0;
                        int v17 = m0.b() - m0.a();
                        int v18 = v8;
                        while(true) {
                            if(v18 > v5) {
                                m1 = m0;
                                n2 = null;
                                break;
                            }
                            if(v18 == v8 || v18 != v5 && arr_v1[v18 + 1 + v2 / 2] < arr_v1[v18 - 1 + v2 / 2]) {
                                v19 = arr_v1[v18 + 1 + v2 / 2];
                                v20 = v19;
                            }
                            else {
                                v19 = arr_v1[v18 - 1 + v2 / 2];
                                v20 = v19 - 1;
                            }
                            int v21 = m0.d - (m0.b - v20 - v18);
                            int v22 = v5 == 0 || v20 != v19 ? v21 : v21 + 1;
                            while(true) {
                                if(v20 > m0.a && v21 > m0.c) {
                                    m1 = m0;
                                    if(h0.areItemsTheSame(v20 - 1, v21 - 1)) {
                                        --v20;
                                        --v21;
                                        m0 = m1;
                                        continue;
                                    }
                                    else {
                                        break;
                                    }
                                }
                                m1 = m0;
                                break;
                            }
                            arr_v1[v18 + v2 / 2] = v20;
                            if(z1) {
                                int v23 = v17 - v18;
                                if(v23 >= v8 && v23 <= v5 && arr_v[v23 + v2 / 2] >= v20) {
                                    n2 = new N();  // 初始化器: Ljava/lang/Object;-><init>()V
                                    n2.startX = v20;
                                    n2.startY = v21;
                                    n2.endX = v19;
                                    n2.endY = v22;
                                    n2.reverse = true;
                                    break;
                                }
                            }
                            v18 += 2;
                            m0 = m1;
                        }
                        if(n2 == null) {
                            ++v5;
                            v3 = v12;
                            arrayList1 = arrayList3;
                            arrayList2 = arrayList4;
                            m0 = m1;
                            continue;
                        }
                        else {
                            n1 = n2;
                        }
                    }
                    else {
                        n1 = n0;
                        m1 = m0;
                    }
                    break;
                }
            }
            if(n1 == null) {
                arrayList6 = arrayList3;
                arrayList5 = arrayList4;
                arrayList5.add(m1);
            }
            else {
                if(n1.a() > 0) {
                    int v24 = n1.startY;
                    int v25 = n1.endY - v24;
                    int v26 = n1.startX;
                    int v27 = n1.endX - v26;
                    if(v25 == v27) {
                        i0 = new I(v26, v24, v27);
                    }
                    else if(n1.reverse) {
                        i0 = new I(v26, v24, n1.a());
                    }
                    else if(v25 > v27) {
                        i0 = new I(v26, v24 + 1, n1.a());
                    }
                    else {
                        i0 = new I(v26 + 1, v24, n1.a());
                    }
                    arrayList0.add(i0);
                }
                if(arrayList4.isEmpty()) {
                    m2 = new M();
                    arrayList5 = arrayList4;
                }
                else {
                    arrayList5 = arrayList4;
                    m2 = (M)arrayList5.remove(arrayList4.size() - 1);
                }
                m3 = m1;
                m2.a = m3.a;
                m2.c = m3.c;
                m2.b = n1.startX;
                m2.d = n1.startY;
                arrayList6 = arrayList3;
                arrayList6.add(m2);
                m3.b = m3.b;
                m3.d = m3.d;
                m3.a = n1.endX;
                m3.c = n1.endY;
                arrayList6.add(m3);
            }
            arrayList2 = arrayList5;
            arrayList1 = arrayList6;
        }
        Collections.sort(arrayList0, O.a);
        return new J(h0, arrayList0, arr_v, arr_v1, z);
    }
}

