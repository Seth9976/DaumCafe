package androidx.recyclerview.widget;

import android.util.SparseIntArray;

public abstract class c0 {
    private boolean mCacheSpanGroupIndices;
    private boolean mCacheSpanIndices;
    final SparseIntArray mSpanGroupIndexCache;
    final SparseIntArray mSpanIndexCache;

    public c0() {
        super();
        this.mSpanIndexCache = new SparseIntArray();
        this.mSpanGroupIndexCache = new SparseIntArray();
        this.mCacheSpanIndices = false;
        this.mCacheSpanGroupIndices = false;
    }

    public static int findFirstKeyLessThan(SparseIntArray sparseIntArray0, int v) {
        int v1 = sparseIntArray0.size() - 1;
        int v2 = 0;
        while(v2 <= v1) {
            int v3 = v2 + v1 >>> 1;
            if(sparseIntArray0.keyAt(v3) < v) {
                v2 = v3 + 1;
            }
            else {
                v1 = v3 - 1;
            }
        }
        return v2 - 1 < 0 || v2 - 1 >= sparseIntArray0.size() ? -1 : sparseIntArray0.keyAt(v2 - 1);
    }

    public int getCachedSpanGroupIndex(int v, int v1) {
        if(!this.mCacheSpanGroupIndices) {
            return this.getSpanGroupIndex(v, v1);
        }
        int v2 = this.mSpanGroupIndexCache.get(v, -1);
        if(v2 != -1) {
            return v2;
        }
        int v3 = this.getSpanGroupIndex(v, v1);
        this.mSpanGroupIndexCache.put(v, v3);
        return v3;
    }

    public int getCachedSpanIndex(int v, int v1) {
        if(!this.mCacheSpanIndices) {
            return this.getSpanIndex(v, v1);
        }
        int v2 = this.mSpanIndexCache.get(v, -1);
        if(v2 != -1) {
            return v2;
        }
        int v3 = this.getSpanIndex(v, v1);
        this.mSpanIndexCache.put(v, v3);
        return v3;
    }

    public int getSpanGroupIndex(int v, int v1) {
        int v6;
        int v4;
        int v3;
        if(this.mCacheSpanGroupIndices) {
            int v2 = c0.findFirstKeyLessThan(this.mSpanGroupIndexCache, v);
            if(v2 == -1) {
                v6 = 0;
                v3 = 0;
                v4 = 0;
            }
            else {
                v3 = this.mSpanGroupIndexCache.get(v2);
                v4 = v2 + 1;
                int v5 = this.getCachedSpanIndex(v2, v1);
                v6 = this.getSpanSize(v2) + v5;
                if(v6 == v1) {
                    ++v3;
                    v6 = 0;
                }
            }
        }
        else {
            v6 = 0;
            v3 = 0;
            v4 = 0;
        }
        int v7 = this.getSpanSize(v);
        while(v4 < v) {
            int v8 = this.getSpanSize(v4);
            v6 += v8;
            if(v6 == v1) {
                ++v3;
                v6 = 0;
            }
            else if(v6 > v1) {
                ++v3;
                v6 = v8;
            }
            ++v4;
        }
        return v6 + v7 <= v1 ? v3 : v3 + 1;
    }

    public int getSpanIndex(int v, int v1) {
        int v5;
        int v3;
        int v2 = this.getSpanSize(v);
        if(v2 == v1) {
            return 0;
        }
        if(this.mCacheSpanIndices) {
            v3 = c0.findFirstKeyLessThan(this.mSpanIndexCache, v);
            if(v3 >= 0) {
                int v4 = this.mSpanIndexCache.get(v3);
                v5 = this.getSpanSize(v3) + v4;
                ++v3;
            }
            else {
                v3 = 0;
                v5 = 0;
            }
        }
        else {
            v3 = 0;
            v5 = 0;
        }
        while(v3 < v) {
            int v6 = this.getSpanSize(v3);
            v5 += v6;
            if(v5 == v1) {
                v5 = 0;
            }
            else if(v5 > v1) {
                v5 = v6;
            }
            ++v3;
        }
        return v2 + v5 > v1 ? 0 : v5;
    }

    public abstract int getSpanSize(int arg1);

    public void invalidateSpanGroupIndexCache() {
        this.mSpanGroupIndexCache.clear();
    }

    public void invalidateSpanIndexCache() {
        this.mSpanIndexCache.clear();
    }

    public boolean isSpanGroupIndexCacheEnabled() {
        return this.mCacheSpanGroupIndices;
    }

    public boolean isSpanIndexCacheEnabled() {
        return this.mCacheSpanIndices;
    }

    public void setSpanGroupIndexCacheEnabled(boolean z) {
        if(!z) {
            this.mSpanGroupIndexCache.clear();
        }
        this.mCacheSpanGroupIndices = z;
    }

    public void setSpanIndexCacheEnabled(boolean z) {
        if(!z) {
            this.mSpanGroupIndexCache.clear();
        }
        this.mCacheSpanIndices = z;
    }
}

