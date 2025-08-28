package Q3;

public final class i implements j0 {
    public final j0[] b;

    public i(j0[] arr_j0) {
        super();
        this.b = arr_j0;
    }

    @Override  // Q3.j0
    public boolean continueLoading(long v) {
        boolean z = false;
        do {
            long v1 = this.getNextLoadPositionUs();
            if(v1 == 0x8000000000000000L) {
                break;
            }
            j0[] arr_j0 = this.b;
            boolean z1 = false;
            for(int v2 = 0; v2 < arr_j0.length; ++v2) {
                j0 j00 = arr_j0[v2];
                long v3 = j00.getNextLoadPositionUs();
                if(v3 == v1 || v3 != 0x8000000000000000L && v3 <= v) {
                    z1 |= j00.continueLoading(v);
                }
            }
            z |= z1;
        }
        while(z1);
        return z;
    }

    @Override  // Q3.j0
    public final long getBufferedPositionUs() {
        j0[] arr_j0 = this.b;
        long v1 = 0x7FFFFFFFFFFFFFFFL;
        for(int v = 0; v < arr_j0.length; ++v) {
            long v2 = arr_j0[v].getBufferedPositionUs();
            if(v2 != 0x8000000000000000L) {
                v1 = Math.min(v1, v2);
            }
        }
        return v1 == 0x7FFFFFFFFFFFFFFFL ? 0x8000000000000000L : v1;
    }

    @Override  // Q3.j0
    public final long getNextLoadPositionUs() {
        j0[] arr_j0 = this.b;
        long v1 = 0x7FFFFFFFFFFFFFFFL;
        for(int v = 0; v < arr_j0.length; ++v) {
            long v2 = arr_j0[v].getNextLoadPositionUs();
            if(v2 != 0x8000000000000000L) {
                v1 = Math.min(v1, v2);
            }
        }
        return v1 == 0x7FFFFFFFFFFFFFFFL ? 0x8000000000000000L : v1;
    }

    @Override  // Q3.j0
    public boolean isLoading() {
        j0[] arr_j0 = this.b;
        for(int v = 0; v < arr_j0.length; ++v) {
            if(arr_j0[v].isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override  // Q3.j0
    public final void reevaluateBuffer(long v) {
        j0[] arr_j0 = this.b;
        for(int v1 = 0; v1 < arr_j0.length; ++v1) {
            arr_j0[v1].reevaluateBuffer(v);
        }
    }
}

