package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableInfo;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableListType;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteSelectTableActivity.onCreate.1.2.1.1 extends FunctionReferenceImpl implements p {
    public OtableWriteSelectTableActivity.onCreate.1.2.1.1(Object object0) {
        super(2, object0, OtableWriteSelectTableActivity.class, "onClickTable", "onClickTable(Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableListType;Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableInfo;)V", 0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((WriteSelectTableListType)object0), ((WriteSelectTableInfo)object1));
        return L.INSTANCE;
    }

    public final void invoke(WriteSelectTableListType writeSelectTableListType0, WriteSelectTableInfo writeSelectTableInfo0) {
        A.checkNotNullParameter(writeSelectTableInfo0, "p1");
        OtableWriteSelectTableActivity.access$onClickTable(((OtableWriteSelectTableActivity)this.receiver), writeSelectTableListType0, writeSelectTableInfo0);
    }
}

