package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.A;
import kotlinx.serialization.json.b;

public final class o extends l {
    public final b b;
    public int c;

    public o(u u0, b b0) {
        A.checkNotNullParameter(u0, "writer");
        A.checkNotNullParameter(b0, "json");
        super(u0);
        this.b = b0;
    }

    @Override  // kotlinx.serialization.json.internal.l
    public void indent() {
        this.a = true;
        ++this.c;
    }

    @Override  // kotlinx.serialization.json.internal.l
    public void nextItem() {
        this.a = false;
        this.print("\n");
        int v1 = this.c;
        for(int v = 0; v < v1; ++v) {
            this.print(this.b.getConfiguration().getPrettyPrintIndent());
        }
    }

    @Override  // kotlinx.serialization.json.internal.l
    public void nextItemIfNotFirst() {
        if(this.getWritingFirst()) {
            this.a = false;
            return;
        }
        this.nextItem();
    }

    @Override  // kotlinx.serialization.json.internal.l
    public void space() {
        this.print(' ');
    }

    @Override  // kotlinx.serialization.json.internal.l
    public void unIndent() {
        --this.c;
    }
}

