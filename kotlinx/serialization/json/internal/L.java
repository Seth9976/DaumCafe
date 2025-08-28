package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.A;

public class l {
    public boolean a;
    public final u writer;

    public l(u u0) {
        A.checkNotNullParameter(u0, "writer");
        super();
        this.writer = u0;
        this.a = true;
    }

    public final boolean getWritingFirst() {
        return this.a;
    }

    public void indent() {
        this.a = true;
    }

    public void nextItem() {
        this.a = false;
    }

    public void nextItemIfNotFirst() {
        this.a = false;
    }

    public void print(byte b) {
        ((H)this.writer).writeLong(((long)b));
    }

    public final void print(char c) {
        ((H)this.writer).writeChar(c);
    }

    public void print(double f) {
        ((H)this.writer).write(String.valueOf(f));
    }

    public void print(float f) {
        ((H)this.writer).write(String.valueOf(f));
    }

    public void print(int v) {
        ((H)this.writer).writeLong(((long)v));
    }

    public void print(long v) {
        ((H)this.writer).writeLong(v);
    }

    public final void print(String s) {
        A.checkNotNullParameter(s, "v");
        ((H)this.writer).write(s);
    }

    public void print(short v) {
        ((H)this.writer).writeLong(((long)v));
    }

    public void print(boolean z) {
        ((H)this.writer).write(String.valueOf(z));
    }

    public void printQuoted(String s) {
        A.checkNotNullParameter(s, "value");
        ((H)this.writer).writeQuoted(s);
    }

    public void space() {
    }

    public void unIndent() {
    }
}

