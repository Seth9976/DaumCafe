package kotlin.io.path;

import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Iterator;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.sequences.t;
import kotlin.sequences.x;

public final class k implements t {
    public final Path a;
    public final PathWalkOption[] b;

    public k(Path path0, PathWalkOption[] arr_pathWalkOption) {
        A.checkNotNullParameter(path0, "start");
        A.checkNotNullParameter(arr_pathWalkOption, "options");
        super();
        this.a = path0;
        this.b = arr_pathWalkOption;
    }

    public static final boolean access$getFollowLinks(k k0) {
        return b0.contains(k0.b, PathWalkOption.FOLLOW_LINKS);
    }

    public static final boolean access$getIncludeDirectories(k k0) {
        return b0.contains(k0.b, PathWalkOption.INCLUDE_DIRECTORIES);
    }

    public static final LinkOption[] access$getLinkOptions(k k0) {
        k0.getClass();
        boolean z = b0.contains(k0.b, PathWalkOption.FOLLOW_LINKS);
        return h.INSTANCE.toLinkOptions(z);
    }

    public static final Path access$getStart$p(k k0) {
        return k0.a;
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return b0.contains(this.b, PathWalkOption.BREADTH_FIRST) ? x.iterator(new PathTreeWalk.bfsIterator.1(this, null)) : x.iterator(new PathTreeWalk.dfsIterator.1(this, null));
    }
}

