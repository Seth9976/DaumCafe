package b0;

import java.text.CharacterIterator;

public final class k implements CharacterIterator {
    public static final int $stable = 8;
    public final CharSequence b;
    public final int c;
    public final int d;
    public int e;

    public k(CharSequence charSequence0, int v, int v1) {
        super();
        this.b = charSequence0;
        this.c = v;
        this.d = v1;
        this.e = v;
    }

    @Override
    public Object clone() {
        try {
            return super.clone();
        }
        catch(CloneNotSupportedException unused_ex) {
            throw new InternalError();
        }
    }

    @Override
    public char current() {
        return this.e == this.d ? '\uFFFF' : this.b.charAt(this.e);
    }

    @Override
    public char first() {
        this.e = this.c;
        return this.current();
    }

    @Override
    public int getBeginIndex() {
        return this.c;
    }

    @Override
    public int getEndIndex() {
        return this.d;
    }

    @Override
    public int getIndex() {
        return this.e;
    }

    @Override
    public char last() {
        int v = this.d;
        if(this.c == v) {
            this.e = v;
            return '\uFFFF';
        }
        this.e = v - 1;
        return this.b.charAt(v - 1);
    }

    @Override
    public char next() {
        int v = this.e + 1;
        this.e = v;
        int v1 = this.d;
        if(v >= v1) {
            this.e = v1;
            return '\uFFFF';
        }
        return this.b.charAt(v);
    }

    @Override
    public char previous() {
        int v = this.e;
        if(v <= this.c) {
            return '\uFFFF';
        }
        this.e = v - 1;
        return this.b.charAt(v - 1);
    }

    @Override
    public char setIndex(int v) {
        if(v > this.d || this.c > v) {
            throw new IllegalArgumentException("invalid position");
        }
        this.e = v;
        return this.current();
    }
}

