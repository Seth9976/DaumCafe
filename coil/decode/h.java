package coil.decode;

import Z7.B;
import coil.size.Scale;
import kotlin.NoWhenBranchMatchedException;

public final class h {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final int calculateInSampleSize(int v, int v1, int v2, int v3, Scale scale0) {
        int v4 = Integer.highestOneBit(v / v2);
        int v5 = Integer.highestOneBit(v1 / v3);
        switch(g.$EnumSwitchMapping$0[scale0.ordinal()]) {
            case 1: {
                return B.coerceAtLeast(Math.min(v4, v5), 1);
            }
            case 2: {
                return B.coerceAtLeast(Math.max(v4, v5), 1);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final double computeSizeMultiplier(double f, double f1, double f2, double f3, Scale scale0) {
        double f4 = f2 / f;
        double f5 = f3 / f1;
        switch(g.$EnumSwitchMapping$0[scale0.ordinal()]) {
            case 1: {
                return Math.max(f4, f5);
            }
            case 2: {
                return Math.min(f4, f5);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final double computeSizeMultiplier(int v, int v1, int v2, int v3, Scale scale0) {
        double f = ((double)v2) / ((double)v);
        double f1 = ((double)v3) / ((double)v1);
        switch(g.$EnumSwitchMapping$0[scale0.ordinal()]) {
            case 1: {
                return Math.max(f, f1);
            }
            case 2: {
                return Math.min(f, f1);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final float computeSizeMultiplier(float f, float f1, float f2, float f3, Scale scale0) {
        float f4 = f2 / f;
        float f5 = f3 / f1;
        switch(g.$EnumSwitchMapping$0[scale0.ordinal()]) {
            case 1: {
                return Math.max(f4, f5);
            }
            case 2: {
                return Math.min(f4, f5);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

