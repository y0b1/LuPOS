package com.lupos.app.data.repository;

import com.lupos.app.data.database.dao.SupplierDao;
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
public final class SupplierRepository_Factory implements Factory<SupplierRepository> {
  private final Provider<SupplierDao> supplierDaoProvider;

  public SupplierRepository_Factory(Provider<SupplierDao> supplierDaoProvider) {
    this.supplierDaoProvider = supplierDaoProvider;
  }

  @Override
  public SupplierRepository get() {
    return newInstance(supplierDaoProvider.get());
  }

  public static SupplierRepository_Factory create(Provider<SupplierDao> supplierDaoProvider) {
    return new SupplierRepository_Factory(supplierDaoProvider);
  }

  public static SupplierRepository newInstance(SupplierDao supplierDao) {
    return new SupplierRepository(supplierDao);
  }
}
