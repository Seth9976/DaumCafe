package androidx.datastore.core;

import U7.l;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ljava/io/File;", "it", "Landroidx/datastore/core/u;", "invoke", "(Ljava/io/File;)Landroidx/datastore/core/u;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class MultiProcessDataStoreFactory.create.1 extends Lambda implements l {
    final V $scope;

    public MultiProcessDataStoreFactory.create.1(V v0) {
        this.$scope = v0;
        super(1);
    }

    public final u invoke(File file0) {
        A.checkNotNullParameter(file0, "it");
        return new MultiProcessCoordinator(this.$scope.getCoroutineContext(), file0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((File)object0));
    }
}

