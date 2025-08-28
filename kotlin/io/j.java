package kotlin.io;

import U7.p;
import java.io.File;
import kotlin.jvm.internal.A;

public final class j extends g {
    public boolean b;
    public File[] c;
    public int d;
    public final l e;

    public j(l l0, File file0) {
        A.checkNotNullParameter(file0, "rootDir");
        this.e = l0;
        super(file0);
    }

    @Override  // kotlin.io.m
    public File step() {
        l l0 = this.e;
        if(!this.b) {
            U7.l l1 = n.access$getOnEnter$p(l0.e);
            if(l1 != null && !((Boolean)l1.invoke(this.getRoot())).booleanValue()) {
                return null;
            }
            this.b = true;
            return this.getRoot();
        }
        File[] arr_file = this.c;
        if(arr_file != null) {
            int v = this.d;
            A.checkNotNull(arr_file);
            if(v >= arr_file.length) {
                U7.l l2 = n.access$getOnLeave$p(l0.e);
                if(l2 != null) {
                    l2.invoke(this.getRoot());
                }
                return null;
            }
        }
        if(this.c == null) {
            File[] arr_file1 = this.getRoot().listFiles();
            this.c = arr_file1;
            if(arr_file1 == null) {
                p p0 = n.access$getOnFail$p(l0.e);
                if(p0 != null) {
                    p0.invoke(this.getRoot(), new AccessDeniedException(this.getRoot(), null, "Cannot list files in a directory", 2, null));
                }
            }
            File[] arr_file2 = this.c;
            if(arr_file2 == null) {
                goto label_27;
            }
            A.checkNotNull(arr_file2);
            if(arr_file2.length == 0) {
            label_27:
                U7.l l3 = n.access$getOnLeave$p(l0.e);
                if(l3 != null) {
                    l3.invoke(this.getRoot());
                }
                return null;
            }
        }
        File[] arr_file3 = this.c;
        A.checkNotNull(arr_file3);
        int v1 = this.d;
        this.d = v1 + 1;
        return arr_file3[v1];
    }
}

