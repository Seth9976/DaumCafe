package androidx.datastore.preferences.protobuf;

import java.util.ArrayDeque;
import java.util.Arrays;

public final class c2 {
    public final ArrayDeque a;

    public c2() {
        super();
        this.a = new ArrayDeque();
    }

    public final void a(ByteString byteString0) {
        if(byteString0.isBalanced()) {
            int v = Arrays.binarySearch(RopeByteString.minLengthByDepth, byteString0.size());
            if(v < 0) {
                v = -(v + 1) - 1;
            }
            int v1 = RopeByteString.minLength(v + 1);
            ArrayDeque arrayDeque0 = this.a;
            if(!arrayDeque0.isEmpty() && ((ByteString)arrayDeque0.peek()).size() < v1) {
                int v2 = RopeByteString.minLength(v);
                ByteString byteString1;
                for(byteString1 = (ByteString)arrayDeque0.pop(); !arrayDeque0.isEmpty() && ((ByteString)arrayDeque0.peek()).size() < v2; byteString1 = new RopeByteString(((ByteString)arrayDeque0.pop()), byteString1, null)) {
                }
                RopeByteString ropeByteString0;
                for(ropeByteString0 = new RopeByteString(byteString1, byteString0, null); !arrayDeque0.isEmpty(); ropeByteString0 = new RopeByteString(((ByteString)arrayDeque0.pop()), ropeByteString0, null)) {
                    int v3 = Arrays.binarySearch(RopeByteString.minLengthByDepth, ropeByteString0.size());
                    if(v3 < 0) {
                        v3 = -(v3 + 1) - 1;
                    }
                    int v4 = RopeByteString.minLength(v3 + 1);
                    if(((ByteString)arrayDeque0.peek()).size() >= v4) {
                        break;
                    }
                }
                arrayDeque0.push(ropeByteString0);
                return;
            }
            arrayDeque0.push(byteString0);
            return;
        }
        if(!(byteString0 instanceof RopeByteString)) {
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString0.getClass());
        }
        this.a(((RopeByteString)byteString0).left);
        this.a(((RopeByteString)byteString0).right);
    }
}

