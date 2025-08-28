package com.kakao.emoticon.controller;

import android.content.Context;
import com.kakao.emoticon.KakaoEmoticon;
import java.io.Externalizable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;

final class KeyboardHeightHelper.KeyboardHeightCache implements Externalizable {
    private static final String FILE_NAME = "key_height";
    private final Context context;
    private int landscapeTabHeight;
    private int portraitTabHeight;
    private int version;

    public KeyboardHeightHelper.KeyboardHeightCache(Context context0) {
        super();
        this.version = 1;
        this.portraitTabHeight = 0;
        this.landscapeTabHeight = 0;
        this.context = context0;
        this.loadObject();
    }

    public int getLandscapeTabHeight(int v) {
        return this.landscapeTabHeight == 0 ? v : this.landscapeTabHeight;
    }

    public int getPortraitTabHeight(int v) {
        return this.portraitTabHeight == 0 ? v : this.portraitTabHeight;
    }

    public boolean isValid() {
        return this.portraitTabHeight > 0 && this.landscapeTabHeight > 0;
    }

    private void lambda$setPortraitTabHeight$0() {
        this.saveObject();
    }

    private void loadObject() {
        Throwable throwable1;
        Exception exception1;
        ObjectInputStream objectInputStream0;
        try {
            File file0 = new File(this.context.getCacheDir(), "key_height");
            if(!file0.exists()) {
                return;
            }
            objectInputStream0 = new ObjectInputStream(new FileInputStream(file0));
        }
        catch(Exception exception0) {
            objectInputStream0 = null;
            exception1 = exception0;
            goto label_16;
        }
        catch(Throwable throwable0) {
            objectInputStream0 = null;
            throwable1 = throwable0;
            goto label_20;
        }
        try {
            try {
                this.readExternal(objectInputStream0);
                goto label_23;
            }
            catch(Exception exception1) {
            }
        label_16:
            exception1.printStackTrace();
            if(objectInputStream0 == null) {
                return;
            }
            goto label_23;
        }
        catch(Throwable throwable1) {
        }
    label_20:
        if(objectInputStream0 != null) {
            try {
                objectInputStream0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        throw throwable1;
        try {
        label_23:
            objectInputStream0.close();
        }
        catch(IOException unused_ex) {
        }
    }

    @Override
    public void readExternal(ObjectInput objectInput0) {
        this.version = objectInput0.readInt();
        this.portraitTabHeight = objectInput0.readInt();
        this.landscapeTabHeight = objectInput0.readInt();
    }

    private void saveObject() {
        Throwable throwable1;
        Exception exception1;
        ObjectOutputStream objectOutputStream0 = null;
        try {
            objectOutputStream0 = new ObjectOutputStream(new FileOutputStream(new File(this.context.getCacheDir(), "key_height")));
        }
        catch(Exception exception0) {
            exception1 = exception0;
            goto label_12;
        }
        catch(Throwable throwable0) {
            throwable1 = throwable0;
            goto label_16;
        }
        try {
            try {
                this.writeExternal(objectOutputStream0);
                goto label_19;
            }
            catch(Exception exception1) {
            }
        label_12:
            exception1.printStackTrace();
            if(objectOutputStream0 == null) {
                return;
            }
            goto label_19;
        }
        catch(Throwable throwable1) {
        }
    label_16:
        if(objectOutputStream0 != null) {
            try {
                objectOutputStream0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        throw throwable1;
        try {
        label_19:
            objectOutputStream0.close();
        }
        catch(IOException unused_ex) {
        }
    }

    public void setLandscapeTabHeight(int v) {
        if(this.landscapeTabHeight == v) {
            return;
        }
        this.landscapeTabHeight = v;
        this.saveObject();
    }

    public void setPortraitTabHeight(int v) {
        if(this.portraitTabHeight == v) {
            return;
        }
        this.portraitTabHeight = v;
        KakaoEmoticon.getBackgroundHandler().post(new m(this));
    }

    @Override
    public void writeExternal(ObjectOutput objectOutput0) {
        objectOutput0.writeInt(this.version);
        objectOutput0.writeInt(this.portraitTabHeight);
        objectOutput0.writeInt(this.landscapeTabHeight);
    }
}

