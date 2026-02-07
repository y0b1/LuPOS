package com.lupos.app.data.repository;

import com.lupos.app.data.database.dao.PurchaseOrderDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class PurchaseOrderRepository_Factory implements Factory<PurchaseOrderRepository> {
  private final Provider<PurchaseOrderDao> purchaseOrderDaoProvider;

  public PurchaseOrderRepository_Factory(Provider<PurchaseOrderDao> purchaseOrderDaoProvider) {
    this.purchaseOrderDaoProvider = purchaseOrderDaoProvider;
  }

  @Override
  public PurchaseOrderRepository get() {
    return newInstance(purchaseOrderDaoProvider.get());
  }

  public static PurchaseOrderRepository_Factory create(
      Provider<PurchaseOrderDao> purchaseOrderDaoProvider) {
    return new PurchaseOrderRepository_Factory(purchaseOrderDaoProvider);
  }

  public static PurchaseOrderRepository newInstance(PurchaseOrderDao purchaseOrderDao) {
    return new PurchaseOrderRepository(purchaseOrderDao);
  }
}
