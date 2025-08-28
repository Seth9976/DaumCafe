package com.airbnb.lottie.parser.moshi;

import java.io.EOFException;
import okio.ByteString;
import okio.l;
import okio.n;

public final class c extends b {
    public final n g;
    public final l h;
    public int i;
    public long j;
    public int k;
    public String l;
    public static final ByteString m;
    public static final ByteString n;
    public static final ByteString o;

    static {
        c.m = ByteString.encodeUtf8("\'\\");
        c.n = ByteString.encodeUtf8("\"\\");
        c.o = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
        ByteString.encodeUtf8("\n\r");
        ByteString.encodeUtf8("*/");
    }

    public c(n n0) {
        super();
        this.c = new int[0x20];
        this.d = new String[0x20];
        this.e = new int[0x20];
        this.i = 0;
        if(n0 == null) {
            throw new NullPointerException("source == null");
        }
        this.g = n0;
        this.h = n0.buffer();
        this.a(6);
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public void beginArray() {
        if((this.i == 0 ? this.d() : this.i) != 3) {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + this.peek() + " at path " + this.getPath());
        }
        this.a(1);
        this.e[this.b - 1] = 0;
        this.i = 0;
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public void beginObject() {
        if((this.i == 0 ? this.d() : this.i) != 1) {
            throw new JsonDataException("Expected BEGIN_OBJECT but was " + this.peek() + " at path " + this.getPath());
        }
        this.a(3);
        this.i = 0;
    }

    public final void c() {
        this.b("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    @Override
    public void close() {
        this.i = 0;
        this.c[0] = 8;
        this.b = 1;
        this.h.clear();
        this.g.close();
    }

    public final int d() {
        int v19;
        int v8;
        String s1;
        String s;
        int[] arr_v = this.c;
        int v = this.b - 1;
        int v1 = arr_v[v];
        l l0 = this.h;
    alab1:
        switch(v1) {
            case 1: {
                arr_v[v] = 2;
                break;
            }
            case 2: {
                int v4 = this.g(true);
                l0.readByte();
                switch(v4) {
                    case 44: {
                        break alab1;
                    }
                    case 59: {
                        this.c();
                        throw null;
                    }
                    case 93: {
                        this.i = 4;
                        return 4;
                    }
                    default: {
                        this.b("Unterminated array");
                        throw null;
                    }
                }
            }
            case 4: {
                arr_v[v] = 5;
                int v5 = this.g(true);
                l0.readByte();
                switch(v5) {
                    case 58: {
                        break alab1;
                    }
                    case 61: {
                        this.c();
                        throw null;
                    }
                    default: {
                        this.b("Expected \':\'");
                        throw null;
                    }
                }
            }
            case 3: 
            case 5: {
                arr_v[v] = 4;
                if(v1 == 5) {
                    int v2 = this.g(true);
                    l0.readByte();
                    switch(v2) {
                        case 44: {
                            break;
                        }
                        case 59: {
                            this.c();
                            throw null;
                        }
                        case 0x7D: {
                            this.i = 2;
                            return 2;
                        }
                        default: {
                            this.b("Unterminated object");
                            throw null;
                        }
                    }
                }
                int v3 = this.g(true);
                if(v3 != 34) {
                    switch(v3) {
                        case 39: {
                            l0.readByte();
                            this.c();
                            throw null;
                        }
                        case 0x7D: {
                            if(v1 != 5) {
                                l0.readByte();
                                this.i = 2;
                                return 2;
                            }
                            this.b("Expected name");
                            throw null;
                        }
                        default: {
                            this.c();
                            throw null;
                        }
                    }
                }
                l0.readByte();
                this.i = 13;
                return 13;
            }
            case 6: {
                arr_v[v] = 7;
                break;
            }
            case 7: {
                if(this.g(false) == -1) {
                    this.i = 18;
                    return 18;
                }
                this.c();
                throw null;
            label_39:
                if(v1 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                break;
            }
            default: {
                goto label_39;
            }
        }
        int v6 = this.g(true);
        if(v6 != 34) {
            switch(v6) {
                case 39: {
                    this.c();
                    throw null;
                }
                case 44: 
                case 59: {
                    break;
                }
                case 91: {
                    l0.readByte();
                    this.i = 3;
                    return 3;
                }
                case 93: {
                    if(v1 == 1) {
                        l0.readByte();
                        this.i = 4;
                        return 4;
                    }
                    break;
                }
                default: {
                    if(v6 != 0x7B) {
                        int v7 = l0.getByte(0L);
                        n n0 = this.g;
                        switch(v7) {
                            case 70: 
                            case 102: {
                                s = "false";
                                s1 = "FALSE";
                                v8 = 6;
                                break;
                            }
                            case 78: 
                            case 110: {
                                s = "null";
                                s1 = "NULL";
                                v8 = 7;
                                break;
                            }
                            case 84: 
                            case 0x74: {
                                s = "true";
                                s1 = "TRUE";
                                v8 = 5;
                                break;
                            }
                            default: {
                                v8 = 0;
                                goto label_95;
                            }
                        }
                        int v9 = s.length();
                        int v10 = 1;
                        while(v10 < v9) {
                            if(n0.request(((long)(v10 + 1)))) {
                                int v11 = l0.getByte(((long)v10));
                                if(v11 != s.charAt(v10) && v11 != s1.charAt(v10)) {
                                    v8 = 0;
                                    goto label_95;
                                }
                                ++v10;
                                continue;
                            }
                            v8 = 0;
                            goto label_95;
                        }
                        if(n0.request(((long)(v9 + 1))) && this.f(l0.getByte(((long)v9)))) {
                            v8 = 0;
                        }
                        else {
                            l0.skip(((long)v9));
                            this.i = v8;
                        }
                    label_95:
                        if(v8 != 0) {
                            return v8;
                        }
                        long v12 = 0L;
                        int v13 = 1;
                        int v14 = 0;
                        int v15 = 0;
                        boolean z = false;
                    label_102:
                        while(n0.request(((long)(v15 + 1)))) {
                            int v16 = l0.getByte(((long)v15));
                        alab2:
                            switch(v16) {
                                case 43: {
                                    if(v14 != 5) {
                                        v19 = 0;
                                        goto label_157;
                                    }
                                    v14 = 6;
                                    break;
                                }
                                case 45: {
                                    switch(v14) {
                                        case 0: {
                                            v14 = 1;
                                            z = true;
                                            break alab2;
                                        }
                                        case 5: {
                                            v14 = 6;
                                            break alab2;
                                        }
                                        default: {
                                            v19 = 0;
                                            goto label_157;
                                        }
                                    }
                                }
                                case 46: {
                                    if(v14 != 2) {
                                        v19 = 0;
                                        goto label_157;
                                    }
                                    v14 = 3;
                                    break;
                                }
                                case 69: 
                                case 101: {
                                    if(v14 != 2 && v14 != 4) {
                                        v19 = 0;
                                        goto label_157;
                                    }
                                    v14 = 5;
                                    break;
                                }
                                default: {
                                    if(v16 < 0x30 || v16 > 57) {
                                        goto label_122;
                                    }
                                    switch(v14) {
                                        case 0: 
                                        case 1: {
                                            v12 = (long)(-(v16 - 0x30));
                                            v14 = 2;
                                            break;
                                        }
                                        case 2: {
                                            if(v12 == 0L) {
                                                v19 = 0;
                                                goto label_157;
                                            }
                                            long v17 = 10L * v12 - ((long)(v16 - 0x30));
                                            int v18 = Long.compare(v12, -922337203685477580L);
                                            v13 &= (v18 > 0 || v18 == 0 && v17 < v12 ? 1 : 0);
                                            v12 = v17;
                                            break;
                                        label_122:
                                            if(this.f(v16)) {
                                                v19 = 0;
                                                goto label_157;
                                            }
                                            break label_102;
                                        }
                                        default: {
                                            if(v14 == 3) {
                                                v14 = 4;
                                            }
                                            else if(v14 == 5 || v14 == 6) {
                                                v14 = 7;
                                            }
                                        }
                                    }
                                }
                            }
                            ++v15;
                        }
                        if(v14 == 2 && v13 != 0 && (v12 != 0x8000000000000000L || z) && (v12 != 0L || !z)) {
                            if(!z) {
                                v12 = -v12;
                            }
                            this.j = v12;
                            l0.skip(((long)v15));
                            this.i = 16;
                            v19 = 16;
                        }
                        else if(v14 != 2 && v14 != 4 && v14 != 7) {
                            v19 = 0;
                        }
                        else {
                            this.k = v15;
                            this.i = 17;
                            v19 = 17;
                        }
                    label_157:
                        if(v19 != 0) {
                            return v19;
                        }
                        if(!this.f(l0.getByte(0L))) {
                            this.b("Expected value");
                            throw null;
                        }
                        this.c();
                        throw null;
                    }
                    l0.readByte();
                    this.i = 1;
                    return 1;
                }
            }
            if(v1 == 1 || v1 == 2) {
                this.c();
                throw null;
            }
            this.b("Unexpected value");
            throw null;
        }
        l0.readByte();
        this.i = 9;
        return 9;
    }

    public final int e(String s, a a0) {
        for(int v = 0; v < a0.a.length; ++v) {
            if(s.equals(a0.a[v])) {
                this.i = 0;
                this.d[this.b - 1] = s;
                return v;
            }
        }
        return -1;
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public void endArray() {
        if((this.i == 0 ? this.d() : this.i) != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + this.peek() + " at path " + this.getPath());
        }
        int v = this.b;
        this.b = v - 1;
        ++this.e[v - 2];
        this.i = 0;
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public void endObject() {
        if((this.i == 0 ? this.d() : this.i) != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + this.peek() + " at path " + this.getPath());
        }
        int v = this.b;
        this.b = v - 1;
        this.d[v - 1] = null;
        ++this.e[v - 2];
        this.i = 0;
    }

    public final boolean f(int v) {
        switch(v) {
            case 35: 
            case 0x2F: 
            case 59: 
            case 61: 
            case 92: {
                this.c();
                throw null;
            }
            case 9: 
            case 10: 
            case 12: 
            case 13: 
            case 0x20: 
            case 44: 
            case 58: 
            case 91: 
            case 93: 
            case 0x7B: 
            case 0x7D: {
                return false;
            }
            default: {
                return true;
            }
        }
    }

    public final int g(boolean z) {
        for(int v = 0; true; ++v) {
            n n0 = this.g;
            if(!n0.request(((long)(v + 1)))) {
                break;
            }
            l l0 = this.h;
            int v1 = l0.getByte(((long)v));
            if(v1 != 9 && v1 != 10 && v1 != 13 && v1 != 0x20) {
                l0.skip(((long)v));
                if(v1 == 0x2F) {
                    if(!n0.request(2L)) {
                        return 0x2F;
                    }
                    this.c();
                    throw null;
                }
                if(v1 != 35) {
                    return v1;
                }
                this.c();
                throw null;
            }
        }
        if(z) {
            throw new EOFException("End of input");
        }
        return -1;
    }

    public final String h(ByteString byteString0) {
        StringBuilder stringBuilder0 = null;
        long v;
        while((v = this.g.indexOfElement(byteString0)) != -1L) {
            l l0 = this.h;
            if(l0.getByte(v) == 92) {
                if(stringBuilder0 == null) {
                    stringBuilder0 = new StringBuilder();
                }
                stringBuilder0.append(l0.readUtf8(v));
                l0.readByte();
                stringBuilder0.append(this.j());
                continue;
            }
            if(stringBuilder0 == null) {
                String s = l0.readUtf8(v);
                l0.readByte();
                return s;
            }
            stringBuilder0.append(l0.readUtf8(v));
            l0.readByte();
            return stringBuilder0.toString();
        }
        this.b("Unterminated string");
        throw null;
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public boolean hasNext() {
        int v = this.i == 0 ? this.d() : this.i;
        return v != 2 && v != 4 && v != 18;
    }

    public final String i() {
        long v = this.g.indexOfElement(c.o);
        return Long.compare(v, -1L) == 0 ? this.h.readUtf8() : this.h.readUtf8(v);
    }

    public final char j() {
        int v3;
        n n0 = this.g;
        if(n0.request(1L)) {
            l l0 = this.h;
            int v = l0.readByte();
            switch(v) {
                case 10: 
                case 34: 
                case 39: 
                case 0x2F: 
                case 92: {
                    return (char)v;
                }
                case 98: {
                    return '\b';
                }
                case 102: {
                    return '\f';
                }
                case 110: {
                    return '\n';
                }
                case 0x72: {
                    return '\r';
                }
                case 0x74: {
                    return '\t';
                }
                case 0x75: {
                    if(!n0.request(4L)) {
                        throw new EOFException("Unterminated escape sequence at path " + this.getPath());
                    }
                    char c = '\u0000';
                    for(int v1 = 0; v1 < 4; ++v1) {
                        int v2 = l0.getByte(((long)v1));
                        if(v2 >= 0x30 && v2 <= 57) {
                            v3 = v2 - 0x30;
                        }
                        else if(v2 < 97 || v2 > 102) {
                            if(v2 < 65 || v2 > 70) {
                                this.b("\\u" + l0.readUtf8(4L));
                                throw null;
                            }
                            v3 = v2 - 55;
                        }
                        else {
                            v3 = v2 - 87;
                        }
                        c = (char)(v3 + ((char)(c << 4)));
                    }
                    l0.skip(4L);
                    return c;
                }
                default: {
                    this.b("Invalid escape sequence: \\" + ((char)v));
                    throw null;
                }
            }
        }
        this.b("Unterminated escape sequence");
        throw null;
    }

    public final void k(ByteString byteString0) {
        long v;
        while((v = this.g.indexOfElement(byteString0)) != -1L) {
            l l0 = this.h;
            if(l0.getByte(v) == 92) {
                l0.skip(v + 1L);
                this.j();
                continue;
            }
            l0.skip(v + 1L);
            return;
        }
        this.b("Unterminated string");
        throw null;
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public boolean nextBoolean() {
        switch((this.i == 0 ? this.d() : this.i)) {
            case 5: {
                this.i = 0;
                int v = this.b - 1;
                ++this.e[v];
                return true;
            }
            case 6: {
                this.i = 0;
                int v1 = this.b - 1;
                ++this.e[v1];
                return false;
            }
            default: {
                throw new JsonDataException("Expected a boolean but was " + this.peek() + " at path " + this.getPath());
            }
        }
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public double nextDouble() {
        double f;
    alab1:
        switch(this.i) {
            case 0: {
                switch(this.d()) {
                    case 8: {
                        goto label_13;
                    }
                    case 9: {
                        goto label_11;
                    }
                    case 10: {
                        goto label_15;
                    }
                    case 11: {
                        break alab1;
                    }
                    case 16: {
                        goto label_4;
                    }
                    case 17: {
                        goto label_9;
                    }
                    default: {
                        throw new JsonDataException("Expected a double but was " + this.peek() + " at path " + this.getPath());
                    }
                }
            }
            case 8: {
                this.l = this.h(c.m);
                break;
            }
            case 9: {
                this.l = this.h(c.n);
                break;
            }
            case 10: {
                this.l = this.i();
                break;
            }
            case 11: {
                break;
            }
            case 16: {
            label_4:
                this.i = 0;
                int v = this.b - 1;
                ++this.e[v];
                return (double)this.j;
            label_9:
                this.l = this.h.readUtf8(((long)this.k));
                break;
            label_11:
                this.l = this.h(c.n);
                break;
            label_13:
                this.l = this.h(c.m);
                break;
            label_15:
                this.l = this.i();
                break;
            }
            case 17: {
                this.l = this.h.readUtf8(((long)this.k));
                break;
            }
            default: {
                throw new JsonDataException("Expected a double but was " + this.peek() + " at path " + this.getPath());
            }
        }
        try {
            this.i = 11;
            f = Double.parseDouble(this.l);
        }
        catch(NumberFormatException unused_ex) {
            throw new JsonDataException("Expected a double but was " + this.l + " at path " + this.getPath());
        }
        if(Double.isNaN(f) || Double.isInfinite(f)) {
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + f + " at path " + this.getPath());
        }
        this.l = null;
        this.i = 0;
        int v1 = this.b - 1;
        ++this.e[v1];
        return f;
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public int nextInt() {
        double f;
        int v = this.i == 0 ? this.d() : this.i;
        switch(v) {
            case 8: 
            case 9: {
                String s = v == 9 ? this.h(c.n) : this.h(c.m);
                try {
                    this.l = s;
                    int v1 = Integer.parseInt(s);
                    this.i = 0;
                    int v2 = this.b - 1;
                    ++this.e[v2];
                    return v1;
                }
                catch(NumberFormatException unused_ex) {
                    break;
                }
            }
            case 11: {
                break;
            }
            case 16: {
                int v3 = (int)this.j;
                if(this.j != ((long)v3)) {
                    throw new JsonDataException("Expected an int but was " + this.j + " at path " + this.getPath());
                }
                this.i = 0;
                int v4 = this.b - 1;
                ++this.e[v4];
                return v3;
            }
            case 17: {
                this.l = this.h.readUtf8(((long)this.k));
                break;
            }
            default: {
                throw new JsonDataException("Expected an int but was " + this.peek() + " at path " + this.getPath());
            }
        }
        try {
            this.i = 11;
            f = Double.parseDouble(this.l);
        }
        catch(NumberFormatException unused_ex) {
            throw new JsonDataException("Expected an int but was " + this.l + " at path " + this.getPath());
        }
        if(((double)(((int)f))) != f) {
            throw new JsonDataException("Expected an int but was " + this.l + " at path " + this.getPath());
        }
        this.l = null;
        this.i = 0;
        int v5 = this.b - 1;
        ++this.e[v5];
        return (int)f;
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public String nextName() {
        String s;
    alab1:
        switch(this.i) {
            case 0: {
                switch(this.d()) {
                    case 12: {
                        s = this.h(c.m);
                        break alab1;
                    }
                    case 13: {
                        s = this.h(c.n);
                        break alab1;
                    }
                    case 14: {
                        s = this.i();
                        break alab1;
                    }
                    case 15: {
                        s = this.l;
                        break alab1;
                    }
                    default: {
                        throw new JsonDataException("Expected a name but was " + this.peek() + " at path " + this.getPath());
                    }
                }
            }
            case 12: {
                s = this.h(c.m);
                break;
            }
            case 13: {
                s = this.h(c.n);
                break;
            }
            case 14: {
                s = this.i();
                break;
            }
            case 15: {
                s = this.l;
                break;
            }
            default: {
                throw new JsonDataException("Expected a name but was " + this.peek() + " at path " + this.getPath());
            }
        }
        this.i = 0;
        this.d[this.b - 1] = s;
        return s;
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public String nextString() {
        String s;
    alab1:
        switch(this.i) {
            case 0: {
                switch(this.d()) {
                    case 8: {
                        s = this.h(c.m);
                        break alab1;
                    }
                    case 9: {
                        s = this.h(c.n);
                        break alab1;
                    }
                    case 10: {
                        s = this.i();
                        break alab1;
                    }
                    case 11: {
                        s = this.l;
                        this.l = null;
                        break alab1;
                    }
                    case 16: {
                        s = Long.toString(this.j);
                        break alab1;
                    }
                    case 17: {
                        s = this.h.readUtf8(((long)this.k));
                        break alab1;
                    }
                    default: {
                        throw new JsonDataException("Expected a string but was " + this.peek() + " at path " + this.getPath());
                    }
                }
            }
            case 8: {
                s = this.h(c.m);
                break;
            }
            case 9: {
                s = this.h(c.n);
                break;
            }
            case 10: {
                s = this.i();
                break;
            }
            case 11: {
                s = this.l;
                this.l = null;
                break;
            }
            case 16: {
                s = Long.toString(this.j);
                break;
            }
            case 17: {
                s = this.h.readUtf8(((long)this.k));
                break;
            }
            default: {
                throw new JsonDataException("Expected a string but was " + this.peek() + " at path " + this.getPath());
            }
        }
        this.i = 0;
        int v = this.b - 1;
        ++this.e[v];
        return s;
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public JsonReader.Token peek() {
        switch((this.i == 0 ? this.d() : this.i)) {
            case 1: {
                return JsonReader.Token.BEGIN_OBJECT;
            }
            case 2: {
                return JsonReader.Token.END_OBJECT;
            }
            case 3: {
                return JsonReader.Token.BEGIN_ARRAY;
            }
            case 4: {
                return JsonReader.Token.END_ARRAY;
            }
            case 5: 
            case 6: {
                return JsonReader.Token.BOOLEAN;
            }
            case 7: {
                return JsonReader.Token.NULL;
            }
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                return JsonReader.Token.STRING;
            }
            case 12: 
            case 13: 
            case 14: 
            case 15: {
                return JsonReader.Token.NAME;
            }
            case 16: 
            case 17: {
                return JsonReader.Token.NUMBER;
            }
            case 18: {
                return JsonReader.Token.END_DOCUMENT;
            }
            default: {
                throw new AssertionError();
            }
        }
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public int selectName(a a0) {
        int v = this.i == 0 ? this.d() : this.i;
        if(v >= 12 && v <= 15) {
            if(v == 15) {
                return this.e(this.l, a0);
            }
            int v1 = this.g.select(a0.b);
            if(v1 != -1) {
                this.i = 0;
                this.d[this.b - 1] = a0.a[v1];
                return v1;
            }
            String s = this.d[this.b - 1];
            String s1 = this.nextName();
            int v2 = this.e(s1, a0);
            if(v2 == -1) {
                this.i = 15;
                this.l = s1;
                this.d[this.b - 1] = s;
            }
            return v2;
        }
        return -1;
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public void skipName() {
    alab1:
        switch(this.i) {
            case 0: {
                switch(this.d()) {
                    case 12: {
                        this.k(c.m);
                        break alab1;
                    }
                    case 13: {
                        this.k(c.n);
                        break alab1;
                    }
                    case 14: {
                        goto label_8;
                    }
                    case 15: {
                        break alab1;
                    }
                    default: {
                        throw new JsonDataException("Expected a name but was " + this.peek() + " at path " + this.getPath());
                    }
                }
            }
            case 12: {
                this.k(c.m);
                break;
            }
            case 13: {
                this.k(c.n);
                break;
            }
            case 14: {
            label_8:
                long v = this.g.indexOfElement(c.o);
                l l0 = this.h;
                if(Long.compare(v, -1L) == 0) {
                    v = l0.size();
                }
                l0.skip(v);
                break;
            }
            case 15: {
                break;
            }
            default: {
                throw new JsonDataException("Expected a name but was " + this.peek() + " at path " + this.getPath());
            }
        }
        this.i = 0;
        this.d[this.b - 1] = "null";
    }

    @Override  // com.airbnb.lottie.parser.moshi.b
    public void skipValue() {
        int v = 0;
        while(true) {
            int v1 = this.i;
        alab1:
            switch(v1) {
                case 0: {
                    v1 = this.d();
                    switch(v1) {
                        case 1: {
                            this.a(3);
                            ++v;
                            goto label_43;
                        }
                        case 2: {
                            break alab1;
                        }
                        case 3: {
                            this.a(1);
                            ++v;
                            goto label_43;
                        }
                        case 4: {
                            goto label_35;
                        }
                        default: {
                        label_6:
                            l l0 = this.h;
                            switch(v1) {
                                case 8: 
                                case 12: {
                                    this.k(c.m);
                                    break;
                                }
                                case 9: 
                                case 13: {
                                    this.k(c.n);
                                    break;
                                }
                                case 10: 
                                case 14: {
                                    long v2 = this.g.indexOfElement(c.o);
                                    if(v2 == -1L) {
                                        v2 = l0.size();
                                    }
                                    l0.skip(v2);
                                    break;
                                }
                                case 17: {
                                    l0.skip(((long)this.k));
                                    break;
                                }
                                case 18: {
                                    throw new JsonDataException("Expected a value but was " + this.peek() + " at path " + this.getPath());
                                }
                            }
                            goto label_43;
                        }
                    }
                }
                case 1: {
                    this.a(3);
                    ++v;
                    goto label_43;
                }
                case 2: {
                    break;
                }
                case 3: {
                    this.a(1);
                    ++v;
                    goto label_43;
                }
                case 4: {
                label_35:
                    --v;
                    if(v < 0) {
                        throw new JsonDataException("Expected a value but was " + this.peek() + " at path " + this.getPath());
                    }
                    --this.b;
                    goto label_43;
                }
                default: {
                    goto label_6;
                }
            }
            --v;
            if(v < 0) {
                break;
            }
            --this.b;
        label_43:
            this.i = 0;
            if(v == 0) {
                int v3 = this.b - 1;
                ++this.e[v3];
                this.d[v3] = "null";
                return;
            }
        }
        throw new JsonDataException("Expected a value but was " + this.peek() + " at path " + this.getPath());
    }

    @Override
    public String toString() {
        return "JsonReader(" + this.g + ")";
    }
}

