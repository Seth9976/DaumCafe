package androidx.compose.ui.platform;

public interface n {
    long calculateRecommendedTimeoutMillis(long arg1, boolean arg2, boolean arg3, boolean arg4);

    static long calculateRecommendedTimeoutMillis$default(n n0, long v, boolean z, boolean z1, boolean z2, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: calculateRecommendedTimeoutMillis");
        }
        boolean z3 = (v1 & 2) == 0 ? z : false;
        boolean z4 = (v1 & 4) == 0 ? z1 : false;
        return (v1 & 8) == 0 ? ((p)n0).calculateRecommendedTimeoutMillis(v, z3, z4, z2) : ((p)n0).calculateRecommendedTimeoutMillis(v, z3, z4, false);
    }
}

