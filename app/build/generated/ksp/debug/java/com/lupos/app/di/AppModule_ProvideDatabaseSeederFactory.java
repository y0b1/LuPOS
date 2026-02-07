package com.lupos.app.di;

import com.lupos.app.data.database.DatabaseSeeder;
import com.lupos.app.data.database.LuPOSDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideDatabaseSeederFactory implements Factory<DatabaseSeeder> {
  private final Provider<LuPOSDatabase> databaseProvider;

  public AppModule_ProvideDatabaseSeederFactory(Provider<LuPOSDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public DatabaseSeeder get() {
    return provideDatabaseSeeder(databaseProvider.get());
  }

  public static AppModule_ProvideDatabaseSeederFactory create(
      Provider<LuPOSDatabase> databaseProvider) {
    return new AppModule_ProvideDatabaseSeederFactory(databaseProvider);
  }

  public static DatabaseSeeder provideDatabaseSeeder(LuPOSDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideDatabaseSeeder(database));
  }
}
