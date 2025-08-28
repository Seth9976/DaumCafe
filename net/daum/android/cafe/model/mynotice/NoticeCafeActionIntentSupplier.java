package net.daum.android.cafe.model.mynotice;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001D\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00028\u0000H&¢\u0006\u0002\u0010\bJ\b\u0010\t\u001A\u00020\nH&¨\u0006\u000BÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeCafeActionIntentSupplier;", "T", "", "get", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "noticeCafeAction", "(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent;", "getRequestCode", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface NoticeCafeActionIntentSupplier {
    Intent get(Context arg1, Object arg2);

    int getRequestCode();
}

