package R5;

public final class a implements d {
    public final int a;
    public final d[] b;
    public final b c;

    public a(int v, d[] arr_d) {
        super();
        this.a = v;
        this.b = arr_d;
        this.c = new b(v);
    }

    @Override  // R5.d
    public StackTraceElement[] getTrimmedStackTrace(StackTraceElement[] arr_stackTraceElement) {
        int v = this.a;
        if(arr_stackTraceElement.length <= v) {
            return arr_stackTraceElement;
        }
        d[] arr_d = this.b;
        StackTraceElement[] arr_stackTraceElement1 = arr_stackTraceElement;
        for(int v1 = 0; v1 < arr_d.length; ++v1) {
            d d0 = arr_d[v1];
            if(arr_stackTraceElement1.length <= v) {
                break;
            }
            arr_stackTraceElement1 = d0.getTrimmedStackTrace(arr_stackTraceElement);
        }
        return arr_stackTraceElement1.length <= v ? arr_stackTraceElement1 : this.c.getTrimmedStackTrace(arr_stackTraceElement1);
    }
}

