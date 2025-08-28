package f9;

public final class b {
    public int a;
    public int b;
    public int c;
    public String d;
    public int[] e;

    public int getIndex() {
        return this.c;
    }

    public int getPopupDrawable() {
        int[] arr_v = this.e;
        int v = this.c;
        if(v == 0) {
            return arr_v[0];
        }
        return v == 6 ? arr_v[2] : arr_v[1];
    }
}

