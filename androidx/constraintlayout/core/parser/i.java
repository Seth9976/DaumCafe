package androidx.constraintlayout.core.parser;

public final class i extends c {
    public int g;
    public CLToken.Type h;
    public final char[] i;
    public final char[] j;
    public final char[] k;

    public i(char[] arr_c) {
        super(arr_c);
        this.g = 0;
        this.h = CLToken.Type.UNKNOWN;
        this.i = "true".toCharArray();
        this.j = "false".toCharArray();
        this.k = "null".toCharArray();
    }

    public static c allocate(char[] arr_c) {
        return new i(arr_c);
    }

    public boolean getBoolean() {
        CLToken.Type cLToken$Type0 = this.h;
        if(cLToken$Type0 == CLToken.Type.TRUE) {
            return true;
        }
        if(cLToken$Type0 != CLToken.Type.FALSE) {
            throw new CLParsingException("this token is not a boolean: <" + this.content() + ">", this);
        }
        return false;
    }

    public CLToken.Type getType() {
        return this.h;
    }

    public boolean isNull() {
        if(this.h != CLToken.Type.NULL) {
            throw new CLParsingException("this token is not a null: <" + this.content() + ">", this);
        }
        return true;
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public final String toFormattedJSON(int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder();
        c.a(v, stringBuilder0);
        stringBuilder0.append(this.content());
        return stringBuilder0.toString();
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public final String toJSON() {
        return this.content();
    }

    public boolean validate(char c, long v) {
        char[] arr_c = this.i;
        char[] arr_c1 = this.j;
        char[] arr_c2 = this.k;
        boolean z = false;
        switch(this.h.ordinal()) {
            case 0: {
                int v1 = this.g;
                if(arr_c[v1] == c) {
                    this.h = CLToken.Type.TRUE;
                    z = true;
                }
                else if(arr_c1[v1] == c) {
                    this.h = CLToken.Type.FALSE;
                    z = true;
                }
                else if(arr_c2[v1] == c) {
                    this.h = CLToken.Type.NULL;
                    z = true;
                }
                break;
            }
            case 1: {
                int v2 = this.g;
                if(arr_c[v2] == c) {
                    z = true;
                    if(v2 + 1 == arr_c.length) {
                        this.setEnd(v);
                    }
                }
                break;
            }
            case 2: {
                int v3 = this.g;
                if(arr_c1[v3] == c) {
                    z = true;
                    if(v3 + 1 == arr_c1.length) {
                        this.setEnd(v);
                    }
                }
                break;
            }
            case 3: {
                int v4 = this.g;
                if(arr_c2[v4] == c) {
                    z = true;
                    if(v4 + 1 == arr_c2.length) {
                        this.setEnd(v);
                    }
                }
            }
        }
        ++this.g;
        return z;
    }
}

