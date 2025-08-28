package androidx.databinding;

public abstract class c extends a {
    public c() {
        super();
    }

    public c(o[] arr_o) {
        super();
        if(arr_o != null && arr_o.length != 0) {
            b b0 = new b(this);
            for(int v = 0; v < arr_o.length; ++v) {
                arr_o[v].addOnPropertyChangedCallback(b0);
            }
        }
    }
}

