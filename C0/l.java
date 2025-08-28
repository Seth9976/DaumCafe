package c0;

public final class l implements g {
    public static final int $stable = 8;
    public final CharSequence a;
    public final k b;

    public l(CharSequence charSequence0, k k0) {
        super();
        this.a = charSequence0;
        this.b = k0;
    }

    @Override  // c0.g
    public int nextEndBoundary(int v) {
        do {
            v = this.b.nextBoundary(v);
            if(v == -1) {
                return -1;
            }
        }
        while(Character.isWhitespace(this.a.charAt(v - 1)));
        return v;
    }

    @Override  // c0.g
    public int nextStartBoundary(int v) {
        while(true) {
            v = this.b.nextBoundary(v);
            if(v == -1) {
                break;
            }
            CharSequence charSequence0 = this.a;
            if(v == charSequence0.length()) {
                break;
            }
            if(!Character.isWhitespace(charSequence0.charAt(v))) {
                return v;
            }
        }
        return -1;
    }

    @Override  // c0.g
    public int previousEndBoundary(int v) {
        while(true) {
            v = this.b.prevBoundary(v);
            if(v == -1 || v == 0) {
                break;
            }
            if(!Character.isWhitespace(this.a.charAt(v - 1))) {
                return v;
            }
        }
        return -1;
    }

    @Override  // c0.g
    public int previousStartBoundary(int v) {
        do {
            v = this.b.prevBoundary(v);
            if(v == -1) {
                return -1;
            }
        }
        while(Character.isWhitespace(this.a.charAt(v)));
        return v;
    }
}

