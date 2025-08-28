package androidx.compose.ui.node;

public abstract class u0 {
    public static final void access$swap(int[] arr_v, int v, int v1) {
        int v2 = arr_v[v];
        arr_v[v] = arr_v[v1];
        arr_v[v1] = v2;
    }

    public static final void executeDiff(int v, int v1, p p0) {
        int v35;
        int v31;
        int v30;
        int v24;
        int v28;
        int v27;
        int v26;
        int v25;
        int v22;
        int v18;
        int v17;
        int v16;
        int v2 = (v + v1 + 1) / 2;
        B b0 = new B(v2 * 3);
        B b1 = new B(v2 * 4);
        int v3 = 0;
        b1.pushRange(0, v, 0, v1);
        int v4 = v2 * 2 + 1;
        int[] arr_v = e.constructor-impl(new int[v4]);
        int[] arr_v1 = e.constructor-impl(new int[v4]);
        int[] arr_v2 = new int[5];
        while(b1.isNotEmpty()) {
            int v5 = b1.pop();
            int v6 = b1.pop();
            int v7 = b1.pop();
            int v8 = b1.pop();
            int v9 = v7 - v8;
            int v10 = v5 - v6;
            if(v9 >= 1 && v10 >= 1) {
                int v11 = (v9 + v10 + 1) / 2;
                e.set-impl(arr_v, 1, v8);
                e.set-impl(arr_v1, 1, v7);
            alab1:
                while(v3 < v11) {
                    int v12 = v9 - v10;
                    int v13 = Math.abs(v12) % 2 == 1 ? 1 : 0;
                    int v14 = -v3;
                    int v15 = v14;
                    while(v15 <= v3) {
                        if(v15 == v14) {
                            v16 = v11;
                        }
                        else {
                            if(v15 == v3) {
                                v16 = v11;
                            }
                            else {
                                v16 = v11;
                                if(e.get-impl(arr_v, v15 + 1) > e.get-impl(arr_v, v15 - 1)) {
                                    goto label_36;
                                }
                            }
                            v17 = e.get-impl(arr_v, v15 - 1);
                            v18 = v17 + 1;
                            goto label_38;
                        }
                    label_36:
                        v18 = e.get-impl(arr_v, v15 + 1);
                        v17 = v18;
                    label_38:
                        int v19 = v18 - v8 + v6 - v15;
                        int v20 = v3 == 0 || v18 != v17 ? v19 : v19 - 1;
                        int v21 = v19;
                        while(true) {
                            if(v18 < v7 && v21 < v5) {
                                v22 = v7;
                                if(((w0)p0).areItemsTheSame(v18, v21)) {
                                    ++v18;
                                    ++v21;
                                    v7 = v22;
                                    continue;
                                }
                                else {
                                    break;
                                }
                            }
                            v22 = v7;
                            break;
                        }
                        e.set-impl(arr_v, v15, v18);
                        if(v13 == 0) {
                        label_62:
                            v24 = 0;
                        }
                        else {
                            int v23 = v12 - v15;
                            if(v23 >= v14 + 1 && v23 <= v3 - 1 && e.get-impl(arr_v1, v23) <= v18) {
                                v25 = v8;
                                u0.fillSnake(v17, v20, v18, v21, false, arr_v2);
                                v26 = v6;
                                v27 = v5;
                                v28 = v22;
                                goto label_100;
                            }
                            else {
                                v24 = v13;
                                goto label_63;
                            }
                            goto label_62;
                        }
                    label_63:
                        v7 = v22;
                        v15 += 2;
                        v11 = v16;
                        v13 = v24;
                    }
                    v25 = v8;
                    boolean z = v12 % 2 == 0;
                    int v29 = v14;
                    while(v29 <= v3) {
                        if(v29 == v14 || v29 != v3 && e.get-impl(arr_v1, v29 + 1) < e.get-impl(arr_v1, v29 - 1)) {
                            v31 = e.get-impl(arr_v1, v29 + 1);
                            v30 = v31;
                        }
                        else {
                            v30 = e.get-impl(arr_v1, v29 - 1);
                            v31 = v30 - 1;
                        }
                        int v32 = v5 - (v7 - v31 - v29);
                        int v33 = v3 == 0 || v31 != v30 ? v32 : v32 + 1;
                        int v34 = v32;
                        while(true) {
                            if(v31 > v25 && v34 > v6) {
                                v35 = v6;
                                v27 = v5;
                                if(((w0)p0).areItemsTheSame(v31 - 1, v34 - 1)) {
                                    --v31;
                                    --v34;
                                    v6 = v35;
                                    v5 = v27;
                                    continue;
                                }
                                else {
                                    break;
                                }
                            }
                            v35 = v6;
                            v27 = v5;
                            break;
                        }
                        e.set-impl(arr_v1, v29, v31);
                        if(z) {
                            int v36 = v12 - v29;
                            if(v36 >= v14 && v36 <= v3 && e.get-impl(arr_v, v36) >= v31) {
                                v28 = v7;
                                v26 = v35;
                                u0.fillSnake(v31, v34, v30, v33, true, arr_v2);
                            label_100:
                                if(h1.getDiagonalSize-impl(arr_v2) > 0) {
                                    h1.addDiagonalToStack-impl(arr_v2, b0);
                                }
                                b1.pushRange(v25, h1.getStartX-impl(arr_v2), v26, h1.getStartY-impl(arr_v2));
                                b1.pushRange(h1.getEndX-impl(arr_v2), v28, h1.getEndY-impl(arr_v2), v27);
                                break alab1;
                            }
                        }
                        v29 += 2;
                        v6 = v35;
                        v5 = v27;
                    }
                    ++v3;
                    v8 = v25;
                }
            }
            v3 = 0;
        }
        b0.sortDiagonals();
        int v37 = 0;
        b0.pushDiagonal(v, v1, 0);
        int v38 = 0;
        int v39 = 0;
        while(v39 < b0.getSize()) {
            int v40 = b0.get(v39);
            int v41 = b0.get(v39 + 2);
            int v42 = b0.get(v39 + 1);
            int v43 = b0.get(v39 + 2);
            int v44 = b0.get(v39 + 2);
            v39 += 3;
            while(v37 < v40 - v41) {
                ((w0)p0).remove(v38, v37);
                ++v37;
            }
            while(v38 < v42 - v43) {
                ((w0)p0).insert(v38);
                ++v38;
            }
            while(v44 > 0) {
                ((w0)p0).same(v37, v38);
                ++v37;
                ++v38;
                --v44;
            }
        }
    }

    public static final void fillSnake(int v, int v1, int v2, int v3, boolean z, int[] arr_v) {
        arr_v[0] = v;
        arr_v[1] = v1;
        arr_v[2] = v2;
        arr_v[3] = v3;
        arr_v[4] = z;
    }
}

