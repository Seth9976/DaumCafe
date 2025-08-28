package s0;

import androidx.core.graphics.drawable.IconCompat;

public final class n1 {
    public CharSequence a;
    public IconCompat b;
    public String c;
    public String d;
    public boolean e;
    public boolean f;

    public n1() {
        super();
    }

    public o1 build() {
        o1 o10 = new o1();  // 初始化器: Ljava/lang/Object;-><init>()V
        o10.a = this.a;
        o10.b = this.b;
        o10.c = this.c;
        o10.d = this.d;
        o10.e = this.e;
        o10.f = this.f;
        return o10;
    }

    public n1 setBot(boolean z) {
        this.e = z;
        return this;
    }

    public n1 setIcon(IconCompat iconCompat0) {
        this.b = iconCompat0;
        return this;
    }

    public n1 setImportant(boolean z) {
        this.f = z;
        return this;
    }

    public n1 setKey(String s) {
        this.d = s;
        return this;
    }

    public n1 setName(CharSequence charSequence0) {
        this.a = charSequence0;
        return this;
    }

    public n1 setUri(String s) {
        this.c = s;
        return this;
    }
}

