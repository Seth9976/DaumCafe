package androidx.datastore.preferences.protobuf;

import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

final class RopeByteString extends ByteString {
    private final ByteString left;
    private final int leftLength;
    static final int[] minLengthByDepth = null;
    private final ByteString right;
    private static final long serialVersionUID = 1L;
    private final int totalLength;
    private final int treeDepth;

    static {
        RopeByteString.minLengthByDepth = new int[]{1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 0x90, 0xE9, 377, 610, 987, 0x63D, 0xA18, 0x1055, 6765, 10946, 0x452F, 0x6FF1, 0xB520, 75025, 0x1DA31, 0x2FF42, 0x4D973, 0x7D8B5, 832040, 0x148ADD, 0x213D05, 0x35C7E2, 0x5704E7, 0x8CCCC9, 0xE3D1B0, 0x1709E79, 0x2547029, 0x3C50EA2, 102334155, 165580141, 0xFF80C38, 0x19D699A5, 701408733, 1134903170, 0x6D73E55F, 0x7FFFFFFF};
    }

    private RopeByteString(ByteString byteString0, ByteString byteString1) {
        super();
        this.left = byteString0;
        this.right = byteString1;
        int v = byteString0.size();
        this.leftLength = v;
        this.totalLength = byteString1.size() + v;
        this.treeDepth = Math.max(byteString0.getTreeDepth(), byteString1.getTreeDepth()) + 1;
    }

    public RopeByteString(ByteString byteString0, ByteString byteString1, b2 b20) {
        this(byteString0, byteString1);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(this.toByteArray()).asReadOnlyBuffer();
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public List asReadOnlyByteBufferList() {
        List list0 = new ArrayList();
        d2 d20 = new d2(this);
        while(d20.hasNext()) {
            ((ArrayList)list0).add(d20.next().asReadOnlyByteBuffer());
        }
        return list0;
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public byte byteAt(int v) {
        ByteString.checkIndex(v, this.totalLength);
        return this.internalByteAt(v);
    }

    public static ByteString concatenate(ByteString byteString0, ByteString byteString1) {
        if(byteString1.size() == 0) {
            return byteString0;
        }
        if(byteString0.size() == 0) {
            return byteString1;
        }
        int v = byteString1.size() + byteString0.size();
        if(v < 0x80) {
            return RopeByteString.concatenateBytes(byteString0, byteString1);
        }
        if(byteString0 instanceof RopeByteString) {
            if(byteString1.size() + ((RopeByteString)byteString0).right.size() < 0x80) {
                ByteString byteString2 = RopeByteString.concatenateBytes(((RopeByteString)byteString0).right, byteString1);
                return new RopeByteString(((RopeByteString)byteString0).left, byteString2);
            }
            if(((RopeByteString)byteString0).left.getTreeDepth() > ((RopeByteString)byteString0).right.getTreeDepth() && ((RopeByteString)byteString0).getTreeDepth() > byteString1.getTreeDepth()) {
                RopeByteString ropeByteString0 = new RopeByteString(((RopeByteString)byteString0).right, byteString1);
                return new RopeByteString(((RopeByteString)byteString0).left, ropeByteString0);
            }
        }
        if(v >= RopeByteString.minLength(Math.max(byteString0.getTreeDepth(), byteString1.getTreeDepth()) + 1)) {
            return new RopeByteString(byteString0, byteString1);
        }
        c2 c20 = new c2();
        c20.a(byteString0);
        c20.a(byteString1);
        ArrayDeque arrayDeque0 = c20.a;
        ByteString byteString3;
        for(byteString3 = (ByteString)arrayDeque0.pop(); !arrayDeque0.isEmpty(); byteString3 = new RopeByteString(((ByteString)arrayDeque0.pop()), byteString3, null)) {
        }
        return byteString3;
    }

    private static ByteString concatenateBytes(ByteString byteString0, ByteString byteString1) {
        int v = byteString0.size();
        int v1 = byteString1.size();
        byte[] arr_b = new byte[v + v1];
        byteString0.copyTo(arr_b, 0, 0, v);
        byteString1.copyTo(arr_b, 0, v, v1);
        return ByteString.wrap(arr_b);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer0) {
        this.left.copyTo(byteBuffer0);
        this.right.copyTo(byteBuffer0);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public void copyToInternal(byte[] arr_b, int v, int v1, int v2) {
        int v3 = this.leftLength;
        if(v + v2 <= v3) {
            this.left.copyToInternal(arr_b, v, v1, v2);
            return;
        }
        if(v >= v3) {
            this.right.copyToInternal(arr_b, v - v3, v1, v2);
            return;
        }
        int v4 = v3 - v;
        this.left.copyToInternal(arr_b, v, v1, v4);
        this.right.copyToInternal(arr_b, 0, v1 + v4, v2 - v4);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof ByteString)) {
            return false;
        }
        if(this.totalLength != ((ByteString)object0).size()) {
            return false;
        }
        if(this.totalLength == 0) {
            return true;
        }
        int v = this.peekCachedHashCode();
        int v1 = ((ByteString)object0).peekCachedHashCode();
        return v == 0 || v1 == 0 || v == v1 ? this.equalsFragments(((ByteString)object0)) : false;
    }

    private boolean equalsFragments(ByteString byteString0) {
        d2 d20 = new d2(this);
        Object object0 = d20.next();
        LeafByteString byteString$LeafByteString0 = (LeafByteString)object0;
        d2 d21 = new d2(byteString0);
        Object object1 = d21.next();
        LeafByteString byteString$LeafByteString1 = (LeafByteString)object1;
        int v = 0;
        int v1 = 0;
        int v2 = 0;
        while(true) {
            int v3 = byteString$LeafByteString0.size() - v;
            int v4 = byteString$LeafByteString1.size() - v1;
            int v5 = Math.min(v3, v4);
            if(!(v == 0 ? byteString$LeafByteString0.equalsRange(byteString$LeafByteString1, v1, v5) : byteString$LeafByteString1.equalsRange(byteString$LeafByteString0, v, v5))) {
                return false;
            }
            v2 += v5;
            int v6 = this.totalLength;
            if(v2 >= v6) {
                if(v2 != v6) {
                    throw new IllegalStateException();
                }
                return true;
            }
            if(v5 == v3) {
                Object object2 = d20.next();
                byteString$LeafByteString0 = (LeafByteString)object2;
                v = 0;
            }
            else {
                v += v5;
            }
            if(v5 == v4) {
                Object object3 = d21.next();
                byteString$LeafByteString1 = (LeafByteString)object3;
                v1 = 0;
            }
            else {
                v1 += v5;
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public int getTreeDepth() {
        return this.treeDepth;
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public byte internalByteAt(int v) {
        return v >= this.leftLength ? this.right.internalByteAt(v - this.leftLength) : this.left.internalByteAt(v);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public boolean isBalanced() {
        int v = RopeByteString.minLength(this.treeDepth);
        return this.totalLength >= v;
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public boolean isValidUtf8() {
        int v = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        return this.right.partialIsValidUtf8(v, 0, this.right.size()) == 0;
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public r iterator() {
        return new b2(this);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public Iterator iterator() {
        return this.iterator();
    }

    public static int minLength(int v) {
        return v < RopeByteString.minLengthByDepth.length ? RopeByteString.minLengthByDepth[v] : 0x7FFFFFFF;
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public A newCodedInput() {
        return A.b(this.asReadOnlyByteBufferList(), true);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public InputStream newInput() {
        return new e2(this);
    }

    public static RopeByteString newInstanceForTest(ByteString byteString0, ByteString byteString1) {
        return new RopeByteString(byteString0, byteString1);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public int partialHash(int v, int v1, int v2) {
        int v3 = this.leftLength;
        if(v1 + v2 <= v3) {
            return this.left.partialHash(v, v1, v2);
        }
        if(v1 >= v3) {
            return this.right.partialHash(v, v1 - v3, v2);
        }
        int v4 = v3 - v1;
        int v5 = this.left.partialHash(v, v1, v4);
        return this.right.partialHash(v5, 0, v2 - v4);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public int partialIsValidUtf8(int v, int v1, int v2) {
        int v3 = this.leftLength;
        if(v1 + v2 <= v3) {
            return this.left.partialIsValidUtf8(v, v1, v2);
        }
        if(v1 >= v3) {
            return this.right.partialIsValidUtf8(v, v1 - v3, v2);
        }
        int v4 = v3 - v1;
        int v5 = this.left.partialIsValidUtf8(v, v1, v4);
        return this.right.partialIsValidUtf8(v5, 0, v2 - v4);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public ByteString substring(int v, int v1) {
        int v2 = ByteString.checkRange(v, v1, this.totalLength);
        if(v2 == 0) {
            return ByteString.EMPTY;
        }
        if(v2 == this.totalLength) {
            return this;
        }
        int v3 = this.leftLength;
        if(v1 <= v3) {
            return this.left.substring(v, v1);
        }
        return v >= v3 ? this.right.substring(v - v3, v1 - v3) : new RopeByteString(this.left.substring(v), this.right.substring(0, v1 - this.leftLength));
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public String toStringInternal(Charset charset0) {
        return new String(this.toByteArray(), charset0);
    }

    public Object writeReplace() {
        return ByteString.wrap(this.toByteArray());
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public void writeTo(l l0) {
        this.left.writeTo(l0);
        this.right.writeTo(l0);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public void writeTo(OutputStream outputStream0) {
        this.left.writeTo(outputStream0);
        this.right.writeTo(outputStream0);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public void writeToInternal(OutputStream outputStream0, int v, int v1) {
        int v2 = this.leftLength;
        if(v + v1 <= v2) {
            this.left.writeToInternal(outputStream0, v, v1);
            return;
        }
        if(v >= v2) {
            this.right.writeToInternal(outputStream0, v - v2, v1);
            return;
        }
        int v3 = v2 - v;
        this.left.writeToInternal(outputStream0, v, v3);
        this.right.writeToInternal(outputStream0, 0, v1 - v3);
    }

    @Override  // androidx.datastore.preferences.protobuf.ByteString
    public void writeToReverse(l l0) {
        this.right.writeToReverse(l0);
        this.left.writeToReverse(l0);
    }
}

