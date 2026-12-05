package android.support.v4.graphics;

import android.content.Context;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.support.annotation.NonNull;
import android.support.annotation.RequiresApi;
import android.support.annotation.RestrictTo;
import android.support.v4.provider.FontsContractCompat;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
class TypefaceCompatApi21Impl extends TypefaceCompatBaseImpl {
    private static final String TAG = "TypefaceCompatApi21Impl";

    TypefaceCompatApi21Impl() {
    }

    private File getFile(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
            return null;
        } catch (ErrnoException e) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004e A[Catch: IOException -> 0x004f, TRY_ENTER, TRY_LEAVE, TryCatch #7 {IOException -> 0x004f, blocks: (B:5:0x000d, B:40:0x005f, B:42:0x0063, B:45:0x0068, B:61:0x0083, B:63:0x0087, B:66:0x008c, B:29:0x004e, B:68:0x0092, B:70:0x0096, B:73:0x009b), top: B:88:0x000d, inners: #0, #1, #8 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0074 A[Catch: Throwable -> 0x0046, all -> 0x005a, TRY_LEAVE, TryCatch #6 {all -> 0x005a, blocks: (B:7:0x0019, B:9:0x001f, B:22:0x0042, B:32:0x0051, B:35:0x0056, B:51:0x0071, B:53:0x0074, B:55:0x0078, B:58:0x007d, B:16:0x0033, B:18:0x0039), top: B:87:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0092 A[Catch: IOException -> 0x004f, TRY_LEAVE, TryCatch #7 {IOException -> 0x004f, blocks: (B:5:0x000d, B:40:0x005f, B:42:0x0063, B:45:0x0068, B:61:0x0083, B:63:0x0087, B:66:0x008c, B:29:0x004e, B:68:0x0092, B:70:0x0096, B:73:0x009b), top: B:88:0x000d, inners: #0, #1, #8 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.support.v4.graphics.TypefaceCompatBaseImpl, android.support.v4.graphics.TypefaceCompat.TypefaceCompatImpl
    public Typeface createFromFontInfo(Context context, CancellationSignal cancellationSignal, @NonNull FontsContractCompat.FontInfo[] fontInfoArr, int i) throws Throwable {
        Throwable th;
        Throwable th2;
        if (fontInfoArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(findBestInfo(fontInfoArr, i).getUri(), "r", cancellationSignal);
            Throwable th3 = null;
            try {
                try {
                    File file = getFile(parcelFileDescriptorOpenFileDescriptor);
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            if (0 == 0) {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } else {
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                            }
                        }
                        return typefaceCreateFromFile;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    Throwable th5 = null;
                    try {
                        Typeface typefaceCreateFromInputStream = super.createFromInputStream(context, fileInputStream);
                        if (fileInputStream != null) {
                            if (0 == 0) {
                                fileInputStream.close();
                            } else {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                }
                            }
                        }
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            if (0 == 0) {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } else {
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                } catch (Throwable th7) {
                                    th3.addSuppressed(th7);
                                }
                            }
                        }
                        return typefaceCreateFromInputStream;
                    } catch (Throwable th8) {
                        th = th8;
                        try {
                            throw th;
                        } catch (Throwable th9) {
                            th = th9;
                            if (fileInputStream != null) {
                                if (th == null) {
                                    fileInputStream.close();
                                } else {
                                    fileInputStream.close();
                                }
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th10) {
                    try {
                        throw th10;
                    } catch (Throwable th11) {
                        th = th10;
                        th2 = th11;
                        if (parcelFileDescriptorOpenFileDescriptor == null) {
                            throw th2;
                        }
                        if (th == null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th2;
                        }
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th2;
                        } catch (Throwable th12) {
                            th.addSuppressed(th12);
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th13) {
                th2 = th13;
                th = null;
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    throw th2;
                }
                if (th == null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th2;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                throw th2;
            }
        } catch (IOException e) {
            return null;
        }
        return null;
    }
}
