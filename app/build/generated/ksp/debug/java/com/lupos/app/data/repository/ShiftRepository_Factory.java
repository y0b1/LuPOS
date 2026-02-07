package com.lupos.app.data.repository;

import com.lupos.app.data.database.dao.ShiftDao;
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
public final class ShiftRepository_Factory implements Factory<ShiftRepository> {
  private final Provider<ShiftDao> shiftDaoProvider;

  public ShiftRepository_Factory(Provider<ShiftDao> shiftDaoProvider) {
    this.shiftDaoProvider = shiftDaoProvider;
  }

  @Override
  public ShiftRepository get() {
    return newInstance(shiftDaoProvider.get());
  }

  public static ShiftRepository_Factory create(Provider<ShiftDao> shiftDaoProvider) {
    return new ShiftRepository_Factory(shiftDaoProvider);
  }

  public static ShiftRepository newInstance(ShiftDao shiftDao) {
    return new ShiftRepository(shiftDao);
  }
}
