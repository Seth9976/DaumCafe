package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.util.BitSet;
import net.daum.android.cafe.widget.errorlayout.d;
import v6.b;
import v6.c;

class TypeAdapters.2 extends TypeAdapter {
    public TypeAdapters.2() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public BitSet read(b b0) {
        BitSet bitSet0 = new BitSet();
        b0.beginArray();
        JsonToken jsonToken0 = b0.peek();
        int v = 0;
        while(jsonToken0 != JsonToken.END_ARRAY) {
            boolean z = true;
            switch(l.a[jsonToken0.ordinal()]) {
                case 1: 
                case 2: {
                    int v1 = b0.nextInt();
                    if(v1 == 0) {
                        z = false;
                    }
                    else if(v1 != 1) {
                        StringBuilder stringBuilder0 = d.f(v1, "Invalid bitset value ", ", expected 0 or 1; at path ");
                        stringBuilder0.append(b0.getPreviousPath());
                        throw new JsonSyntaxException(stringBuilder0.toString());
                    }
                    break;
                }
                case 3: {
                    z = b0.nextBoolean();
                    break;
                }
                default: {
                    throw new JsonSyntaxException("Invalid bitset value type: " + jsonToken0 + "; at path " + b0.getPath());
                }
            }
            if(z) {
                bitSet0.set(v);
            }
            ++v;
            jsonToken0 = b0.peek();
        }
        b0.endArray();
        return bitSet0;
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((BitSet)object0));
    }

    public void write(c c0, BitSet bitSet0) {
        c0.beginArray();
        int v = bitSet0.length();
        for(int v1 = 0; v1 < v; ++v1) {
            c0.value(((long)bitSet0.get(v1)));
        }
        c0.endArray();
    }
}

