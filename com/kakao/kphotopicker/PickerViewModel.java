package com.kakao.kphotopicker;

import Ab.r;
import G7.j;
import Pa.e;
import U7.p;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.D0;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.S;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.X;
import androidx.lifecycle.a;
import androidx.lifecycle.r0;
import com.kakao.kphotopicker.loader.GalleryType;
import com.kakao.kphotopicker.loader.MediaRepository;
import com.kakao.kphotopicker.picker.Folder;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import com.kakao.kphotopicker.util.MediaPermissionState;
import com.kakao.kphotopicker.util.SingleLiveEvent;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.d;
import kotlin.t;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import n1.c;
import v7.N;
import v7.q;

@Metadata(d1 = {"\u0000\u00DE\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 \u00B1\u00012\u00020\u0001:\u0002\u00B1\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001A\u00020\u000B\u00A2\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001A\u00020\u000B2\u0006\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\u0004\b\u0013\u0010\u0014JK\u0010\u001A\u001A\u00020\u000B2\b\u0010\u0016\u001A\u0004\u0018\u00010\u00152\u0018\u0010\u0018\u001A\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000B0\u00172\u0018\u0010\u0019\u001A\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000B0\u0017\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0017\u0010\u001C\u001A\u00020\u000B2\b\u0010\u0016\u001A\u0004\u0018\u00010\u0015\u00A2\u0006\u0004\b\u001C\u0010\u001DJQ\u0010%\u001A\u00020\u000B2\u0006\u0010\u001F\u001A\u00020\u001E2\u001A\b\u0002\u0010!\u001A\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000B0\u00172\u000E\b\u0002\u0010#\u001A\b\u0012\u0004\u0012\u00020\u000B0\"2\u000E\b\u0002\u0010$\u001A\b\u0012\u0004\u0012\u00020\u000B0\"\u00A2\u0006\u0004\b%\u0010&J\u0015\u0010(\u001A\u00020\u000B2\u0006\u0010\'\u001A\u00020\u001E\u00A2\u0006\u0004\b(\u0010)J\u0019\u0010*\u001A\u00020\u000B2\n\b\u0002\u0010\'\u001A\u0004\u0018\u00010\u001E\u00A2\u0006\u0004\b*\u0010)J/\u00101\u001A\u00020\u000B2\f\u0010-\u001A\b\u0012\u0004\u0012\u00020,0+2\u0012\u00100\u001A\u000E\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.\u00A2\u0006\u0004\b1\u00102J\u0017\u00104\u001A\u00020\u000B2\b\b\u0002\u00103\u001A\u00020\u0012\u00A2\u0006\u0004\b4\u00105J\u0015\u0010(\u001A\u00020\u000B2\u0006\u00106\u001A\u00020\b\u00A2\u0006\u0004\b(\u00107J\r\u00108\u001A\u00020\u0012\u00A2\u0006\u0004\b8\u0010\u0014J\r\u00109\u001A\u00020\u0012\u00A2\u0006\u0004\b9\u0010\u0014J\'\u0010;\u001A\u00020\u000B2\u0018\u0010:\u001A\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000B0\u0017\u00A2\u0006\u0004\b;\u0010<J\u0015\u0010>\u001A\u00020\u00122\u0006\u0010=\u001A\u00020 \u00A2\u0006\u0004\b>\u0010?J\u0015\u0010@\u001A\u00020\u00122\u0006\u0010=\u001A\u00020 \u00A2\u0006\u0004\b@\u0010?J\u000F\u0010A\u001A\u00020\u000BH\u0015\u00A2\u0006\u0004\bA\u0010\rJ\u0015\u0010C\u001A\u00020\u000B2\u0006\u0010B\u001A\u00020/\u00A2\u0006\u0004\bC\u0010DJ!\u0010G\u001A\u00020\u000B2\u0006\u0010E\u001A\u00020/2\n\b\u0002\u0010F\u001A\u0004\u0018\u00010/\u00A2\u0006\u0004\bG\u0010HJ\u0015\u0010K\u001A\u00020\u000B2\u0006\u0010J\u001A\u00020I\u00A2\u0006\u0004\bK\u0010LJ\u0015\u0010N\u001A\u00020\u00122\u0006\u0010M\u001A\u00020\u001E\u00A2\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001A\u0004\u0018\u00010\b2\u0006\u0010M\u001A\u00020\u001E\u00A2\u0006\u0004\bP\u0010QJ\u001F\u0010T\u001A\u00020\u000B2\u0006\u0010R\u001A\u00020\u00122\u0006\u0010S\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\bT\u0010UJ\u000F\u0010V\u001A\u00020\u000BH\u0002\u00A2\u0006\u0004\bV\u0010\rJK\u0010Y\u001A\u00020\u000B2\u0006\u0010X\u001A\u00020W2\u0018\u0010\u0018\u001A\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000B0\u00172\u0018\u0010\u0019\u001A\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000B0\u0017H\u0002\u00A2\u0006\u0004\bY\u0010ZJ\u000F\u0010[\u001A\u00020\u000BH\u0002\u00A2\u0006\u0004\b[\u0010\rJ\u000F\u0010\\\u001A\u00020\u000BH\u0002\u00A2\u0006\u0004\b\\\u0010\rJ\u0017\u0010_\u001A\u00020^2\u0006\u0010]\u001A\u00020/H\u0002\u00A2\u0006\u0004\b_\u0010`R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0005\u0010aR2\u0010d\u001A\u001E\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020^0bj\u000E\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020^`c8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001A\u00020f8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010j\u001A\u00020i8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bj\u0010kR\"\u0010m\u001A\u00020l8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bm\u0010n\u001A\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0016\u00103\u001A\u00020\u00128\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b3\u0010sR\"\u0010t\u001A\u00020\u00128\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bt\u0010s\u001A\u0004\bu\u0010\u0014\"\u0004\bv\u00105R#\u0010x\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000E0+0w8\u0006\u00A2\u0006\f\n\u0004\bx\u0010y\u001A\u0004\bz\u0010{R\u001D\u0010|\u001A\b\u0012\u0004\u0012\u00020\u000E0w8\u0006\u00A2\u0006\f\n\u0004\b|\u0010y\u001A\u0004\b}\u0010{R&\u0010\u007F\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001E0+0~8\u0006\u00A2\u0006\u000F\n\u0005\b\u007F\u0010\u0080\u0001\u001A\u0006\b\u0081\u0001\u0010\u0082\u0001R&\u0010\u0083\u0001\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001E0+0w8\u0006\u00A2\u0006\u000E\n\u0005\b\u0083\u0001\u0010y\u001A\u0005\b\u0084\u0001\u0010{R \u0010\u0085\u0001\u001A\b\u0012\u0004\u0012\u00020\u00120w8\u0006\u00A2\u0006\u000E\n\u0005\b\u0085\u0001\u0010y\u001A\u0005\b\u0085\u0001\u0010{R \u0010\t\u001A\b\u0012\u0004\u0012\u00020\b0~8\u0006\u00A2\u0006\u000F\n\u0005\b\t\u0010\u0080\u0001\u001A\u0006\b\u0086\u0001\u0010\u0082\u0001R!\u0010\u008C\u0001\u001A\u00030\u0087\u00018BX\u0082\u0084\u0002\u00A2\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001A\u0006\b\u008A\u0001\u0010\u008B\u0001R&\u0010\u008F\u0001\u001A\f\u0012\u0007\u0012\u0005\u0018\u00010\u008E\u00010\u008D\u00018\u0006\u00A2\u0006\u0010\n\u0006\b\u008F\u0001\u0010\u0090\u0001\u001A\u0006\b\u0091\u0001\u0010\u0092\u0001R)\u0010\u0093\u0001\u001A\u000F\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0\u008D\u00018\u0006\u00A2\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0090\u0001\u001A\u0006\b\u0094\u0001\u0010\u0092\u0001R)\u0010\u0095\u0001\u001A\u000F\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001E0+0\u008D\u00018\u0006\u00A2\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0090\u0001\u001A\u0006\b\u0096\u0001\u0010\u0092\u0001R&\u0010\u0097\u0001\u001A\f\u0012\u0007\u0012\u0005\u0018\u00010\u008E\u00010\u008D\u00018\u0006\u00A2\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0090\u0001\u001A\u0006\b\u0098\u0001\u0010\u0092\u0001R!\u0010C\u001A\t\u0012\u0004\u0012\u00020/0\u008D\u00018\u0006\u00A2\u0006\u000F\n\u0005\bC\u0010\u0090\u0001\u001A\u0006\b\u0099\u0001\u0010\u0092\u0001R0\u0010G\u001A\u0018\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020/\u0012\u0006\u0012\u0004\u0018\u00010/0\u009A\u00010\u008D\u00018\u0006\u00A2\u0006\u000F\n\u0005\bG\u0010\u0090\u0001\u001A\u0006\b\u009B\u0001\u0010\u0092\u0001R \u0010\u009C\u0001\u001A\b\u0012\u0004\u0012\u00020I0w8\u0006\u00A2\u0006\u000E\n\u0005\b\u009C\u0001\u0010y\u001A\u0005\b\u009D\u0001\u0010{R\"\u0010\u009E\u0001\u001A\b\u0012\u0004\u0012\u00020\u00120~8\u0006\u00A2\u0006\u0010\n\u0006\b\u009E\u0001\u0010\u0080\u0001\u001A\u0006\b\u009F\u0001\u0010\u0082\u0001R\u0015\u0010\u00A3\u0001\u001A\u00030\u00A0\u00018F\u00A2\u0006\b\u001A\u0006\b\u00A1\u0001\u0010\u00A2\u0001R\u0014\u0010\u00A6\u0001\u001A\u00020 8F\u00A2\u0006\b\u001A\u0006\b\u00A4\u0001\u0010\u00A5\u0001R\u0014\u0010\u00A8\u0001\u001A\u00020 8F\u00A2\u0006\b\u001A\u0006\b\u00A7\u0001\u0010\u00A5\u0001R\u0016\u0010\u00AA\u0001\u001A\u00020\b8BX\u0082\u0004\u00A2\u0006\u0007\u001A\u0005\b\u00A9\u0001\u0010\nR\u0016\u0010\u00AC\u0001\u001A\u00020\b8BX\u0082\u0004\u00A2\u0006\u0007\u001A\u0005\b\u00AB\u0001\u0010\nR\u0016\u0010\u00AE\u0001\u001A\u00020\b8BX\u0082\u0004\u00A2\u0006\u0007\u001A\u0005\b\u00AD\u0001\u0010\nR\u0016\u0010\u00B0\u0001\u001A\u00020\u00128BX\u0082\u0004\u00A2\u0006\u0007\u001A\u0005\b\u00AF\u0001\u0010\u0014\u00A8\u0006\u00B2\u0001"}, d2 = {"Lcom/kakao/kphotopicker/PickerViewModel;", "Landroidx/lifecycle/D0;", "Landroidx/lifecycle/r0;", "handle", "Lcom/kakao/kphotopicker/loader/MediaRepository;", "mediaRepository", "<init>", "(Landroidx/lifecycle/r0;Lcom/kakao/kphotopicker/loader/MediaRepository;)V", "", "selectedItemCount", "()I", "Lkotlin/L;", "loadFolders", "()V", "Lcom/kakao/kphotopicker/picker/Folder;", "folder", "changeFolder", "(Lcom/kakao/kphotopicker/picker/Folder;)V", "", "isSinglePick", "()Z", "Landroid/net/Uri;", "uri", "Lkotlin/Function2;", "invalidVideoSizeMessage", "videoCountOverMessage", "addVideoMediaItemFromCamera", "(Landroid/net/Uri;LU7/p;LU7/p;)V", "addPhotoImage", "(Landroid/net/Uri;)V", "Lcom/kakao/kphotopicker/picker/MediaItem;", "item", "", "onSizeOver", "Lkotlin/Function0;", "onCountOver", "onSuccess", "addMediaItem", "(Lcom/kakao/kphotopicker/picker/MediaItem;LU7/p;LU7/a;LU7/a;)V", "mediaItem", "deleteSelectedMedia", "(Lcom/kakao/kphotopicker/picker/MediaItem;)V", "requestPhotoEdit", "", "Lcom/kakao/kphotopicker/picker/MediaItem$Photo;", "originalPhotoList", "", "", "output", "updatePhoto", "(Ljava/util/List;Ljava/util/Map;)V", "isImageGrid", "requestAttachSelectedMediaList", "(Z)V", "index", "(I)V", "allowMediaAdd", "isMaxSelected", "function", "requestCountOverMessage", "(LU7/p;)V", "size", "isValidPhotoSize", "(J)Z", "isValidVideoSize", "onCleared", "editorVersion", "loadEventWithVersion", "(Ljava/lang/String;)V", "layer2", "layer3", "clickEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kakao/kphotopicker/util/MediaPermissionState;", "state", "setMediaPermissionState", "(Lcom/kakao/kphotopicker/util/MediaPermissionState;)V", "media", "isSelectedMedia", "(Lcom/kakao/kphotopicker/picker/MediaItem;)Z", "getSelectionNo", "(Lcom/kakao/kphotopicker/picker/MediaItem;)Ljava/lang/Integer;", "isInit", "allFolder", "onLoadFolders", "(ZLcom/kakao/kphotopicker/picker/Folder;)V", "reloadCurrentFolder", "Lcom/kakao/kphotopicker/picker/MediaItem$Video;", "video", "addSelectedVideoWhenValidate", "(Lcom/kakao/kphotopicker/picker/MediaItem$Video;LU7/p;LU7/p;)V", "updateSelectedMediaList", "updatePickerViewSelectionNo", "key", "Lkotlinx/coroutines/N0;", "cancelPreviousJobAndAssignNewJob", "(Ljava/lang/String;)Lkotlinx/coroutines/N0;", "Lcom/kakao/kphotopicker/loader/MediaRepository;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "jobs", "Ljava/util/HashMap;", "Lio/reactivex/disposables/a;", "disposable", "Lio/reactivex/disposables/a;", "Lcom/kakao/kphotopicker/SelectedMediaManager;", "selectedMediaManager", "Lcom/kakao/kphotopicker/SelectedMediaManager;", "Lcom/kakao/kphotopicker/PhotoPickerConfig;", "config", "Lcom/kakao/kphotopicker/PhotoPickerConfig;", "getConfig", "()Lcom/kakao/kphotopicker/PhotoPickerConfig;", "setConfig", "(Lcom/kakao/kphotopicker/PhotoPickerConfig;)V", "Z", "hasGroupImage", "getHasGroupImage", "setHasGroupImage", "Landroidx/lifecycle/X;", "folderItemList", "Landroidx/lifecycle/X;", "getFolderItemList", "()Landroidx/lifecycle/X;", "currentFolder", "getCurrentFolder", "Landroidx/lifecycle/S;", "mediaItemList", "Landroidx/lifecycle/S;", "getMediaItemList", "()Landroidx/lifecycle/S;", "selectedMediaList", "getSelectedMediaList", "isShowSelectedView", "getSelectedItemCount", "Lcom/kakao/kphotopicker/ItemSelectHandler;", "itemSelectHandler$delegate", "Lkotlin/l;", "getItemSelectHandler", "()Lcom/kakao/kphotopicker/ItemSelectHandler;", "itemSelectHandler", "Lcom/kakao/kphotopicker/util/SingleLiveEvent;", "Ljava/lang/Void;", "mediaItemUpdateEvent", "Lcom/kakao/kphotopicker/util/SingleLiveEvent;", "getMediaItemUpdateEvent", "()Lcom/kakao/kphotopicker/util/SingleLiveEvent;", "requestPhotoEditEvent", "getRequestPhotoEditEvent", "requestAttacheSelectedListEvent", "getRequestAttacheSelectedListEvent", "folderChangedEvent", "getFolderChangedEvent", "getLoadEventWithVersion", "Lkotlin/Pair;", "getClickEvent", "mediaPermissionState", "getMediaPermissionState", "editButtonEnable", "getEditButtonEnable", "Lcom/kakao/kphotopicker/loader/GalleryType;", "getGalleryType", "()Lcom/kakao/kphotopicker/loader/GalleryType;", "galleryType", "getLimitPhotoFileSize", "()J", "limitPhotoFileSize", "getLimitVideoFileSize", "limitVideoFileSize", "getMaxCount", "maxCount", "getRemainCount", "remainCount", "getTotalCount", "totalCount", "getSelectLimitByAttachableRemaining", "selectLimitByAttachableRemaining", "Companion", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PickerViewModel extends D0 {
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/kphotopicker/PickerViewModel$Companion;", "", "<init>", "()V", "Landroidx/activity/ComponentActivity;", "activity", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/a;", "provideFactory", "(Landroidx/activity/ComponentActivity;Landroid/os/Bundle;)Landroidx/lifecycle/a;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final a provideFactory(ComponentActivity componentActivity0, Bundle bundle0) {
            A.checkNotNullParameter(componentActivity0, "activity");
            return new a(bundle0) {
                final ComponentActivity $activity;

                {
                    this.$activity = componentActivity0;
                    super(componentActivity0, bundle0);
                }

                @Override  // androidx.lifecycle.a
                public D0 create(String s, Class class0, r0 r00) {
                    A.checkNotNullParameter(s, "key");
                    A.checkNotNullParameter(class0, "modelClass");
                    A.checkNotNullParameter(r00, "handle");
                    Object object0 = r00.get("CONFIG");
                    A.checkNotNull(object0);
                    List list0 = ((PhotoPickerConfig)object0).getExcludeMimeTypes();
                    return new PickerViewModel(r00, PickerMediaRepositoryFactory.INSTANCE.create(this.$activity, ((PhotoPickerConfig)object0).getPickerType(), list0));
                }

                @Override  // androidx.lifecycle.a
                public D0 create(d d0, c c0) {
                    return super.create(d0, c0);
                }
            };
        }

        public static a provideFactory$default(Companion pickerViewModel$Companion0, ComponentActivity componentActivity0, Bundle bundle0, int v, Object object0) {
            if((v & 2) != 0) {
                bundle0 = null;
            }
            return pickerViewModel$Companion0.provideFactory(componentActivity0, bundle0);
        }
    }

    public static final Companion Companion;
    private final SingleLiveEvent clickEvent;
    private PhotoPickerConfig config;
    private final X currentFolder;
    private final io.reactivex.disposables.a disposable;
    private final S editButtonEnable;
    private final SingleLiveEvent folderChangedEvent;
    private final X folderItemList;
    private boolean hasGroupImage;
    private boolean isImageGrid;
    private final X isShowSelectedView;
    private final l itemSelectHandler$delegate;
    private HashMap jobs;
    private final SingleLiveEvent loadEventWithVersion;
    private final S mediaItemList;
    private final SingleLiveEvent mediaItemUpdateEvent;
    private final X mediaPermissionState;
    private final MediaRepository mediaRepository;
    private final SingleLiveEvent requestAttacheSelectedListEvent;
    private final SingleLiveEvent requestPhotoEditEvent;
    private final S selectedItemCount;
    private final X selectedMediaList;
    private final SelectedMediaManager selectedMediaManager;

    static {
        PickerViewModel.Companion = new Companion(null);
    }

    public PickerViewModel(r0 r00, MediaRepository mediaRepository0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(mediaRepository0, "mediaRepository");
        super();
        this.mediaRepository = mediaRepository0;
        this.jobs = new HashMap();
        this.disposable = new io.reactivex.disposables.a();
        this.selectedMediaManager = new SelectedMediaManager();
        Object object0 = r00.get("CONFIG");
        A.checkNotNull(object0);
        this.config = (PhotoPickerConfig)object0;
        this.folderItemList = new X();
        X x0 = new X();
        this.currentFolder = x0;
        this.mediaItemList = Transformations.switchMap(x0, new U7.l() {
            {
                PickerViewModel.this = pickerViewModel0;
                super(1);
            }

            public final S invoke(Folder folder0) {
                return FlowLiveDataConversions.asLiveData$default(PickerViewModel.access$getMediaRepository$p(PickerViewModel.this).getMediaListFlow(folder0), PickerViewModel.access$cancelPreviousJobAndAssignNewJob(PickerViewModel.this, "medias"), 0L, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Folder)object0));
            }
        });
        X x1 = new X(h0.emptyList());
        this.selectedMediaList = x1;
        this.isShowSelectedView = new X();
        this.selectedItemCount = Transformations.map(x1, new U7.l() {
            {
                PickerViewModel.this = pickerViewModel0;
                super(1);
            }

            public final Integer invoke(List list0) {
                A.checkNotNull(list0);
                PickerViewModel.this.isShowSelectedView().postValue(Boolean.valueOf(!list0.isEmpty()));
                return list0.size();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((List)object0));
            }
        });
        this.itemSelectHandler$delegate = n.lazy(new U7.a() {
            {
                PickerViewModel.this = pickerViewModel0;
                super(0);
            }

            public final ItemSelectHandler invoke() {
                return PickerViewModel.this.isSinglePick() ? new SingleItemSelectHandler(PickerViewModel.this, PickerViewModel.access$getSelectedMediaManager$p(PickerViewModel.this)) : new MediaItemSelectHandler(PickerViewModel.this, PickerViewModel.access$getSelectedMediaManager$p(PickerViewModel.this));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.mediaItemUpdateEvent = new SingleLiveEvent();
        this.requestPhotoEditEvent = new SingleLiveEvent();
        this.requestAttacheSelectedListEvent = new SingleLiveEvent();
        this.folderChangedEvent = new SingleLiveEvent();
        this.loadEventWithVersion = new SingleLiveEvent();
        this.clickEvent = new SingleLiveEvent();
        this.mediaPermissionState = new X();
        this.editButtonEnable = Transformations.map(x1, com.kakao.kphotopicker.PickerViewModel.editButtonEnable.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u001A\u0010\u0003\u001A\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/kakao/kphotopicker/picker/MediaItem;", "kotlin.jvm.PlatformType", "it", "", "invoke", "(Ljava/util/List;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kphotopicker.PickerViewModel.editButtonEnable.1 extends Lambda implements U7.l {
            public static final com.kakao.kphotopicker.PickerViewModel.editButtonEnable.1 INSTANCE;

            static {
                com.kakao.kphotopicker.PickerViewModel.editButtonEnable.1.INSTANCE = new com.kakao.kphotopicker.PickerViewModel.editButtonEnable.1();
            }

            public com.kakao.kphotopicker.PickerViewModel.editButtonEnable.1() {
                super(1);
            }

            public final Boolean invoke(List list0) {
                A.checkNotNull(list0);
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: list0) {
                    if(object0 instanceof Photo) {
                        arrayList0.add(object0);
                    }
                }
                return Boolean.valueOf(!arrayList0.isEmpty());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((List)object0));
            }
        }

    }

    public static final N0 access$cancelPreviousJobAndAssignNewJob(PickerViewModel pickerViewModel0, String s) {
        return pickerViewModel0.cancelPreviousJobAndAssignNewJob(s);
    }

    public static final MediaRepository access$getMediaRepository$p(PickerViewModel pickerViewModel0) {
        return pickerViewModel0.mediaRepository;
    }

    public static final SelectedMediaManager access$getSelectedMediaManager$p(PickerViewModel pickerViewModel0) {
        return pickerViewModel0.selectedMediaManager;
    }

    public final void addMediaItem(MediaItem mediaItem0, p p0, U7.a a0, U7.a a1) {
        A.checkNotNullParameter(mediaItem0, "item");
        A.checkNotNullParameter(p0, "onSizeOver");
        A.checkNotNullParameter(a0, "onCountOver");
        A.checkNotNullParameter(a1, "onSuccess");
        this.getItemSelectHandler().addMediaItem(mediaItem0, p0, a0, new U7.a(a1) {
            final U7.a $onSuccess;

            {
                PickerViewModel.this = pickerViewModel0;
                this.$onSuccess = a0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PickerViewModel.this.updateSelectedMediaList();
                this.$onSuccess.invoke();
            }
        });
    }

    public static void addMediaItem$default(PickerViewModel pickerViewModel0, MediaItem mediaItem0, p p0, U7.a a0, U7.a a1, int v, Object object0) {
        if((v & 2) != 0) {
            p0 = com.kakao.kphotopicker.PickerViewModel.addMediaItem.1.INSTANCE;
        }
        if((v & 4) != 0) {
            a0 = com.kakao.kphotopicker.PickerViewModel.addMediaItem.2.INSTANCE;
        }
        if((v & 8) != 0) {
            a1 = com.kakao.kphotopicker.PickerViewModel.addMediaItem.3.INSTANCE;
        }
        pickerViewModel0.addMediaItem(mediaItem0, p0, a0, a1);

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "stringRes", "", "size", "Lkotlin/L;", "invoke", "(IJ)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kphotopicker.PickerViewModel.addMediaItem.1 extends Lambda implements p {
            public static final com.kakao.kphotopicker.PickerViewModel.addMediaItem.1 INSTANCE;

            static {
                com.kakao.kphotopicker.PickerViewModel.addMediaItem.1.INSTANCE = new com.kakao.kphotopicker.PickerViewModel.addMediaItem.1();
            }

            public com.kakao.kphotopicker.PickerViewModel.addMediaItem.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).intValue(), ((Number)object1).longValue());
                return L.INSTANCE;
            }

            public final void invoke(int v, long v1) {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kphotopicker.PickerViewModel.addMediaItem.2 extends Lambda implements U7.a {
            public static final com.kakao.kphotopicker.PickerViewModel.addMediaItem.2 INSTANCE;

            static {
                com.kakao.kphotopicker.PickerViewModel.addMediaItem.2.INSTANCE = new com.kakao.kphotopicker.PickerViewModel.addMediaItem.2();
            }

            public com.kakao.kphotopicker.PickerViewModel.addMediaItem.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kphotopicker.PickerViewModel.addMediaItem.3 extends Lambda implements U7.a {
            public static final com.kakao.kphotopicker.PickerViewModel.addMediaItem.3 INSTANCE;

            static {
                com.kakao.kphotopicker.PickerViewModel.addMediaItem.3.INSTANCE = new com.kakao.kphotopicker.PickerViewModel.addMediaItem.3();
            }

            public com.kakao.kphotopicker.PickerViewModel.addMediaItem.3() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public final void addPhotoImage(Uri uri0) {
        if(uri0 != null) {
            b b0 = q.fromCallable(new f(this, uri0, 1)).onErrorComplete().subscribeOn(j.io()).observeOn(y7.c.mainThread()).subscribe(new e(new U7.l() {
                {
                    PickerViewModel.this = pickerViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((MediaItem)object0));
                    return L.INSTANCE;
                }

                public final void invoke(MediaItem mediaItem0) {
                    if(mediaItem0 != null) {
                        PickerViewModel.addMediaItem$default(PickerViewModel.this, mediaItem0, null, null, null, 14, null);
                    }
                    PickerViewModel.this.reloadCurrentFolder();
                }
            }, 9));
            this.disposable.add(b0);
            return;
        }
        this.reloadCurrentFolder();
    }

    private static final MediaItem addPhotoImage$lambda$10$lambda$8(PickerViewModel pickerViewModel0, Uri uri0) {
        A.checkNotNullParameter(pickerViewModel0, "this$0");
        return pickerViewModel0.mediaRepository.loadCameraPhoto(uri0);
    }

    private static final void addPhotoImage$lambda$10$lambda$9(U7.l l0, Object object0) {
        A.checkNotNullParameter(l0, "$tmp0");
        l0.invoke(object0);
    }

    private final void addSelectedVideoWhenValidate(Video mediaItem$Video0, p p0, p p1) {
        PickerViewModel.addMediaItem$default(this, mediaItem$Video0, new p() {
            final p $invalidVideoSizeMessage;

            {
                this.$invalidVideoSizeMessage = p0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).intValue(), ((Number)object1).longValue());
                return L.INSTANCE;
            }

            public final void invoke(int v, long v1) {
                this.$invalidVideoSizeMessage.invoke(v, ((int)v1));
            }
        }, new U7.a(p1) {
            final p $videoCountOverMessage;

            {
                PickerViewModel.this = pickerViewModel0;
                this.$videoCountOverMessage = p0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                com.kakao.kphotopicker.PickerViewModel.addSelectedVideoWhenValidate.2.1 pickerViewModel$addSelectedVideoWhenValidate$2$10 = new p() {
                    final p $videoCountOverMessage;

                    {
                        this.$videoCountOverMessage = p0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(int v, int v1) {
                        this.$videoCountOverMessage.invoke(v, v1);
                    }
                };
                PickerViewModel.this.requestCountOverMessage(pickerViewModel$addSelectedVideoWhenValidate$2$10);
            }
        }, null, 8, null);
    }

    public final void addVideoMediaItemFromCamera(Uri uri0, p p0, p p1) {
        A.checkNotNullParameter(p0, "invalidVideoSizeMessage");
        A.checkNotNullParameter(p1, "videoCountOverMessage");
        if(uri0 != null) {
            b b0 = q.fromCallable(new f(this, uri0, 0)).onErrorComplete().subscribeOn(j.io()).observeOn(y7.c.mainThread()).subscribe(new e(new U7.l(p0, p1) {
                final p $invalidVideoSizeMessage;
                final p $videoCountOverMessage;

                {
                    PickerViewModel.this = pickerViewModel0;
                    this.$invalidVideoSizeMessage = p0;
                    this.$videoCountOverMessage = p1;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((MediaItem)object0));
                    return L.INSTANCE;
                }

                public final void invoke(MediaItem mediaItem0) {
                    Video mediaItem$Video0 = mediaItem0 instanceof Video ? ((Video)mediaItem0) : null;
                    if(mediaItem$Video0 != null) {
                        PickerViewModel.this.addSelectedVideoWhenValidate(mediaItem$Video0, this.$invalidVideoSizeMessage, this.$videoCountOverMessage);
                    }
                    PickerViewModel.this.reloadCurrentFolder();
                }
            }, 8));
            this.disposable.add(b0);
            return;
        }
        this.reloadCurrentFolder();
    }

    private static final MediaItem addVideoMediaItemFromCamera$lambda$6$lambda$4(PickerViewModel pickerViewModel0, Uri uri0) {
        A.checkNotNullParameter(pickerViewModel0, "this$0");
        A.checkNotNullParameter(uri0, "$it");
        return pickerViewModel0.mediaRepository.loadCameraVideo(uri0);
    }

    private static final void addVideoMediaItemFromCamera$lambda$6$lambda$5(U7.l l0, Object object0) {
        A.checkNotNullParameter(l0, "$tmp0");
        l0.invoke(object0);
    }

    public final boolean allowMediaAdd() {
        if(this.getSelectLimitByAttachableRemaining()) {
            List list0 = (List)this.selectedMediaList.getValue();
            return (list0 == null ? 0 : list0.size()) < this.getRemainCount();
        }
        List list1 = (List)this.selectedMediaList.getValue();
        return (list1 == null ? 0 : list1.size()) < this.getMaxCount();
    }

    private final N0 cancelPreviousJobAndAssignNewJob(String s) {
        N0 n00 = (N0)this.jobs.get(s);
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.jobs.remove(s);
        this.jobs.put(s, Q0.Job$default(null, 1, null));
        Object object0 = this.jobs.get(s);
        A.checkNotNull(object0);
        return (N0)object0;
    }

    public final void changeFolder(Folder folder0) {
        A.checkNotNullParameter(folder0, "folder");
        this.folderChangedEvent.call();
        this.currentFolder.postValue(folder0);
    }

    public final void clickEvent(String s, String s1) {
        A.checkNotNullParameter(s, "layer2");
        Pair pair0 = t.to(s, s1);
        this.clickEvent.setValue(pair0);
    }

    public static void clickEvent$default(PickerViewModel pickerViewModel0, String s, String s1, int v, Object object0) {
        if((v & 2) != 0) {
            s1 = null;
        }
        pickerViewModel0.clickEvent(s, s1);
    }

    public final void deleteSelectedMedia(int v) {
        this.selectedMediaManager.deleteMedia(v);
        this.updateSelectedMediaList();
    }

    public final void deleteSelectedMedia(MediaItem mediaItem0) {
        A.checkNotNullParameter(mediaItem0, "mediaItem");
        this.selectedMediaManager.deleteMedia(mediaItem0);
        this.updateSelectedMediaList();
    }

    public final SingleLiveEvent getClickEvent() {
        return this.clickEvent;
    }

    public final PhotoPickerConfig getConfig() {
        return this.config;
    }

    public final X getCurrentFolder() {
        return this.currentFolder;
    }

    public final S getEditButtonEnable() {
        return this.editButtonEnable;
    }

    public final SingleLiveEvent getFolderChangedEvent() {
        return this.folderChangedEvent;
    }

    public final X getFolderItemList() {
        return this.folderItemList;
    }

    public final GalleryType getGalleryType() {
        return this.config.getPickerType();
    }

    public final boolean getHasGroupImage() {
        return this.hasGroupImage;
    }

    private final ItemSelectHandler getItemSelectHandler() {
        return (ItemSelectHandler)this.itemSelectHandler$delegate.getValue();
    }

    public final long getLimitPhotoFileSize() {
        return this.config.getLimitPhotoFileSize();
    }

    public final long getLimitVideoFileSize() {
        return this.config.getLimitVideoFileSize();
    }

    public final SingleLiveEvent getLoadEventWithVersion() {
        return this.loadEventWithVersion;
    }

    private final int getMaxCount() {
        return this.config.getMaxCount$kphotopicker_release();
    }

    public final S getMediaItemList() {
        return this.mediaItemList;
    }

    public final SingleLiveEvent getMediaItemUpdateEvent() {
        return this.mediaItemUpdateEvent;
    }

    public final X getMediaPermissionState() {
        return this.mediaPermissionState;
    }

    private final int getRemainCount() {
        return this.config.getRemainCount$kphotopicker_release();
    }

    public final SingleLiveEvent getRequestAttacheSelectedListEvent() {
        return this.requestAttacheSelectedListEvent;
    }

    public final SingleLiveEvent getRequestPhotoEditEvent() {
        return this.requestPhotoEditEvent;
    }

    private final boolean getSelectLimitByAttachableRemaining() {
        return this.getRemainCount() > 0 && this.getTotalCount() > 0;
    }

    public final S getSelectedItemCount() {
        return this.selectedItemCount;
    }

    public final X getSelectedMediaList() {
        return this.selectedMediaList;
    }

    public final Integer getSelectionNo(MediaItem mediaItem0) {
        A.checkNotNullParameter(mediaItem0, "media");
        return this.selectedMediaManager.getSelectionNo(mediaItem0);
    }

    private final int getTotalCount() {
        return this.config.getTotalCount$kphotopicker_release();
    }

    public final boolean isMaxSelected() {
        if(this.isSinglePick()) {
            return false;
        }
        if(this.getSelectLimitByAttachableRemaining()) {
            List list0 = (List)this.selectedMediaList.getValue();
            return (list0 == null ? 0 : list0.size()) >= this.getRemainCount();
        }
        List list1 = (List)this.selectedMediaList.getValue();
        return (list1 == null ? 0 : list1.size()) >= this.getMaxCount();
    }

    public final boolean isSelectedMedia(MediaItem mediaItem0) {
        A.checkNotNullParameter(mediaItem0, "media");
        return this.selectedMediaManager.contains(mediaItem0);
    }

    public final X isShowSelectedView() {
        return this.isShowSelectedView;
    }

    // 去混淆评级： 低(20)
    public final boolean isSinglePick() {
        return this.getMaxCount() == 1 && !this.getSelectLimitByAttachableRemaining();
    }

    public final boolean isValidPhotoSize(long v) {
        return Long.compare(this.getLimitPhotoFileSize(), -1L) == 0 || v <= this.getLimitPhotoFileSize();
    }

    public final boolean isValidVideoSize(long v) {
        return Long.compare(this.getLimitVideoFileSize(), -1L) == 0 || v <= this.getLimitVideoFileSize();
    }

    public final void loadEventWithVersion(String s) {
        A.checkNotNullParameter(s, "editorVersion");
        this.loadEventWithVersion.setValue(s);
    }

    public final void loadFolders() {
        boolean z = this.currentFolder.getValue() == null;
        if(z) {
            this.folderChangedEvent.call();
        }
        b b0 = N.fromCallable(new r(this, 5)).subscribeOn(j.io()).observeOn(y7.c.mainThread()).subscribe(new e(new U7.l(z) {
            final boolean $isInit;

            {
                PickerViewModel.this = pickerViewModel0;
                this.$isInit = z;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((List)object0));
                return L.INSTANCE;
            }

            public final void invoke(List list0) {
                ArrayList arrayList0 = new ArrayList();
                A.checkNotNull(list0);
                Folder folder0 = Folder.Companion.getAllItemsFolder(list0);
                arrayList0.add(folder0);
                arrayList0.addAll(list0);
                PickerViewModel.this.getFolderItemList().setValue(arrayList0);
                PickerViewModel.this.onLoadFolders(this.$isInit, folder0);
            }
        }, 7));
        this.disposable.add(b0);
    }

    private static final List loadFolders$lambda$0(PickerViewModel pickerViewModel0) {
        A.checkNotNullParameter(pickerViewModel0, "this$0");
        return pickerViewModel0.mediaRepository.getFolders();
    }

    private static final void loadFolders$lambda$1(U7.l l0, Object object0) {
        A.checkNotNullParameter(l0, "$tmp0");
        l0.invoke(object0);
    }

    @Override  // androidx.lifecycle.D0
    public void onCleared() {
        this.disposable.clear();
        for(Object object0: this.jobs.entrySet()) {
            L0.cancel$default(((N0)((Map.Entry)object0).getValue()), null, 1, null);
        }
        super.onCleared();
    }

    private final void onLoadFolders(boolean z, Folder folder0) {
        if(z) {
            this.changeFolder(folder0);
            return;
        }
        List list0 = (List)this.folderItemList.getValue();
        if(list0 != null) {
            for(Object object0: list0) {
                Folder folder1 = (Folder)this.currentFolder.getValue();
                if(folder1 == null || ((Folder)object0).getBucketId() != folder1.getBucketId()) {
                    continue;
                }
                goto label_12;
            }
            object0 = null;
        label_12:
            if(((Folder)object0) != null) {
                Folder folder2 = (Folder)this.currentFolder.getValue();
                if(folder2 == null || folder2.getBucketSize() != ((Folder)object0).getBucketSize()) {
                    this.currentFolder.postValue(((Folder)object0));
                }
            }
        }
    }

    private final void reloadCurrentFolder() {
        this.loadFolders();
    }

    public final void requestAttachSelectedMediaList(boolean z) {
        List list0 = (List)this.selectedMediaList.getValue();
        if(list0 != null) {
            this.isImageGrid = z;
            this.requestAttacheSelectedListEvent.postValue(list0);
        }
    }

    public static void requestAttachSelectedMediaList$default(PickerViewModel pickerViewModel0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        pickerViewModel0.requestAttachSelectedMediaList(z);
    }

    public final void requestCountOverMessage(p p0) {
        A.checkNotNullParameter(p0, "function");
        int v = this.config.isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid() ? string.toast_photo_limit_selection_once_grid : string.toast_image_limit_selection_once;
        int v1 = this.getMaxCount();
        if(this.getSelectLimitByAttachableRemaining()) {
            v = this.config.getPickerType() == GalleryType.VideoOnly ? this.config.getTotalVideoCountLimitRes() : this.config.getTotalImageCountLimitRes();
            v1 = this.getTotalCount();
        }
        p0.invoke(v, v1);
    }

    public final void requestPhotoEdit(MediaItem mediaItem0) {
        List list0;
        if(mediaItem0 == null) {
        label_3:
            list0 = (List)this.selectedMediaList.getValue();
            if(list0 == null) {
                return;
            }
        }
        else {
            list0 = f0.listOf(mediaItem0);
            if(list0 == null) {
                goto label_3;
            }
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(object0 instanceof Photo) {
                arrayList0.add(object0);
            }
        }
        if(!arrayList0.isEmpty()) {
            this.requestPhotoEditEvent.postValue(arrayList0);
        }
    }

    public static void requestPhotoEdit$default(PickerViewModel pickerViewModel0, MediaItem mediaItem0, int v, Object object0) {
        if((v & 1) != 0) {
            mediaItem0 = null;
        }
        pickerViewModel0.requestPhotoEdit(mediaItem0);
    }

    public final int selectedItemCount() {
        Integer integer0 = (Integer)this.selectedItemCount.getValue();
        if(integer0 == null) {
            integer0 = 0;
        }
        return integer0.intValue();
    }

    public final void setConfig(PhotoPickerConfig photoPickerConfig0) {
        A.checkNotNullParameter(photoPickerConfig0, "<set-?>");
        this.config = photoPickerConfig0;
    }

    public final void setHasGroupImage(boolean z) {
        this.hasGroupImage = z;
    }

    public final void setMediaPermissionState(MediaPermissionState mediaPermissionState0) {
        A.checkNotNullParameter(mediaPermissionState0, "state");
        if(this.mediaPermissionState.getValue() == mediaPermissionState0) {
            return;
        }
        this.mediaPermissionState.setValue(mediaPermissionState0);
    }

    public final void updatePhoto(List list0, Map map0) {
        A.checkNotNullParameter(list0, "originalPhotoList");
        A.checkNotNullParameter(map0, "output");
        for(Object object0: list0) {
            Photo mediaItem$Photo0 = (Photo)object0;
            String s = mediaItem$Photo0.getEditedPath();
            if(s == null) {
                s = mediaItem$Photo0.getData();
            }
            String s1 = (String)map0.get(s);
            if(s1 != null) {
                mediaItem$Photo0.setEditedPath(s1);
                mediaItem$Photo0.setOrientation(0);
            }
            List list1 = (List)this.selectedMediaList.getValue();
            if(list1 == null || !list1.contains(mediaItem$Photo0)) {
                PickerViewModel.addMediaItem$default(this, mediaItem$Photo0, null, null, null, 14, null);
            }
        }
        List list2 = (List)this.selectedMediaList.getValue();
        if(list2 == null) {
            return;
        }
        this.selectedMediaList.postValue(list2);
        this.mediaItemUpdateEvent.call();
    }

    private final void updatePickerViewSelectionNo() {
        this.mediaItemUpdateEvent.call();
    }

    private final void updateSelectedMediaList() {
        List list0 = s0.toList(this.selectedMediaManager.getSelectedMap().values());
        this.selectedMediaList.setValue(list0);
        this.updatePickerViewSelectionNo();
    }
}

