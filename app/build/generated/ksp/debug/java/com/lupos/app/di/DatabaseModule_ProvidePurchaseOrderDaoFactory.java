package com.lupos.app.di;

import com.lupos.app.data.database.LuPOSDatabase;
import com.lupos.app.data.database.dao.PurchaseOrderDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvidePurchaseOrderDaoFactory implements Factory<PurchaseOrderDao> {
  private final Provider<LuPOSDatabase> dbProvider;

  public DatabaseModule_ProvidePurchaseOrderDaoFactory(Provider<LuPOSDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public PurchaseOrderDao get() {
    return providePurchaseOrderDao(dbProvider.get());
  }

  public static DatabaseModule_ProvidePurchaseOrderDaoFactory create(
      Provider<LuPOSDatabase> dbProvider) {
    return new DatabaseModule_ProvidePurchaseOrderDaoFactory(dbProvider);
  }

  public static PurchaseOrderDao providePurchaseOrderDao(LuPOSDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.providePurchaseOrderDao(db));
  }
}
