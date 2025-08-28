package v2;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader.Token;
import com.airbnb.lottie.parser.moshi.b;
import java.util.ArrayList;
import java.util.Arrays;
import s2.d;
import w2.i;

public final class o implements N {
    public int a;

    public o(int v) {
        super();
        this.a = v;
    }

    @Override  // v2.N
    public Object parse(b b0, float f) {
        return this.parse(b0, f);
    }

    public d parse(b b0, float f) {
        int v18;
        float f6;
        int v22;
        int v20;
        ArrayList arrayList0 = new ArrayList();
        boolean z = b0.peek() == JsonReader.Token.BEGIN_ARRAY;
        if(z) {
            b0.beginArray();
        }
        while(b0.hasNext()) {
            arrayList0.add(((float)b0.nextDouble()));
        }
        if(arrayList0.size() == 4 && ((float)(((Float)arrayList0.get(0)))) == 1.0f) {
            arrayList0.set(0, 0.0f);
            arrayList0.add(1.0f);
            arrayList0.add(((Float)arrayList0.get(1)));
            arrayList0.add(((Float)arrayList0.get(2)));
            arrayList0.add(((Float)arrayList0.get(3)));
            this.a = 2;
        }
        if(z) {
            b0.endArray();
        }
        if(this.a == -1) {
            this.a = arrayList0.size() / 4;
        }
        int v = this.a;
        float[] arr_f = new float[v];
        int[] arr_v = new int[v];
        int v2 = 0;
        int v3 = 0;
        for(int v1 = 0; v1 < this.a * 4; ++v1) {
            double f1 = (double)(((float)(((Float)arrayList0.get(v1)))));
            if(v1 % 4 != 0) {
                switch(v1 % 4) {
                    case 1: {
                        v2 = (int)(f1 * 255.0);
                        break;
                    }
                    case 2: {
                        v3 = (int)(f1 * 255.0);
                        break;
                    }
                    case 3: {
                        arr_v[v1 / 4] = Color.argb(0xFF, v2, v3, ((int)(f1 * 255.0)));
                    }
                }
            }
            else if(v1 / 4 <= 0 || arr_f[v1 / 4 - 1] < ((float)f1)) {
                arr_f[v1 / 4] = (float)f1;
            }
            else {
                arr_f[v1 / 4] = ((float)f1) + 0.01f;
            }
        }
        d d0 = new d(arr_f, arr_v);
        int v4 = this.a * 4;
        if(arrayList0.size() > v4) {
            float[] arr_f1 = d0.getPositions();
            int[] arr_v1 = d0.getColors();
            int v5 = (arrayList0.size() - v4) / 2;
            float[] arr_f2 = new float[v5];
            float[] arr_f3 = new float[v5];
            int v6 = 0;
            while(v4 < arrayList0.size()) {
                if(v4 % 2 == 0) {
                    arr_f2[v6] = (float)(((Float)arrayList0.get(v4)));
                }
                else {
                    arr_f3[v6] = (float)(((Float)arrayList0.get(v4)));
                    ++v6;
                }
                ++v4;
            }
            float[] arr_f4 = d0.getPositions();
            if(arr_f4.length == 0) {
                arr_f4 = arr_f2;
            }
            else if(v5 != 0) {
                int v7 = arr_f4.length + v5;
                float[] arr_f5 = new float[v7];
                int v9 = 0;
                int v10 = 0;
                int v11 = 0;
                for(int v8 = 0; true; ++v8) {
                    float f2 = NaNf;
                    if(v8 >= v7) {
                        break;
                    }
                    float f3 = v10 >= arr_f4.length ? NaNf : arr_f4[v10];
                    if(v11 < v5) {
                        f2 = arr_f2[v11];
                    }
                    if(Float.isNaN(f2) || f3 < f2) {
                        arr_f5[v8] = f3;
                        ++v10;
                    }
                    else if(Float.isNaN(f3) || f2 < f3) {
                        arr_f5[v8] = f2;
                        ++v11;
                    }
                    else {
                        arr_f5[v8] = f3;
                        ++v10;
                        ++v11;
                        ++v9;
                    }
                }
                arr_f4 = v9 == 0 ? arr_f5 : Arrays.copyOf(arr_f5, v7 - v9);
            }
            int[] arr_v2 = new int[arr_f4.length];
            int v12 = 0;
            while(v12 < arr_f4.length) {
                float f4 = arr_f4[v12];
                int v13 = Arrays.binarySearch(arr_f1, f4);
                int v14 = Arrays.binarySearch(arr_f2, f4);
                if(v13 < 0 || v14 > 0) {
                    if(v14 < 0) {
                        v14 = -(v14 + 1);
                    }
                    float f8 = arr_f3[v14];
                    if(arr_v1.length < 2 || f4 == arr_f1[0]) {
                        v22 = arr_v1[0];
                    }
                    else {
                        int v19 = 1;
                        while(v19 < arr_f1.length) {
                            float f9 = arr_f1[v19];
                            if(f9 < f4 && v19 != arr_f1.length - 1) {
                                ++v19;
                                continue;
                            }
                            if(v19 != arr_f1.length - 1 || f4 < f9) {
                                float f10 = arr_f1[v19 - 1];
                                int v21 = w2.b.evaluate((f4 - f10) / (f9 - f10), arr_v1[v19 - 1], arr_v1[v19]);
                                v20 = Color.argb(((int)(f8 * 255.0f)), Color.red(v21), Color.green(v21), Color.blue(v21));
                            }
                            else {
                                v20 = Color.argb(((int)(f8 * 255.0f)), Color.red(arr_v1[v19]), Color.green(arr_v1[v19]), Color.blue(arr_v1[v19]));
                            }
                            v22 = v20;
                            goto label_137;
                        }
                        throw new IllegalArgumentException("Unreachable code.");
                    }
                label_137:
                    arr_v2[v12] = v22;
                }
                else {
                    int v15 = arr_v1[v13];
                    if(v5 < 2 || f4 <= arr_f2[0]) {
                        v18 = Color.argb(((int)(arr_f3[0] * 255.0f)), Color.red(v15), Color.green(v15), Color.blue(v15));
                    }
                    else {
                        int v16 = 1;
                        while(v16 < v5) {
                            float f5 = arr_f2[v16];
                            int v17 = Float.compare(f5, f4);
                            if(v17 < 0 && v16 != v5 - 1) {
                                ++v16;
                                continue;
                            }
                            if(v17 <= 0) {
                                f6 = arr_f3[v16];
                            }
                            else {
                                float f7 = arr_f2[v16 - 1];
                                f6 = i.lerp(arr_f3[v16 - 1], arr_f3[v16], (f4 - f7) / (f5 - f7));
                            }
                            v18 = Color.argb(((int)(f6 * 255.0f)), Color.red(v15), Color.green(v15), Color.blue(v15));
                            goto label_115;
                        }
                        throw new IllegalArgumentException("Unreachable code.");
                    }
                label_115:
                    arr_v2[v12] = v18;
                }
                ++v12;
            }
            return new d(arr_f4, arr_v2);
        }
        return d0;
    }
}

