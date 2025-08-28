package net.daum.android.cafe.util;

import B.e;
import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.Log;

public abstract class m {
    public static void a(Context context0, Bitmap bitmap0, Bitmap bitmap1, float f, boolean z) {
        int v27;
        Log.d("BlurUtil", "blur source=" + l.toString(bitmap0));
        Log.d("BlurUtil", "blur target=" + l.toString(bitmap1));
        Log.d("BlurUtil", "blur radius=" + f + ",useRenderScript=" + z);
        if(bitmap0.getWidth() != bitmap1.getWidth()) {
            throw new IllegalArgumentException("source\'s width must match target\'s width");
        }
        if(bitmap0.getHeight() != bitmap1.getHeight()) {
            throw new IllegalArgumentException("source\'s height must match target\'s height");
        }
        long v = SystemClock.elapsedRealtime();
        if(z) {
            RenderScript renderScript0 = RenderScript.create(context0);
            Allocation allocation0 = Allocation.createFromBitmap(renderScript0, bitmap0);
            Allocation allocation1 = Allocation.createTyped(renderScript0, allocation0.getType());
            ScriptIntrinsicBlur scriptIntrinsicBlur0 = ScriptIntrinsicBlur.create(renderScript0, Element.U8_4(renderScript0));
            scriptIntrinsicBlur0.setRadius(f);
            scriptIntrinsicBlur0.setInput(allocation0);
            scriptIntrinsicBlur0.forEach(allocation1);
            allocation1.copyTo(bitmap1);
            renderScript0.destroy();
        }
        else {
            int v1 = bitmap0.getWidth();
            int v2 = bitmap0.getHeight();
            int v3 = v1 * v2;
            int[] arr_v = new int[v3];
            int[] arr_v1 = new int[v3];
            int[] arr_v2 = new int[v3];
            int[] arr_v3 = new int[Math.max(v1, v2)];
            int[] arr_v4 = new int[Math.max(v1, v2)];
            int[] arr_v5 = new int[v3];
            int v4 = v2 - 1;
            bitmap0.getPixels(arr_v5, 0, v1, 0, 0, v1, v2);
            int v5 = ((int)f) + ((int)f) + 1;
            int[] arr_v6 = new int[v5 * 0x100];
            for(int v6 = 0; v6 < v5 * 0x100; ++v6) {
                arr_v6[v6] = v6 / v5;
            }
            int v8 = 0;
            int v9 = 0;
            for(int v7 = 0; v7 < v2; ++v7) {
                int v10 = -((int)f);
                int v11 = 0;
                int v12 = 0;
                int v13 = 0;
                while(v10 <= ((int)f)) {
                    int v14 = arr_v5[Math.min(v1 - 1, Math.max(v10, 0)) + v8];
                    v11 += (v14 & 0xFF0000) >> 16;
                    v12 += (v14 & 0xFF00) >> 8;
                    v13 += v14 & 0xFF;
                    ++v10;
                }
                for(int v15 = 0; v15 < v1; ++v15) {
                    arr_v[v8] = arr_v6[v11];
                    arr_v1[v8] = arr_v6[v12];
                    arr_v2[v8] = arr_v6[v13];
                    if(v7 == 0) {
                        arr_v3[v15] = Math.min(v15 + ((int)f) + 1, v1 - 1);
                        arr_v4[v15] = Math.max(v15 - ((int)f), 0);
                    }
                    int v16 = arr_v5[arr_v3[v15] + v9];
                    int v17 = arr_v5[v9 + arr_v4[v15]];
                    v11 += (v16 & 0xFF0000) - (v17 & 0xFF0000) >> 16;
                    v12 += (v16 & 0xFF00) - (v17 & 0xFF00) >> 8;
                    v13 = (v16 & 0xFF) - (v17 & 0xFF) + v13;
                    ++v8;
                }
                v9 += v1;
            }
            for(int v18 = 0; v18 < v1; ++v18) {
                int v19 = -((int)f);
                int v20 = v19 * v1;
                int v21 = 0;
                int v22 = 0;
                int v23 = 0;
                while(v19 <= ((int)f)) {
                    int v24 = Math.max(0, v20) + v18;
                    v21 += arr_v[v24];
                    v22 += arr_v1[v24];
                    v23 += arr_v2[v24];
                    v20 += v1;
                    ++v19;
                }
                int v25 = v18;
                int v26 = 0;
                while(v26 < v2) {
                    arr_v5[v25] = arr_v6[v21] << 16 | 0xFF000000 | arr_v6[v22] << 8 | arr_v6[v23];
                    if(v18 == 0) {
                        v27 = v4;
                        arr_v3[v26] = Math.min(v26 + ((int)f) + 1, v27) * v1;
                        arr_v4[v26] = Math.max(v26 - ((int)f), 0) * v1;
                    }
                    else {
                        v27 = v4;
                    }
                    int v28 = arr_v3[v26] + v18;
                    int v29 = v18 + arr_v4[v26];
                    v21 = arr_v[v28] - arr_v[v29] + v21;
                    v22 = arr_v1[v28] - arr_v1[v29] + v22;
                    v23 += arr_v2[v28] - arr_v2[v29];
                    v25 += v1;
                    ++v26;
                    v4 = v27;
                }
            }
            bitmap1.setPixels(arr_v5, 0, v1, 0, 0, v1, v2);
        }
        Log.d("BlurUtil", "blur takes " + (SystemClock.elapsedRealtime() - v) + " ms.");
    }

    public static Bitmap blur(Context context0, Bitmap bitmap0, float f) {
        return m.blur(context0, bitmap0, f, false);
    }

    public static Bitmap blur(Context context0, Bitmap bitmap0, float f, boolean z) {
        Bitmap bitmap2;
        Bitmap bitmap1;
        Log.d("BlurUtil", "blur original=" + l.toString(bitmap0));
        Log.d("BlurUtil", "blur radius=" + f + ",overwriteIfPossible=" + z);
        int v = 0x200;
        boolean z1 = bitmap0.getWidth() <= 0x200 && bitmap0.getHeight() <= 0x200;
        Bitmap.Config bitmap$Config0 = bitmap0.getConfig();
        Bitmap.Config bitmap$Config1 = Bitmap.Config.ARGB_8888;
        if(z1 && bitmap$Config0 == bitmap$Config1) {
            Log.d("BlurUtil", "blur source: original");
            bitmap1 = bitmap0;
        }
        else {
            if(z1) {
                Log.d("BlurUtil", "blur source: copy from original with config change: null -> ARGB_8888");
                bitmap1 = bitmap0.copy(bitmap$Config1, true);
                goto label_41;
            }
            int v1 = bitmap0.getWidth();
            int v2 = bitmap0.getHeight();
            boolean z2 = v1 > v2;
            float f1 = z2 ? ((float)v1) : ((float)v2);
            int v3 = z2 ? 0x200 : ((int)(((float)v1) * (512.0f / f1)));
            if(z2) {
                v = (int)(512.0f / f1 * ((float)v2));
            }
            StringBuilder stringBuilder0 = e.t(v1, v2, "blur source: copy from original with size change: ", "x", " -> ");
            stringBuilder0.append(v3);
            stringBuilder0.append("x");
            stringBuilder0.append(v);
            stringBuilder0.append(" (and config may also change)");
            Log.d("BlurUtil", stringBuilder0.toString());
            if(v3 <= 0) {
                throw new IllegalArgumentException("width must be > 0");
            }
            if(v <= 0) {
                throw new IllegalArgumentException("height must be > 0");
            }
            if(!bitmap0.isMutable() && v3 == bitmap0.getWidth() && v == bitmap0.getHeight() && bitmap$Config1 == bitmap0.getConfig()) {
                bitmap1 = bitmap0;
            }
            else {
                bitmap1 = Bitmap.createBitmap(v3, v, bitmap$Config1);
                Matrix matrix0 = new Matrix();
                matrix0.setScale(((float)v3) / ((float)bitmap0.getWidth()), ((float)v) / ((float)bitmap0.getHeight()));
                Paint paint0 = new Paint();
                paint0.setFilterBitmap(true);
                Canvas canvas0 = new Canvas();
                canvas0.setBitmap(bitmap1);
                canvas0.drawBitmap(bitmap0, matrix0, paint0);
                canvas0.setBitmap(null);
            }
        }
    label_41:
        if(bitmap1 == bitmap0 && !z || !bitmap1.isMutable()) {
            Log.d("BlurUtil", "blur target: copy from source with possible mutability change");
            bitmap2 = Bitmap.createBitmap(bitmap1.getWidth(), bitmap1.getHeight(), bitmap1.getConfig());
        }
        else {
            Log.d("BlurUtil", "blur target: source");
            bitmap2 = bitmap1;
        }
        try {
            m.a(context0, bitmap1, bitmap2, f, true);
        }
        catch(RSRuntimeException rSRuntimeException0) {
            Log.e("BlurUtil", "blur retries with the fallback method because of an exception.", rSRuntimeException0);
            m.a(context0, bitmap1, bitmap2, f, false);
        }
        return bitmap2;
    }
}

