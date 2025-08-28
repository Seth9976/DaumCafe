package xa;

public interface a {
    void onEditClick(int arg1);

    static void onEditClick$default(a a0, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onEditClick");
        }
        if((v1 & 1) != 0) {
            v = 0;
        }
        a0.onEditClick(v);
    }
}

