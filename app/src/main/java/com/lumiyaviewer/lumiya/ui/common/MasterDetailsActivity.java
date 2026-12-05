package com.lumiyaviewer.lumiya.ui.common;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import com.lumiyaviewer.lumiya.Debug;
import com.lumiyaviewer.lumiya.LumiyaApp;
import com.lumiyaviewer.lumiya.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class MasterDetailsActivity extends DetailsActivity {
    protected static final String FROM_SAME_ACTIVITY = "fromSameActivity";
    private static final String IMPLICIT_DETAILS_TAG = "MasterDetailsActivityIsImplicitDetails";
    public static final String INTENT_SELECTION_KEY = "selection";
    public static final String WEAK_SELECTION_KEY = "weakSelection";
    private boolean isSplitScreen = false;

    protected abstract FragmentActivityFactory getDetailsFragmentFactory();

    protected Bundle getNewDetailsFragmentArguments(@Nullable Bundle bundle, @Nullable Bundle bundle2) {
        return bundle2;
    }

    protected boolean isAlwaysImplicitFragment(Class<? extends Fragment> cls) {
        return false;
    }

    @Override // com.lumiyaviewer.lumiya.ui.common.DetailsActivity
    protected boolean isRootDetailsFragment(Class<? extends Fragment> cls) {
        return getDetailsFragmentFactory().getFragmentClass().isAssignableFrom(cls);
    }

    public boolean isSplitScreen() {
        return this.isSplitScreen;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0236  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lumiyaviewer.lumiya.ui.common.DetailsActivity, com.lumiyaviewer.lumiya.ui.common.ConnectedActivity, com.lumiyaviewer.lumiya.ui.common.ThemedActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        boolean z;
        Bundle bundleExtra;
        boolean z2;
        Bundle bundle2;
        Bundle arguments;
        Bundle arguments2;
        Bundle bundleExtra2;
        Bundle arguments3;
        super.onCreate(bundle);
        this.isSplitScreen = LumiyaApp.isSplitScreenNeeded(this);
        if (this.isSplitScreen) {
            setContentView(R.layout.split_two_panels);
        } else {
            setContentView(R.layout.split_one_panel);
        }
        Object[] objArr = new Object[4];
        objArr[0] = Boolean.valueOf(findViewById(R.id.selector) != null);
        objArr[1] = Boolean.valueOf(getSupportFragmentManager().findFragmentById(R.id.selector) != null);
        objArr[2] = Boolean.valueOf(findViewById(R.id.details) != null);
        objArr[3] = Boolean.valueOf(getSupportFragmentManager().findFragmentById(R.id.details) != null);
        Debug.Printf("MasterDetailsActivity: hasSelectorView = %b, sel fragment %b, hasDetailsView = %b, details fragment %b", objArr);
        Debug.Printf("MasterDetailsActivity: intent = %s", getIntent());
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.selector);
        Fragment fragmentFindFragmentById2 = getSupportFragmentManager().findFragmentById(R.id.details);
        if (fragmentFindFragmentById2 == null || (arguments3 = fragmentFindFragmentById2.getArguments()) == null) {
            z = false;
        } else {
            Debug.Printf("MasterDetailsActivity: implicit details tag = %b", Boolean.valueOf(arguments3.getBoolean(IMPLICIT_DETAILS_TAG, false)));
            if (arguments3.getBoolean(IMPLICIT_DETAILS_TAG, false)) {
                z = false;
            } else {
                z = true;
            }
        }
        Debug.Printf("MasterDetailsActivity: hasExplicitDetails = %b", Boolean.valueOf(z));
        if (z || bundle != null || (bundleExtra = getIntent().getBundleExtra(INTENT_SELECTION_KEY)) == null) {
            bundleExtra = null;
        } else {
            z = true;
        }
        if (z || bundle != null || !this.isSplitScreen || (bundleExtra2 = getIntent().getBundleExtra(WEAK_SELECTION_KEY)) == null) {
            z2 = z;
            bundle2 = bundleExtra;
        } else {
            bundle2 = bundleExtra2;
            z2 = true;
        }
        boolean z3 = !this.isSplitScreen ? !z2 : true;
        if (z3) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = fragmentFindFragmentById != null ? fragmentFindFragmentById.toString() : "null";
            Debug.Printf("MasterDetailsActivity: existing fragment %s", objArr2);
            if (fragmentFindFragmentById != null) {
                Object[] objArr3 = new Object[1];
                objArr3[0] = fragmentFindFragmentById.isVisible() ? "visible" : "not visible";
                Debug.Printf("MasterDetailsActivity: existing fragment is %s", objArr3);
                if (fragmentFindFragmentById.isDetached()) {
                    fragmentTransactionBeginTransaction.attach(fragmentFindFragmentById);
                } else if (fragmentFindFragmentById.isHidden()) {
                    fragmentTransactionBeginTransaction.show(fragmentFindFragmentById);
                }
            } else {
                fragmentTransactionBeginTransaction.add(R.id.selector, onCreateMasterFragment(getIntent(), bundle2));
            }
        } else if (fragmentFindFragmentById != null && !fragmentFindFragmentById.isDetached()) {
            fragmentTransactionBeginTransaction.detach(fragmentFindFragmentById);
        }
        boolean z4 = !this.isSplitScreen ? z2 : true;
        Debug.Printf("MasterDetailsActivity: selectorVisible %b, detailsVisible %b, hasExplicitDetails %b", Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z2));
        if (z4) {
            if (fragmentFindFragmentById2 == null) {
                Debug.Printf("MasterDetailsActivity: creating new details fragment", new Object[0]);
                if (fragmentFindFragmentById != null) {
                    try {
                        arguments = fragmentFindFragmentById.getArguments();
                    } catch (Exception e) {
                        Debug.Warning(e);
                    }
                } else {
                    arguments = null;
                }
                Bundle newDetailsFragmentArguments = getNewDetailsFragmentArguments(arguments, bundle2);
                Fragment fragmentNewInstance = getDetailsFragmentFactory().getFragmentClass().newInstance();
                if (fragmentNewInstance instanceof ReloadableFragment) {
                    fragmentNewInstance.setArguments(new Bundle());
                    ((ReloadableFragment) fragmentNewInstance).setFragmentArgs(getIntent(), newDetailsFragmentArguments);
                } else {
                    fragmentNewInstance.setArguments(newDetailsFragmentArguments);
                }
                if (!z2 && (arguments2 = fragmentNewInstance.getArguments()) != null) {
                    arguments2.putBoolean(IMPLICIT_DETAILS_TAG, true);
                }
                Debug.Printf("MasterDetailsActivity: adding new details fragment: %s", fragmentNewInstance);
                fragmentTransactionBeginTransaction.add(R.id.details, fragmentNewInstance, DetailsActivity.DEFAULT_DETAILS_FRAGMENT_TAG);
            } else {
                Debug.Printf("MasterDetailsActivity: not creating new details fragment. existing is detached: %b (%s)", Boolean.valueOf(fragmentFindFragmentById2.isDetached()), fragmentFindFragmentById2);
                if (fragmentFindFragmentById2.isDetached()) {
                    fragmentTransactionBeginTransaction.attach(fragmentFindFragmentById2);
                }
            }
        } else if (fragmentFindFragmentById2 != null && !fragmentFindFragmentById2.isDetached()) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById2);
        }
        if (fragmentTransactionBeginTransaction.isEmpty()) {
            return;
        }
        fragmentTransactionBeginTransaction.commit();
    }

    protected abstract Fragment onCreateMasterFragment(Intent intent, @Nullable Bundle bundle);

    @Override // com.lumiyaviewer.lumiya.ui.common.DetailsActivity
    protected boolean onDetailsStackEmpty() {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentById;
        if (this.isSplitScreen || (fragmentFindFragmentById = (supportFragmentManager = getSupportFragmentManager()).findFragmentById(R.id.details)) == null || !(!fragmentFindFragmentById.isDetached())) {
            return true;
        }
        Debug.Printf("MasterDetailsFragment: onDetailsStackEmpty has detailsFragment (%s), detached: %b", fragmentFindFragmentById, Boolean.valueOf(fragmentFindFragmentById.isDetached()));
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(android.R.anim.fade_in, R.anim.slide_to_right, 0, android.R.anim.fade_out);
        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
        Fragment fragmentFindFragmentById2 = supportFragmentManager.findFragmentById(R.id.selector);
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(fragmentFindFragmentById2 != null);
        objArr[1] = Boolean.valueOf(fragmentFindFragmentById2 != null ? fragmentFindFragmentById2.isDetached() : false);
        objArr[2] = Boolean.valueOf(fragmentFindFragmentById2 != null ? fragmentFindFragmentById2.isHidden() : false);
        Debug.Printf("MasterDetailsFragment: existing selector %b, detached %b, hidden %b", objArr);
        if (fragmentFindFragmentById2 == null) {
            fragmentTransactionBeginTransaction.add(R.id.selector, onCreateMasterFragment(getIntent(), null));
        } else {
            if (fragmentFindFragmentById2.isDetached()) {
                fragmentTransactionBeginTransaction.attach(fragmentFindFragmentById2);
            }
            if (fragmentFindFragmentById2.isHidden()) {
                fragmentTransactionBeginTransaction.show(fragmentFindFragmentById2);
            }
        }
        fragmentTransactionBeginTransaction.commit();
        updateTitle();
        return false;
    }

    @Override // com.lumiyaviewer.lumiya.ui.common.ConnectedActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Debug.Printf("MasterDetailsActivity: onNewIntent, intent = %s", intent);
        Bundle bundleExtra = intent.hasExtra(INTENT_SELECTION_KEY) ? intent.getBundleExtra(INTENT_SELECTION_KEY) : null;
        Bundle bundleExtra2 = intent.hasExtra(WEAK_SELECTION_KEY) ? intent.getBundleExtra(WEAK_SELECTION_KEY) : null;
        if (bundleExtra != null) {
            showDetails(this, getDetailsFragmentFactory(), bundleExtra);
            return;
        }
        if (this.isSplitScreen && bundleExtra2 != null) {
            showDetails(this, getDetailsFragmentFactory(), bundleExtra2);
            return;
        }
        if (this.isSplitScreen) {
            return;
        }
        if (getSupportFragmentManager().findFragmentById(R.id.details) == null && bundleExtra2 != null && intent.getBooleanExtra(FROM_SAME_ACTIVITY, false)) {
            showDetails(this, getDetailsFragmentFactory(), bundleExtra2);
        } else {
            clearDetailsStack();
            onDetailsStackEmpty();
        }
    }

    @Override // com.lumiyaviewer.lumiya.ui.common.DetailsActivity, com.lumiyaviewer.lumiya.ui.common.ConnectedActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @Override // com.lumiyaviewer.lumiya.ui.common.DetailsActivity
    protected void replaceDetailsFragment(FragmentManager fragmentManager, Fragment fragment) {
        Fragment fragmentFindFragmentById;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_from_right, android.R.anim.fade_out, 0, android.R.anim.fade_out);
        if (!this.isSplitScreen && (fragmentFindFragmentById = fragmentManager.findFragmentById(R.id.selector)) != null && fragmentFindFragmentById.isVisible()) {
            fragmentTransactionBeginTransaction.hide(fragmentFindFragmentById);
        }
        fragmentTransactionBeginTransaction.replace(R.id.details, fragment);
        fragmentTransactionBeginTransaction.commit();
        updateTitle();
    }

    @Override // com.lumiyaviewer.lumiya.ui.common.DetailsActivity
    public Fragment showDetailsFragment(Class<? extends Fragment> cls, Intent intent, Bundle bundle) {
        Bundle arguments;
        Fragment fragmentShowDetailsFragment = super.showDetailsFragment(cls, intent, bundle);
        if (fragmentShowDetailsFragment != null && (arguments = fragmentShowDetailsFragment.getArguments()) != null) {
            arguments.putBoolean(IMPLICIT_DETAILS_TAG, isAlwaysImplicitFragment(cls));
        }
        return fragmentShowDetailsFragment;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lumiyaviewer.lumiya.ui.common.DetailsActivity
    protected void updateTitleNoDetails() {
        boolean z;
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.selector);
        if (fragmentFindFragmentById != 0 && (fragmentFindFragmentById instanceof FragmentHasTitle) && fragmentFindFragmentById.isAdded() && (!fragmentFindFragmentById.isDetached())) {
            String title = ((FragmentHasTitle) fragmentFindFragmentById).getTitle();
            String subTitle = ((FragmentHasTitle) fragmentFindFragmentById).getSubTitle();
            if (title != null) {
                z = true;
                setActivityTitle(title, subTitle);
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        super.updateTitleNoDetails();
    }
}
