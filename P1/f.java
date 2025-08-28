package p1;

import androidx.collection.A0;
import androidx.lifecycle.D0;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public final class f extends D0 {
    public final A0 e;
    public boolean f;
    public static final e g;

    static {
        f.g = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public f() {
        super();
        this.e = new A0();
        this.f = false;
    }

    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        A0 a00 = this.e;
        if(a00.size() > 0) {
            printWriter0.print(s);
            printWriter0.println("Loaders:");
            for(int v = 0; v < a00.size(); ++v) {
                c c0 = (c)a00.valueAt(v);
                printWriter0.print(s);
                printWriter0.print("  #");
                printWriter0.print(a00.keyAt(v));
                printWriter0.print(": ");
                printWriter0.println(c0.toString());
                c0.c(s + "    ", fileDescriptor0, printWriter0, arr_s);
            }
        }
    }

    @Override  // androidx.lifecycle.D0
    public final void onCleared() {
        super.onCleared();
        A0 a00 = this.e;
        int v = a00.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((c)a00.valueAt(v1)).b(true);
        }
        a00.clear();
    }
}

