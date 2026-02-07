package com.lupos.app.ui.screens.inventory;

import com.lupos.app.data.repository.ProductRepository;
import com.lupos.app.data.repository.PurchaseOrderRepository;
import com.lupos.app.data.repository.RecipeRepository;
import com.lupos.app.data.repository.SupplierRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class InventoryViewModel_Factory implements Factory<InventoryViewModel> {
  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<SupplierRepository> supplierRepositoryProvider;

  private final Provider<RecipeRepository> recipeRepositoryProvider;

  private final Provider<PurchaseOrderRepository> purchaseOrderRepositoryProvider;

  public InventoryViewModel_Factory(Provider<ProductRepository> productRepositoryProvider,
      Provider<SupplierRepository> supplierRepositoryProvider,
      Provider<RecipeRepository> recipeRepositoryProvider,
      Provider<PurchaseOrderRepository> purchaseOrderRepositoryProvider) {
    this.productRepositoryProvider = productRepositoryProvider;
    this.supplierRepositoryProvider = supplierRepositoryProvider;
    this.recipeRepositoryProvider = recipeRepositoryProvider;
    this.purchaseOrderRepositoryProvider = purchaseOrderRepositoryProvider;
  }

  @Override
  public InventoryViewModel get() {
    return newInstance(productRepositoryProvider.get(), supplierRepositoryProvider.get(), recipeRepositoryProvider.get(), purchaseOrderRepositoryProvider.get());
  }

  public static InventoryViewModel_Factory create(
      Provider<ProductRepository> productRepositoryProvider,
      Provider<SupplierRepository> supplierRepositoryProvider,
      Provider<RecipeRepository> recipeRepositoryProvider,
      Provider<PurchaseOrderRepository> purchaseOrderRepositoryProvider) {
    return new InventoryViewModel_Factory(productRepositoryProvider, supplierRepositoryProvider, recipeRepositoryProvider, purchaseOrderRepositoryProvider);
  }

  public static InventoryViewModel newInstance(ProductRepository productRepository,
      SupplierRepository supplierRepository, RecipeRepository recipeRepository,
      PurchaseOrderRepository purchaseOrderRepository) {
    return new InventoryViewModel(productRepository, supplierRepository, recipeRepository, purchaseOrderRepository);
  }
}
