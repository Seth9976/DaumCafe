package l4;

import j4.D;
import j4.E;
import j4.Y;
import java.util.ArrayList;
import java.util.zip.Inflater;

public abstract class g {
    public static ArrayList a(E e0) {
        ArrayList arrayList2;
        Object object0;
        int v19;
        ArrayList arrayList1;
        E e1 = e0;
        if(e0.readUnsignedByte() != 0) {
            return null;
        }
        e1.skipBytes(7);
        int v = e0.readInt();
        if(v == 0x64666C38) {
            E e2 = new E();
            Inflater inflater0 = new Inflater(true);
            try {
                if(!Y.inflate(e1, e2, inflater0)) {
                    goto label_13;
                }
                goto label_15;
            }
            catch(Throwable throwable0) {
                inflater0.end();
                throw throwable0;
            }
        label_13:
            inflater0.end();
            return null;
        label_15:
            inflater0.end();
            e1 = e2;
        }
        else if(v != 0x72617720) {
            return null;
        }
        ArrayList arrayList0 = new ArrayList();
        int v1 = e1.getPosition();
        int v2 = e1.limit();
        while(v1 < v2) {
            int v3 = e1.readInt() + v1;
            if(v3 > v1 && v3 <= v2) {
                if(e1.readInt() == 0x6D657368) {
                    int v4 = e1.readInt();
                    if(v4 <= 10000) {
                        float[] arr_f = new float[v4];
                        for(int v5 = 0; v5 < v4; ++v5) {
                            arr_f[v5] = e1.readFloat();
                        }
                        int v6 = e1.readInt();
                        if(v6 <= 32000) {
                            arrayList1 = arrayList0;
                            int v7 = (int)Math.ceil(Math.log(((double)v4) * 2.0) / 0.693147);
                            D d0 = new D(e1.data);
                            d0.setPosition(e1.getPosition() * 8);
                            float[] arr_f1 = new float[v6 * 5];
                            int[] arr_v = new int[5];
                            int v8 = 0;
                            int v9 = 0;
                            while(v8 < v6) {
                                int v10 = 0;
                                while(v10 < 5) {
                                    int v11 = arr_v[v10];
                                    int v12 = d0.readBits(v7);
                                    int v13 = (v12 >> 1 ^ -(v12 & 1)) + v11;
                                    if(v13 >= v4 || v13 < 0) {
                                        v19 = v2;
                                        object0 = null;
                                        goto label_99;
                                    }
                                    arr_f1[v9] = arr_f[v13];
                                    arr_v[v10] = v13;
                                    ++v10;
                                    ++v9;
                                }
                                ++v8;
                            }
                            d0.setPosition(d0.getPosition() + 7 & -8);
                            int v14 = d0.readBits(0x20);
                            e[] arr_e = new e[v14];
                            int v15 = 0;
                            while(v15 < v14) {
                                int v16 = d0.readBits(8);
                                int v17 = d0.readBits(8);
                                int v18 = d0.readBits(0x20);
                                if(v18 <= 0x1F400) {
                                    v19 = v2;
                                    int v20 = (int)Math.ceil(Math.log(((double)v6) * 2.0) / 0.693147);
                                    float[] arr_f2 = new float[v18 * 3];
                                    float[] arr_f3 = new float[v18 * 2];
                                    int v21 = 0;
                                    int v22 = 0;
                                    while(v21 < v18) {
                                        int v23 = d0.readBits(v20);
                                        int v24 = (v23 >> 1 ^ -(v23 & 1)) + v22;
                                        if(v24 < 0 || v24 >= v6) {
                                            object0 = null;
                                            goto label_99;
                                        }
                                        arr_f2[v21 * 3] = arr_f1[v24 * 5];
                                        arr_f2[v21 * 3 + 1] = arr_f1[v24 * 5 + 1];
                                        arr_f2[v21 * 3 + 2] = arr_f1[v24 * 5 + 2];
                                        arr_f3[v21 * 2] = arr_f1[v24 * 5 + 3];
                                        arr_f3[v21 * 2 + 1] = arr_f1[v24 * 5 + 4];
                                        ++v21;
                                        v22 = v24;
                                    }
                                    arr_e[v15] = new e(v16, arr_f2, arr_f3, v17);
                                    ++v15;
                                    v2 = v19;
                                    continue;
                                }
                                v19 = v2;
                                object0 = null;
                                goto label_99;
                            }
                            v19 = v2;
                            object0 = new d(arr_e);
                        }
                    }
                    else {
                        object0 = null;
                        arrayList1 = arrayList0;
                        v19 = v2;
                    }
                label_99:
                    if(object0 == null) {
                        return null;
                    }
                    arrayList2 = arrayList1;
                    arrayList2.add(object0);
                }
                else {
                    arrayList2 = arrayList0;
                    v19 = v2;
                }
                e1.setPosition(v3);
                arrayList0 = arrayList2;
                v1 = v3;
                v2 = v19;
                continue;
            }
            return null;
        }
        return arrayList0;
    }

    public static f decode(byte[] arr_b, int v) {
        ArrayList arrayList0;
        E e0 = new E(arr_b);
        try {
            e0.skipBytes(4);
            int v1 = e0.readInt();
            e0.setPosition(0);
            if(v1 == 0x70726F6A) {
                e0.skipBytes(8);
                int v2 = e0.getPosition();
                int v3 = e0.limit();
                while(true) {
                    if(v2 >= v3) {
                        goto label_20;
                    }
                    int v4 = e0.readInt() + v2;
                    if(v4 <= v2 || v4 > v3) {
                        goto label_20;
                    }
                    switch(e0.readInt()) {
                        case 0x6D736870: 
                        case 0x79746D70: {
                            break;
                        }
                        default: {
                            e0.setPosition(v4);
                            v2 = v4;
                            continue;
                        }
                    }
                    e0.setLimit(v4);
                    arrayList0 = g.a(e0);
                    break;
                }
            }
            else {
                arrayList0 = g.a(e0);
                goto label_21;
            label_20:
                arrayList0 = null;
            }
        }
        catch(ArrayIndexOutOfBoundsException unused_ex) {
            goto label_20;
        }
    label_21:
        if(arrayList0 == null) {
            return null;
        }
        switch(arrayList0.size()) {
            case 1: {
                return new f(((d)arrayList0.get(0)), v);
            }
            case 2: {
                return new f(((d)arrayList0.get(0)), ((d)arrayList0.get(1)), v);
            }
            default: {
                return null;
            }
        }
    }
}

