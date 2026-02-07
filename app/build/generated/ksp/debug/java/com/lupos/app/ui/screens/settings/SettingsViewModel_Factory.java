package com.lupos.app.ui.screens.settings;

import com.lupos.app.data.database.DatabaseSeeder;
import com.lupos.app.data.database.LuPOSDatabase;
import com.lupos.app.util.PreferencesManager;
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<PreferencesManager> preferencesManagerProvider;

  private final Provider<LuPOSDatabase> databaseProvider;

  private final Provider<DatabaseSeeder> databaseSeederProvider;

  public SettingsViewModel_Factory(Provider<PreferencesManager> preferencesManagerProvider,
      Provider<LuPOSDatabase> databaseProvider, Provider<DatabaseSeeder> databaseSeederProvider) {
    this.preferencesManagerProvider = preferencesManagerProvider;
    this.databaseProvider = databaseProvider;
    this.databaseSeederProvider = databaseSeederProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(preferencesManagerProvider.get(), databaseProvider.get(), databaseSeederProvider.get());
  }

  public static SettingsViewModel_Factory create(
      Provider<PreferencesManager> preferencesManagerProvider,
      Provider<LuPOSDatabase> databaseProvider, Provider<DatabaseSeeder> databaseSeederProvider) {
    return new SettingsViewModel_Factory(preferencesManagerProvider, databaseProvider, databaseSeederProvider);
  }

  public static SettingsViewModel newInstance(PreferencesManager preferencesManager,
      LuPOSDatabase database, DatabaseSeeder databaseSeeder) {
    return new SettingsViewModel(preferencesManager, database, databaseSeeder);
  }
}
