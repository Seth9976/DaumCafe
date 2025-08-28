package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class c implements J1 {
    protected int memoizedHashCode;

    public c() {
        super();
        this.memoizedHashCode = 0;
    }

    public static void a(List list0, Iterable iterable0) {
        iterable0.getClass();
        if(iterable0 instanceof r1) {
            List list1 = ((r1)iterable0).getUnderlyingElements();
            int v = list0.size();
            for(Object object0: list1) {
                if(object0 == null) {
                    String s = "Element at index " + (((r1)list0).size() - v) + " is null.";
                    for(int v1 = ((r1)list0).size() - 1; v1 >= v; --v1) {
                        ((r1)list0).remove(v1);
                    }
                    throw new NullPointerException(s);
                }
                if(object0 instanceof ByteString) {
                    ByteString byteString0 = (ByteString)object0;
                    ((r1)list0).d();
                }
                else if(object0 instanceof byte[]) {
                    ByteString.copyFrom(((byte[])object0));
                    ((r1)list0).d();
                }
                else {
                    ((r1)list0).add(((String)object0));
                }
            }
            return;
        }
        if(iterable0 instanceof W1) {
            list0.addAll(((Collection)iterable0));
            return;
        }
        if(list0 instanceof ArrayList && iterable0 instanceof Collection) {
            ((ArrayList)list0).ensureCapacity(((Collection)iterable0).size() + list0.size());
        }
        int v2 = list0.size();
        for(Object object1: iterable0) {
            if(object1 == null) {
                String s1 = "Element at index " + (list0.size() - v2) + " is null.";
                for(int v3 = list0.size() - 1; v3 >= v2; --v3) {
                    list0.remove(v3);
                }
                throw new NullPointerException(s1);
            }
            list0.add(object1);
        }
    }

    public int b() {
        throw new UnsupportedOperationException();
    }

    public int c(f2 f20) {
        int v = this.b();
        if(v == -1) {
            v = f20.getSerializedSize(this);
            this.e(v);
        }
        return v;
    }

    public final String d(String s) {
        return "Serializing " + this.getClass().getName() + " to a " + s + " threw an IOException (should never happen).";
    }

    public void e(int v) {
        throw new UnsupportedOperationException();
    }

    @Override  // androidx.glance.appwidget.protobuf.J1
    public abstract J1 getDefaultInstanceForType();

    @Override  // androidx.glance.appwidget.protobuf.J1
    public abstract V1 getParserForType();

    @Override  // androidx.glance.appwidget.protobuf.J1
    public abstract int getSerializedSize();

    @Override  // androidx.glance.appwidget.protobuf.J1
    public abstract boolean isInitialized();

    @Override  // androidx.glance.appwidget.protobuf.J1
    public abstract I1 newBuilderForType();

    @Override  // androidx.glance.appwidget.protobuf.J1
    public abstract I1 toBuilder();

    @Override  // androidx.glance.appwidget.protobuf.J1
    public byte[] toByteArray() {
        try {
            byte[] arr_b = new byte[this.getSerializedSize()];
            J j0 = J.newInstance(arr_b);
            this.writeTo(j0);
            j0.checkNoSpaceLeft();
            return arr_b;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.d("byte array"), iOException0);
        }
    }

    @Override  // androidx.glance.appwidget.protobuf.J1
    public ByteString toByteString() {
        try {
            s s0 = ByteString.newCodedBuilder(this.getSerializedSize());
            this.writeTo(s0.getCodedOutput());
            return s0.build();
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.d("ByteString"), iOException0);
        }
    }

    @Override  // androidx.glance.appwidget.protobuf.J1
    public void writeDelimitedTo(OutputStream outputStream0) {
        int v = this.getSerializedSize();
        J j0 = J.newInstance(outputStream0, (J.computeUInt32SizeNoTag(v) + v <= 0x1000 ? J.computeUInt32SizeNoTag(v) + v : 0x1000));
        j0.writeUInt32NoTag(v);
        this.writeTo(j0);
        j0.flush();
    }

    @Override  // androidx.glance.appwidget.protobuf.J1
    public abstract void writeTo(J arg1);

    @Override  // androidx.glance.appwidget.protobuf.J1
    public void writeTo(OutputStream outputStream0) {
        int v = this.getSerializedSize();
        if(v > 0x1000) {
            v = 0x1000;
        }
        J j0 = J.newInstance(outputStream0, v);
        this.writeTo(j0);
        j0.flush();
    }
}

