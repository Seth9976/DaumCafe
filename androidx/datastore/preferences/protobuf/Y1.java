package androidx.datastore.preferences.protobuf;

public final class y1 implements H1 {
    public H1[] a;

    @Override  // androidx.datastore.preferences.protobuf.H1
    public boolean isSupported(Class class0) {
        H1[] arr_h1 = this.a;
        for(int v = 0; v < arr_h1.length; ++v) {
            if(arr_h1[v].isSupported(class0)) {
                return true;
            }
        }
        return false;
    }

    @Override  // androidx.datastore.preferences.protobuf.H1
    public G1 messageInfoFor(Class class0) {
        H1[] arr_h1 = this.a;
        for(int v = 0; v < arr_h1.length; ++v) {
            H1 h10 = arr_h1[v];
            if(h10.isSupported(class0)) {
                return h10.messageInfoFor(class0);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: " + class0.getName());
    }
}

