package com.menuapp.owner.ui.dashboard;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0015H\u0016J\b\u0010#\u001a\u00020\u0015H\u0016J\u001a\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020&2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0016\u0010\'\u001a\u00020\u00152\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0013\u00a8\u0006*"}, d2 = {"Lcom/menuapp/owner/ui/dashboard/MenuListFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_b", "Lcom/menuapp/owner/databinding/FragmentMenuListBinding;", "allItems", "", "Lcom/menuapp/owner/data/models/MenuItem;", "b", "getB", "()Lcom/menuapp/owner/databinding/FragmentMenuListBinding;", "repo", "Lcom/menuapp/owner/data/repository/AppRepository;", "getRepo", "()Lcom/menuapp/owner/data/repository/AppRepository;", "repo$delegate", "Lkotlin/Lazy;", "selectedCategoryId", "", "Ljava/lang/Integer;", "confirmDelete", "", "item", "deleteItem", "loadCategories", "loadData", "onCreateView", "Landroid/widget/LinearLayout;", "i", "Landroid/view/LayoutInflater;", "c", "Landroid/view/ViewGroup;", "s", "Landroid/os/Bundle;", "onDestroyView", "onResume", "onViewCreated", "v", "Landroid/view/View;", "renderItems", "items", "toggleItem", "app_debug"})
public final class MenuListFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.menuapp.owner.databinding.FragmentMenuListBinding _b;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy repo$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.menuapp.owner.data.models.MenuItem> allItems;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer selectedCategoryId;
    
    public MenuListFragment() {
        super();
    }
    
    private final com.menuapp.owner.databinding.FragmentMenuListBinding getB() {
        return null;
    }
    
    private final com.menuapp.owner.data.repository.AppRepository getRepo() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.widget.LinearLayout onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater i, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup c, @org.jetbrains.annotations.Nullable()
    android.os.Bundle s) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View v, @org.jetbrains.annotations.Nullable()
    android.os.Bundle s) {
    }
    
    private final void loadCategories() {
    }
    
    @java.lang.Override()
    public void onResume() {
    }
    
    private final void loadData() {
    }
    
    private final void renderItems(java.util.List<com.menuapp.owner.data.models.MenuItem> items) {
    }
    
    private final void confirmDelete(com.menuapp.owner.data.models.MenuItem item) {
    }
    
    private final void deleteItem(com.menuapp.owner.data.models.MenuItem item) {
    }
    
    private final void toggleItem(com.menuapp.owner.data.models.MenuItem item) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}