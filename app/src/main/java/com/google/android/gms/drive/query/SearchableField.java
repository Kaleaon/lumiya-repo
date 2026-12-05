package com.google.android.gms.drive.query;

import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.SearchableCollectionMetadataField;
import com.google.android.gms.drive.metadata.SearchableMetadataField;
import com.google.android.gms.drive.metadata.SearchableOrderedMetadataField;
import com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties;
import com.google.android.gms.internal.zzsp;
import com.google.android.gms.internal.zzsr;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class SearchableField {
    public static final SearchableMetadataField<String> TITLE = zzsp.Ml;
    public static final SearchableMetadataField<String> MIME_TYPE = zzsp.Mc;
    public static final SearchableMetadataField<Boolean> TRASHED = zzsp.Mm;
    public static final SearchableCollectionMetadataField<DriveId> PARENTS = zzsp.Mh;
    public static final SearchableOrderedMetadataField<Date> MM = zzsr.MB;
    public static final SearchableMetadataField<Boolean> STARRED = zzsp.Mj;
    public static final SearchableOrderedMetadataField<Date> MODIFIED_DATE = zzsr.Mz;
    public static final SearchableOrderedMetadataField<Date> LAST_VIEWED_BY_ME = zzsr.My;
    public static final SearchableMetadataField<Boolean> IS_PINNED = zzsp.LU;
    public static final SearchableMetadataField<AppVisibleCustomProperties> MN = zzsp.LH;
}
