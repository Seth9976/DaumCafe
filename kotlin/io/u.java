package kotlin.io;

import U7.p;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;

public class u extends r {
    public u() {
        super();
    }

    public static final ArrayList b(List list0) {
        ArrayList arrayList0 = new ArrayList(list0.size());
        for(Object object0: list0) {
            File file0 = (File)object0;
            String s = file0.getName();
            if(A.areEqual(s, ".")) {
            }
            else if(!A.areEqual(s, "..")) {
                arrayList0.add(file0);
            }
            else if(arrayList0.isEmpty() || A.areEqual(((File)s0.last(arrayList0)).getName(), "..")) {
                arrayList0.add(file0);
            }
            else {
                Comparable comparable0 = (Comparable)arrayList0.remove(arrayList0.size() - 1);
            }
        }
        return arrayList0;
    }

    public static final String c(File file0, File file1) {
        f f0 = o.toComponents(file0);
        f f1 = new f(f0.getRoot(), u.b(f0.getSegments()));
        f f2 = o.toComponents(file1);
        f f3 = new f(f2.getRoot(), u.b(f2.getSegments()));
        if(!A.areEqual(f1.getRoot(), f3.getRoot())) {
            return null;
        }
        int v = f3.getSize();
        int v1 = f1.getSize();
        int v2 = Math.min(v1, v);
        int v3;
        for(v3 = 0; v3 < v2 && A.areEqual(f1.getSegments().get(v3), f3.getSegments().get(v3)); ++v3) {
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        int v4 = v - 1;
        if(v3 <= v4) {
            while(true) {
                if(A.areEqual(((File)f3.getSegments().get(v4)).getName(), "..")) {
                    return null;
                }
                stringBuilder0.append("..");
                if(v4 != v3) {
                    stringBuilder0.append(File.separatorChar);
                }
                if(v4 == v3) {
                    break;
                }
                --v4;
            }
        }
        if(v3 < v1) {
            if(v3 < v) {
                stringBuilder0.append(File.separatorChar);
            }
            List list0 = s0.drop(f1.getSegments(), v3);
            String s = File.separator;
            A.checkNotNullExpressionValue(s, "separator");
            s0.joinTo$default(list0, stringBuilder0, s, null, null, 0, null, null, 0x7C, null);
        }
        return stringBuilder0.toString();
    }

    public static final boolean copyRecursively(File file0, File file1, boolean z, p p0) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(file1, "target");
        A.checkNotNullParameter(p0, "onError");
        if(!file0.exists()) {
            return p0.invoke(file0, new NoSuchFileException(file0, null, "The source file doesn\'t exist.", 2, null)) != OnErrorAction.TERMINATE;
        }
        try {
            Iterator iterator0 = r.walkTopDown(file0).onFail(new s(p0)).iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    return true;
                }
                Object object0 = iterator0.next();
                File file2 = (File)object0;
                if(!file2.exists()) {
                    if(p0.invoke(file2, new NoSuchFileException(file2, null, "The source file doesn\'t exist.", 2, null)) != OnErrorAction.TERMINATE) {
                        continue;
                    }
                    return false;
                }
                File file3 = new File(file1, u.toRelativeString(file2, file0));
                if(file3.exists() && (!file2.isDirectory() || !file3.isDirectory()) && (!z || !u.deleteRecursively(file3) || !file3.isDirectory() && !file3.delete())) {
                    if(p0.invoke(file3, new FileAlreadyExistsException(file2, file3, "The destination file already exists.")) != OnErrorAction.TERMINATE) {
                        continue;
                    }
                    return false;
                }
                if(file2.isDirectory()) {
                    file3.mkdirs();
                }
                else if(u.copyTo$default(file2, file3, z, 0, 4, null).length() != file2.length() && p0.invoke(file2, new IOException("Source file wasn\'t copied completely, length of destination file differs.")) == OnErrorAction.TERMINATE) {
                    break;
                }
            }
        }
        catch(TerminateException unused_ex) {
        }
        return false;
    }

    public static boolean copyRecursively$default(File file0, File file1, boolean z, p p0, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        if((v & 4) != 0) {
            p0 = t.INSTANCE;
        }
        return u.copyRecursively(file0, file1, z, p0);
    }

    public static final File copyTo(File file0, File file1, boolean z, int v) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(file1, "target");
        if(!file0.exists()) {
            throw new NoSuchFileException(file0, null, "The source file doesn\'t exist.", 2, null);
        }
        if(file1.exists()) {
            if(!z) {
                throw new FileAlreadyExistsException(file0, file1, "The destination file already exists.");
            }
            if(!file1.delete()) {
                throw new FileAlreadyExistsException(file0, file1, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if(!file0.isDirectory()) {
            File file2 = file1.getParentFile();
            if(file2 != null) {
                file2.mkdirs();
            }
            FileInputStream fileInputStream0 = new FileInputStream(file0);
            try {
                FileOutputStream fileOutputStream0 = new FileOutputStream(file1);
                try {
                    b.copyTo(fileInputStream0, fileOutputStream0, v);
                }
                catch(Throwable throwable1) {
                    c.closeFinally(fileOutputStream0, throwable1);
                    throw throwable1;
                }
                c.closeFinally(fileOutputStream0, null);
            }
            catch(Throwable throwable0) {
                c.closeFinally(fileInputStream0, throwable0);
                throw throwable0;
            }
            c.closeFinally(fileInputStream0, null);
        }
        else if(!file1.mkdirs()) {
            throw new FileSystemException(file0, file1, "Failed to create target directory.");
        }
        return file1;
    }

    public static File copyTo$default(File file0, File file1, boolean z, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        if((v1 & 4) != 0) {
            v = 0x2000;
        }
        return u.copyTo(file0, file1, z, v);
    }

    @kotlin.f
    public static final File createTempDir(String s, String s1, File file0) {
        A.checkNotNullParameter(s, "prefix");
        File file1 = File.createTempFile(s, s1, file0);
        file1.delete();
        if(!file1.mkdir()) {
            throw new IOException("Unable to create temporary directory " + file1 + '.');
        }
        A.checkNotNull(file1);
        return file1;
    }

    public static File createTempDir$default(String s, String s1, File file0, int v, Object object0) {
        if((v & 1) != 0) {
            s = "tmp";
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            file0 = null;
        }
        return u.createTempDir(s, s1, file0);
    }

    @kotlin.f
    public static final File createTempFile(String s, String s1, File file0) {
        A.checkNotNullParameter(s, "prefix");
        File file1 = File.createTempFile(s, s1, file0);
        A.checkNotNullExpressionValue(file1, "createTempFile(...)");
        return file1;
    }

    public static File createTempFile$default(String s, String s1, File file0, int v, Object object0) {
        if((v & 1) != 0) {
            s = "tmp";
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            file0 = null;
        }
        return u.createTempFile(s, s1, file0);
    }

    public static final boolean deleteRecursively(File file0) {
        boolean z;
        A.checkNotNullParameter(file0, "<this>");
        Iterator iterator0 = r.walkBottomUp(file0).iterator();
    alab1:
        while(true) {
            for(z = true; true; z = false) {
                if(!iterator0.hasNext()) {
                    break alab1;
                }
                Object object0 = iterator0.next();
                if((((File)object0).delete() || !((File)object0).exists()) && z) {
                    break;
                }
            }
        }
        return z;
    }

    public static final boolean endsWith(File file0, File file1) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(file1, "other");
        f f0 = o.toComponents(file0);
        f f1 = o.toComponents(file1);
        if(f1.isRooted()) {
            return A.areEqual(file0, file1);
        }
        int v = f0.getSize() - f1.getSize();
        return v >= 0 ? f0.getSegments().subList(v, f0.getSize()).equals(f1.getSegments()) : false;
    }

    public static final boolean endsWith(File file0, String s) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(s, "other");
        return u.endsWith(file0, new File(s));
    }

    public static String getExtension(File file0) {
        A.checkNotNullParameter(file0, "<this>");
        String s = file0.getName();
        A.checkNotNullExpressionValue(s, "getName(...)");
        return T.substringAfterLast(s, '.', "");
    }

    public static final String getInvariantSeparatorsPath(File file0) {
        A.checkNotNullParameter(file0, "<this>");
        int v = File.separatorChar;
        String s = file0.getPath();
        A.checkNotNullExpressionValue(s, "getPath(...)");
        return v == 0x2F ? s : N.replace$default(s, ((char)v), '/', false, 4, null);
    }

    public static final String getNameWithoutExtension(File file0) {
        A.checkNotNullParameter(file0, "<this>");
        String s = file0.getName();
        A.checkNotNullExpressionValue(s, "getName(...)");
        return T.substringBeforeLast$default(s, ".", null, 2, null);
    }

    public static final File normalize(File file0) {
        A.checkNotNullParameter(file0, "<this>");
        f f0 = o.toComponents(file0);
        ArrayList arrayList0 = u.b(f0.getSegments());
        String s = File.separator;
        A.checkNotNullExpressionValue(s, "separator");
        return u.resolve(f0.getRoot(), s0.joinToString$default(arrayList0, s, null, null, 0, null, null, 62, null));
    }

    public static final File relativeTo(File file0, File file1) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(file1, "base");
        return new File(u.toRelativeString(file0, file1));
    }

    public static final File relativeToOrNull(File file0, File file1) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(file1, "base");
        String s = u.c(file0, file1);
        return s == null ? null : new File(s);
    }

    public static final File relativeToOrSelf(File file0, File file1) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(file1, "base");
        String s = u.c(file0, file1);
        return s == null ? file0 : new File(s);
    }

    public static final File resolve(File file0, File file1) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(file1, "relative");
        if(o.isRooted(file1)) {
            return file1;
        }
        String s = file0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        if(s.length() != 0) {
            int v = File.separatorChar;
            return T.endsWith$default(s, ((char)v), false, 2, null) ? new File(s + file1) : new File(s + ((char)v) + file1);
        }
        return new File(s + file1);
    }

    public static File resolve(File file0, String s) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(s, "relative");
        return u.resolve(file0, new File(s));
    }

    public static final File resolveSibling(File file0, File file1) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(file1, "relative");
        f f0 = o.toComponents(file0);
        return f0.getSize() == 0 ? u.resolve(u.resolve(f0.getRoot(), new File("..")), file1) : u.resolve(u.resolve(f0.getRoot(), f0.subPath(0, f0.getSize() - 1)), file1);
    }

    public static final File resolveSibling(File file0, String s) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(s, "relative");
        return u.resolveSibling(file0, new File(s));
    }

    public static final boolean startsWith(File file0, File file1) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(file1, "other");
        f f0 = o.toComponents(file0);
        f f1 = o.toComponents(file1);
        if(!A.areEqual(f0.getRoot(), f1.getRoot())) {
            return false;
        }
        return f0.getSize() < f1.getSize() ? false : f0.getSegments().subList(0, f1.getSize()).equals(f1.getSegments());
    }

    public static final boolean startsWith(File file0, String s) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(s, "other");
        return u.startsWith(file0, new File(s));
    }

    public static final String toRelativeString(File file0, File file1) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(file1, "base");
        String s = u.c(file0, file1);
        if(s == null) {
            throw new IllegalArgumentException("this and base files have different roots: " + file0 + " and " + file1 + '.');
        }
        return s;
    }
}

