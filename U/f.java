package U;

import O.i;
import Z7.B;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.y;
import java.util.List;
import kotlin.collections.G;

public abstract class f {
    public static boolean a = true;
    public static boolean b;

    public static final float a(float[] arr_f, float[] arr_f1) {
        float f = 0.0f;
        for(int v = 0; v < arr_f.length; ++v) {
            f += arr_f[v] * arr_f1[v];
        }
        return f;
    }

    public static final float access$calculateImpulseVelocity(float[] arr_f, float[] arr_f1, int v, boolean z) {
        float f = arr_f1[v - 1];
        float f1 = 0.0f;
        int v1 = v - 1;
        while(v1 > 0) {
            float f2 = arr_f1[v1 - 1];
            if(f != f2) {
                float f3 = (z ? -arr_f[v1 - 1] : arr_f[v1] - arr_f[v1 - 1]) / (f - f2);
                f1 = v1 == v - 1 ? (Math.abs(f3) * (f3 - Math.signum(f1) * ((float)Math.sqrt(Math.abs(f1) * 2.0f))) + f1) * 0.5f : Math.abs(f3) * (f3 - Math.signum(f1) * ((float)Math.sqrt(Math.abs(f1) * 2.0f))) + f1;
            }
            --v1;
            f = f2;
        }
        return Math.signum(f1) * ((float)Math.sqrt(Math.abs(f1) * 2.0f));
    }

    public static final void access$set(a[] arr_a, int v, long v1, float f) {
        a a0 = arr_a[v];
        if(a0 == null) {
            arr_a[v] = new a(v1, f);
            return;
        }
        a0.setTime(v1);
        a0.setDataPoint(f);
    }

    public static final void addPointerInputChange(e e0, y y0) {
        int v = 0;
        if(f.a) {
            if(n.changedToDownIgnoreConsumed(y0)) {
                e0.resetTracking();
            }
            if(!n.changedToUpIgnoreConsumed(y0)) {
                List list0 = y0.getHistorical();
                int v1 = list0.size();
                while(v < v1) {
                    androidx.compose.ui.input.pointer.e e1 = (androidx.compose.ui.input.pointer.e)list0.get(v);
                    e0.addPosition-Uv8p0NA(e1.getUptimeMillis(), e1.getOriginalEventPosition-F1C5BW0$ui_release());
                    ++v;
                }
                e0.addPosition-Uv8p0NA(y0.getUptimeMillis(), y0.getOriginalEventPosition-F1C5BW0$ui_release());
            }
            if(n.changedToUpIgnoreConsumed(y0) && y0.getUptimeMillis() - e0.getLastMoveEventTimeStamp$ui_release() > 40L) {
                e0.resetTracking();
            }
            e0.setLastMoveEventTimeStamp$ui_release(y0.getUptimeMillis());
            return;
        }
        if(n.changedToDownIgnoreConsumed(y0)) {
            e0.setCurrentPointerPositionAccumulator-k-4lQ0M$ui_release(y0.getPosition-F1C5BW0());
            e0.resetTracking();
        }
        long v2 = y0.getPreviousPosition-F1C5BW0();
        List list1 = y0.getHistorical();
        int v3 = list1.size();
        while(v < v3) {
            androidx.compose.ui.input.pointer.e e2 = (androidx.compose.ui.input.pointer.e)list1.get(v);
            e0.setCurrentPointerPositionAccumulator-k-4lQ0M$ui_release(i.plus-MK-Hz9U(e0.getCurrentPointerPositionAccumulator-F1C5BW0$ui_release(), i.minus-MK-Hz9U(e2.getPosition-F1C5BW0(), v2)));
            e0.addPosition-Uv8p0NA(e2.getUptimeMillis(), e0.getCurrentPointerPositionAccumulator-F1C5BW0$ui_release());
            ++v;
            v2 = e2.getPosition-F1C5BW0();
        }
        e0.setCurrentPointerPositionAccumulator-k-4lQ0M$ui_release(i.plus-MK-Hz9U(e0.getCurrentPointerPositionAccumulator-F1C5BW0$ui_release(), i.minus-MK-Hz9U(y0.getPosition-F1C5BW0(), v2)));
        e0.addPosition-Uv8p0NA(y0.getUptimeMillis(), e0.getCurrentPointerPositionAccumulator-F1C5BW0$ui_release());
    }

    public static final boolean getVelocityTrackerAddPointsFix() {
        return f.a;
    }

    public static void getVelocityTrackerAddPointsFix$annotations() {
    }

    public static final boolean getVelocityTrackerStrategyUseImpulse() {
        return f.b;
    }

    public static void getVelocityTrackerStrategyUseImpulse$annotations() {
    }

    public static final float[] polyFitLeastSquares(float[] arr_f, float[] arr_f1, int v, int v1, float[] arr_f2) {
        if(v1 < 1) {
            W.a.throwIllegalArgumentException("The degree must be at positive integer");
        }
        if(v == 0) {
            W.a.throwIllegalArgumentException("At least one point must be provided");
        }
        if(v1 >= v) {
            v1 = v - 1;
        }
        float[][] arr2_f = new float[v1 + 1][];
        for(int v2 = 0; v2 < v1 + 1; ++v2) {
            arr2_f[v2] = new float[v];
        }
        for(int v3 = 0; v3 < v; ++v3) {
            arr2_f[0][v3] = 1.0f;
            for(int v4 = 1; v4 < v1 + 1; ++v4) {
                arr2_f[v4][v3] = arr2_f[v4 - 1][v3] * arr_f[v3];
            }
        }
        float[][] arr2_f1 = new float[v1 + 1][];
        for(int v5 = 0; v5 < v1 + 1; ++v5) {
            arr2_f1[v5] = new float[v];
        }
        float[][] arr2_f2 = new float[v1 + 1][];
        for(int v6 = 0; v6 < v1 + 1; ++v6) {
            arr2_f2[v6] = new float[v1 + 1];
        }
        for(int v7 = 0; v7 < v1 + 1; ++v7) {
            float[] arr_f3 = arr2_f1[v7];
            G.copyInto(arr2_f[v7], arr_f3, 0, 0, v);
            for(int v8 = 0; v8 < v7; ++v8) {
                float[] arr_f4 = arr2_f1[v8];
                float f = f.a(arr_f3, arr_f4);
                for(int v9 = 0; v9 < v; ++v9) {
                    arr_f3[v9] -= arr_f4[v9] * f;
                }
            }
            float f1 = (float)Math.sqrt(f.a(arr_f3, arr_f3));
            if(f1 < 0.000001f) {
                f1 = 0.000001f;
            }
            float f2 = 1.0f / f1;
            for(int v10 = 0; v10 < v; ++v10) {
                arr_f3[v10] *= f2;
            }
            float[] arr_f5 = arr2_f2[v7];
            for(int v11 = 0; v11 < v1 + 1; ++v11) {
                arr_f5[v11] = v11 >= v7 ? f.a(arr_f3, arr2_f[v11]) : 0.0f;
            }
        }
        for(int v12 = v1; -1 < v12; --v12) {
            float f3 = f.a(arr2_f1[v12], arr_f1);
            float[] arr_f6 = arr2_f2[v12];
            int v13 = v12 + 1;
            if(v13 <= v1) {
                for(int v14 = v1; true; --v14) {
                    f3 -= arr_f6[v14] * arr_f2[v14];
                    if(v14 == v13) {
                        break;
                    }
                }
            }
            arr_f2[v12] = f3 / arr_f6[v12];
        }
        return arr_f2;
    }

    public static float[] polyFitLeastSquares$default(float[] arr_f, float[] arr_f1, int v, int v1, float[] arr_f2, int v2, Object object0) {
        if((v2 & 16) != 0) {
            arr_f2 = new float[B.coerceAtLeast(v1 + 1, 0)];
        }
        return f.polyFitLeastSquares(arr_f, arr_f1, v, v1, arr_f2);
    }

    public static final void setVelocityTrackerAddPointsFix(boolean z) {
        f.a = z;
    }

    public static final void setVelocityTrackerStrategyUseImpulse(boolean z) {
        f.b = z;
    }
}

