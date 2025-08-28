package kotlin.io;

import U7.p;
import java.io.File;
import kotlin.jvm.internal.A;

public final class h extends g {
    public boolean b;
    public File[] c;
    public int d;
    public boolean e;
    public final l f;

    public h(l l0, File file0) {
        A.checkNotNullParameter(file0, "rootDir");
        this.f = l0;
        super(file0);
    }

    @Override  // kotlin.io.m
    public File step() {
        l l0 = this.f;
        if(!this.e && this.c == null) {
            U7.l l1 = n.access$getOnEnter$p(l0.e);
            if(l1 != null && !((Boolean)l1.invoke(this.getRoot())).booleanValue()) {
                return null;
            }
            File[] arr_file = this.getRoot().listFiles();
            this.c = arr_file;
            if(arr_file == null) {
                p p0 = n.access$getOnFail$p(l0.e);
                if(p0 != null) {
                    p0.invoke(this.getRoot(), new AccessDeniedException(this.getRoot(), null, "Cannot list files in a directory", 2, null));
                }
                this.e = true;
            }
        }
        File[] arr_file1 = this.c;
        if(arr_file1 != null) {
            int v = this.d;
            A.checkNotNull(arr_file1);
            if(v < arr_file1.length) {
                File[] arr_file2 = this.c;
                A.checkNotNull(arr_file2);
                int v1 = this.d;
                this.d = v1 + 1;
                return arr_file2[v1];
            }
        }
        if(!this.b) {
            this.b = true;
            return this.getRoot();
        }
        U7.l l2 = n.access$getOnLeave$p(l0.e);
        if(l2 != null) {
            l2.invoke(this.getRoot());
        }
        return null;
    }
}

