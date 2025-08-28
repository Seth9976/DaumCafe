package P7;

public abstract class d {
    public static final int getProgressionLastElement(int v, int v1, int v2) {
        if(v2 > 0) {
            if(v >= v1) {
                return v1;
            }
            int v3 = v1 % v2;
            if(v3 < 0) {
                v3 += v2;
            }
            int v4 = v % v2;
            if(v4 < 0) {
                v4 += v2;
            }
            int v5 = (v3 - v4) % v2;
            if(v5 < 0) {
                v5 += v2;
            }
            return v1 - v5;
        }
        if(v2 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if(v > v1) {
            int v6 = v % -v2;
            if(v6 < 0) {
                v6 -= v2;
            }
            int v7 = v1 % -v2;
            if(v7 < 0) {
                v7 -= v2;
            }
            int v8 = (v6 - v7) % -v2;
            if(v8 < 0) {
                v8 -= v2;
            }
            return v1 + v8;
        }
        return v1;
    }

    public static final long getProgressionLastElement(long v, long v1, long v2) {
        int v3 = Long.compare(v2, 0L);
        if(v3 > 0) {
            if(v >= v1) {
                return v1;
            }
            long v4 = v1 % v2;
            if(v4 < 0L) {
                v4 += v2;
            }
            long v5 = v % v2;
            if(v5 < 0L) {
                v5 += v2;
            }
            long v6 = (v4 - v5) % v2;
            if(v6 < 0L) {
                v6 += v2;
            }
            return v1 - v6;
        }
        if(v3 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if(v > v1) {
            long v7 = v % -v2;
            if(v7 < 0L) {
                v7 -= v2;
            }
            long v8 = v1 % -v2;
            if(v8 < 0L) {
                v8 -= v2;
            }
            long v9 = (v7 - v8) % -v2;
            if(v9 < 0L) {
                v9 -= v2;
            }
            return v1 + v9;
        }
        return v1;
    }
}

