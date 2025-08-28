package net.daum.android.cafe.util;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import net.daum.android.cafe.util.setting.DataStoreManager;

public final class UpdateUtils {
    public static final int $stable;
    public static final UpdateUtils INSTANCE;

    static {
        UpdateUtils.INSTANCE = new UpdateUtils();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean isNeedUpdate(int v) {
        return 6050101 < v;
    }

    public final Object sendUpdateVersionNameToLog(d d0) {
        net.daum.android.cafe.util.UpdateUtils.sendUpdateVersionNameToLog.1 updateUtils$sendUpdateVersionNameToLog$10;
        if(d0 instanceof net.daum.android.cafe.util.UpdateUtils.sendUpdateVersionNameToLog.1) {
            updateUtils$sendUpdateVersionNameToLog$10 = (net.daum.android.cafe.util.UpdateUtils.sendUpdateVersionNameToLog.1)d0;
            int v = updateUtils$sendUpdateVersionNameToLog$10.label;
            if((v & 0x80000000) == 0) {
                updateUtils$sendUpdateVersionNameToLog$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    int label;
                    Object result;

                    {
                        UpdateUtils.this = updateUtils0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return UpdateUtils.this.sendUpdateVersionNameToLog(this);
                    }
                };
            }
            else {
                updateUtils$sendUpdateVersionNameToLog$10.label = v ^ 0x80000000;
            }
        }
        else {
            updateUtils$sendUpdateVersionNameToLog$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                int label;
                Object result;

                {
                    UpdateUtils.this = updateUtils0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return UpdateUtils.this.sendUpdateVersionNameToLog(this);
                }
            };
        }
        Object object0 = updateUtils$sendUpdateVersionNameToLog$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(updateUtils$sendUpdateVersionNameToLog$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                updateUtils$sendUpdateVersionNameToLog$10.label = 1;
                object0 = DataStoreManager.getInt("appUpdateVersionCode", 0, updateUtils$sendUpdateVersionNameToLog$10);
                if(object0 == object1) {
                    return object1;
                }
                goto label_19;
            }
            case 1: {
                r.throwOnFailure(object0);
            label_19:
                int v1 = ((Number)object0).intValue();
                if(v1 != 6050101) {
                    updateUtils$sendUpdateVersionNameToLog$10.I$0 = v1;
                    updateUtils$sendUpdateVersionNameToLog$10.I$1 = 6050101;
                    updateUtils$sendUpdateVersionNameToLog$10.label = 2;
                    if(DataStoreManager.INSTANCE.put("appUpdateVersionCode", 6050101, updateUtils$sendUpdateVersionNameToLog$10) == object1) {
                        return object1;
                    }
                    AppStateSender.sendLog("UpdateVersionCode", "versionCode:" + 6050101);
                    return L.INSTANCE;
                }
                break;
            }
            case 2: {
                int v2 = updateUtils$sendUpdateVersionNameToLog$10.I$1;
                r.throwOnFailure(object0);
                AppStateSender.sendLog("UpdateVersionCode", "versionCode:" + v2);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }
}

