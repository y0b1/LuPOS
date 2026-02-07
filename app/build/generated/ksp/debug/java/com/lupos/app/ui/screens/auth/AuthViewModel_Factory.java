package com.lupos.app.ui.screens.auth;

import com.lupos.app.data.database.DatabaseSeeder;
import com.lupos.app.data.repository.EmployeeRepository;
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
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<EmployeeRepository> employeeRepositoryProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  private final Provider<DatabaseSeeder> databaseSeederProvider;

  public AuthViewModel_Factory(Provider<EmployeeRepository> employeeRepositoryProvider,
      Provider<PreferencesManager> preferencesManagerProvider,
      Provider<DatabaseSeeder> databaseSeederProvider) {
    this.employeeRepositoryProvider = employeeRepositoryProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
    this.databaseSeederProvider = databaseSeederProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(employeeRepositoryProvider.get(), preferencesManagerProvider.get(), databaseSeederProvider.get());
  }

  public static AuthViewModel_Factory create(
      Provider<EmployeeRepository> employeeRepositoryProvider,
      Provider<PreferencesManager> preferencesManagerProvider,
      Provider<DatabaseSeeder> databaseSeederProvider) {
    return new AuthViewModel_Factory(employeeRepositoryProvider, preferencesManagerProvider, databaseSeederProvider);
  }

  public static AuthViewModel newInstance(EmployeeRepository employeeRepository,
      PreferencesManager preferencesManager, DatabaseSeeder databaseSeeder) {
    return new AuthViewModel(employeeRepository, preferencesManager, databaseSeeder);
  }
}
