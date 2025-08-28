package j0;

public final class j implements i {
    public final Object[] a;
    public int b;

    public j() {
        super();
        this.a = new Object[0x100];
    }

    @Override  // j0.i
    public Object acquire() {
        int v = this.b;
        if(v > 0) {
            Object object0 = this.a[v - 1];
            this.a[v - 1] = null;
            this.b = v - 1;
            return object0;
        }
        return null;
    }

    @Override  // j0.i
    public boolean release(Object object0) {
        int v = this.b;
        Object[] arr_object = this.a;
        if(v < arr_object.length) {
            arr_object[v] = object0;
            this.b = v + 1;
            return true;
        }
        return false;
    }

    @Override  // j0.i
    public void releaseAll(Object[] arr_object, int v) {
        if(v > arr_object.length) {
            v = arr_object.length;
        }
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = arr_object[v1];
            int v2 = this.b;
            Object[] arr_object1 = this.a;
            if(v2 < arr_object1.length) {
                arr_object1[v2] = object0;
                this.b = v2 + 1;
            }
        }
    }
}

